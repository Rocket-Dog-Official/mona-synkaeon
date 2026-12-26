/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package motorola.core_services.input;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;

/**
 * Vibrates when the pen comes out or goes in, if "Vibrate when the stylus is inserted" is on in
 * Moto Note.
 *
 * <p>Moto Note itself does nothing when the pen comes out. When it goes in, it vibrates for only
 * 50 ms while the finger is still pushing, which cannot be felt. This one follows after that.
 */
final class PenVibration {
    private static final String TAG = "PenVibration";

    /** Moto Note's own setting. */
    private static final String PREFERENCES_SUFFIX = "_preferences";
    private static final String KEY_VIBRATE = "settings_vibrate";

    private static final long DURATION_MS = 250;
    /** Starting earlier would be cut off by Moto Note's own vibration. */
    private static final long DELAY_INSERTED_MS = 200;

    private final Context mContext;
    private final Handler mHandler;
    private final Runnable mVibrate = this::vibrate;

    PenVibration(Context context, Handler handler) {
        mContext = context;
        mHandler = handler;
    }

    void onPenStateChanged(boolean inserted) {
        // The app's second process, for its windows, listens to the pen as well.
        if (!mContext.getPackageName().equals(Application.getProcessName())) {
            return;
        }
        mHandler.removeCallbacks(mVibrate);
        mHandler.postDelayed(mVibrate, inserted ? DELAY_INSERTED_MS : 0);
    }

    // The setting is changed in the app's second process, so it has to be read from the file.
    @SuppressWarnings("deprecation")
    private boolean isEnabled() {
        return mContext.getSharedPreferences(mContext.getPackageName() + PREFERENCES_SUFFIX,
                Context.MODE_MULTI_PROCESS).getBoolean(KEY_VIBRATE, true);
    }

    private void vibrate() {
        try {
            final Vibrator vibrator = mContext.getSystemService(Vibrator.class);
            if (vibrator == null || !isEnabled()) {
                return;
            }
            vibrator.vibrate(
                    VibrationEffect.createOneShot(DURATION_MS, VibrationEffect.DEFAULT_AMPLITUDE),
                    VibrationAttributes.createForUsage(VibrationAttributes.USAGE_TOUCH));
        } catch (RuntimeException e) {
            Log.e(TAG, "Could not vibrate", e);
        }
    }
}
