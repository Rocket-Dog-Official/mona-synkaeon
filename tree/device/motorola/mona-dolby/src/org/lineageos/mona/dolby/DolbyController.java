/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.mona.dolby;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.service.quicksettings.TileService;
import android.util.Log;

/** Keeps the Dolby effect as the user left it. Used on the main thread only. */
final class DolbyController {
    private static final String TAG = "MonaDolby";
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_PROFILE = "profile";

    private static final long RETRY_MS = 3000;
    private static final int MAX_RETRIES = 20;

    private static DolbyController sInstance;

    private final Context mContext;
    private final SharedPreferences mPrefs;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Runnable mRetry = this::apply;

    /** Null while Dolby is off, so that music can still use the low power audio path. */
    private DolbyEffect mEffect;
    private int mRetries;

    static DolbyController get(Context context) {
        if (sInstance == null) sInstance = new DolbyController(context.getApplicationContext());
        return sInstance;
    }

    private DolbyController(Context context) {
        mContext = context;
        mPrefs = context.getSharedPreferences("dolby", Context.MODE_PRIVATE);
    }

    void start() {
        // The effect is lost when the audio service restarts.
        mContext.getSystemService(AudioManager.class).setAudioServerStateCallback(
                mContext.getMainExecutor(), new AudioManager.AudioServerStateCallback() {
                    @Override
                    public void onAudioServerDown() {
                        release();
                    }

                    @Override
                    public void onAudioServerUp() {
                        restart();
                    }
                });
        restart();
    }

    boolean isEnabled() {
        return mPrefs.getBoolean(KEY_ENABLED, true);
    }

    void setEnabled(boolean enabled) {
        mPrefs.edit().putBoolean(KEY_ENABLED, enabled).apply();
        restart();
        TileService.requestListeningState(mContext, new ComponentName(mContext, DolbyTile.class));
    }

    /** Whether the effect is running, which can differ from the setting after an error. */
    boolean isRunning() {
        return mEffect != null;
    }

    int getProfile() {
        return mPrefs.getInt(KEY_PROFILE, 0);
    }

    void setProfile(int profile) {
        mPrefs.edit().putInt(KEY_PROFILE, profile).apply();
        restart();
    }

    /** The value in use for the current profile, or 0 while Dolby is off. */
    int getOption(int option) {
        int profile = getProfile();
        String key = optionKey(profile, option);
        if (mPrefs.contains(key)) return mPrefs.getInt(key, 0);
        if (mEffect == null) return 0;
        try {
            return mEffect.getOption(profile, option);
        } catch (RuntimeException e) {
            Log.e(TAG, "Could not read option " + option, e);
            return 0;
        }
    }

    void setOption(int option, int value) {
        int profile = getProfile();
        mPrefs.edit().putInt(optionKey(profile, option), value).apply();
        if (mEffect == null) return;
        try {
            mEffect.setOption(profile, option, value);
        } catch (RuntimeException e) {
            Log.e(TAG, "Could not set option " + option, e);
            restart();
        }
    }

    void resetProfile() {
        SharedPreferences.Editor editor = mPrefs.edit();
        for (int option : DolbyEffect.OPTIONS) editor.remove(optionKey(getProfile(), option));
        editor.apply();
        restart();
    }

    private void restart() {
        mRetries = 0;
        apply();
    }

    private void apply() {
        mHandler.removeCallbacks(mRetry);
        if (!isEnabled()) {
            turnOff();
            return;
        }
        try {
            if (mEffect == null) mEffect = new DolbyEffect();
            int profile = getProfile();
            // Dolby's service remembers old options, so begin from Motorola's tuning.
            mEffect.resetProfile(profile);
            for (int option : DolbyEffect.OPTIONS) {
                String key = optionKey(profile, option);
                if (mPrefs.contains(key)) {
                    mEffect.setOption(profile, option, mPrefs.getInt(key, 0));
                }
            }
            mEffect.setProfile(profile);
            mEffect.setOn(true);
        } catch (RuntimeException e) {
            release();
            if (mRetries++ < MAX_RETRIES) {
                Log.w(TAG, "Dolby did not start, trying again: " + e.getMessage());
                mHandler.postDelayed(mRetry, RETRY_MS);
            } else {
                Log.e(TAG, "Dolby did not start", e);
            }
        }
    }

    private void turnOff() {
        if (mEffect == null) return;
        try {
            mEffect.setOn(false);
        } catch (RuntimeException e) {
            Log.w(TAG, "Could not switch Dolby off cleanly", e);
        }
        release();
    }

    private void release() {
        if (mEffect == null) return;
        mEffect.release();
        mEffect = null;
    }

    private static String optionKey(int profile, int option) {
        return "profile_" + profile + "_option_" + option;
    }
}
