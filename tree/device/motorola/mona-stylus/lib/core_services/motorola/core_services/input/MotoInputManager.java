/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package motorola.core_services.input;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

import java.util.ArrayList;
import java.util.List;

/** Tells apps whether the pen is in its slot. MotoStylusController keeps the setting current. */
public class MotoInputManager {
    /** Written by MotoStylusController in services.core. */
    private static final String SETTING_PEN_INSERTED = "moto_pen_inserted";
    private static final int PEN_OUT = 0;
    private static final int PEN_INSERTED = 1;

    private static MotoInputManager sInstance;

    private final ContentResolver mResolver;
    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private final PenVibration mVibration;
    private final List<Delegate> mListeners = new ArrayList<>();
    private ContentObserver mObserver;
    private int mLastState;

    /** The names below are fixed: they are what the app was built against. */
    public interface OnStylusPenStateChangedListener {
        /** @param state 1 when the pen went in, 0 when it came out */
        void onStylusPenStateChanged(int state);
    }

    private static final class Delegate {
        final OnStylusPenStateChangedListener mListener;
        final Handler mHandler;

        Delegate(OnStylusPenStateChangedListener listener, Handler handler) {
            mListener = listener;
            mHandler = handler;
        }
    }

    private MotoInputManager(Context context) {
        final Context appContext = context.getApplicationContext();
        mResolver = appContext.getContentResolver();
        mVibration = new PenVibration(appContext, mMainHandler);
    }

    public static synchronized MotoInputManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new MotoInputManager(context);
        }
        return sInstance;
    }

    public int getStylusPenState() {
        return Settings.Global.getInt(mResolver, SETTING_PEN_INSERTED, PEN_INSERTED) == PEN_OUT
                ? PEN_OUT : PEN_INSERTED;
    }

    public void registerStylusPenStateChangedListener(
            OnStylusPenStateChangedListener listener, Handler handler) {
        if (listener == null) {
            throw new IllegalArgumentException("listener must not be null");
        }
        synchronized (mListeners) {
            if (find(listener) >= 0) {
                return;
            }
            mListeners.add(new Delegate(listener,
                    handler != null ? handler : new Handler(callerLooper())));
            if (mObserver == null) {
                mLastState = getStylusPenState();
                mObserver = new ContentObserver(mMainHandler) {
                    @Override
                    public void onChange(boolean selfChange) {
                        dispatch();
                    }
                };
                final Uri uri = Settings.Global.getUriFor(SETTING_PEN_INSERTED);
                mResolver.registerContentObserver(uri, false, mObserver);
            }
        }
    }

    public void unregisterOnStylusPenStateChangedListener(
            OnStylusPenStateChangedListener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("listener must not be null");
        }
        synchronized (mListeners) {
            final int index = find(listener);
            if (index < 0) {
                return;
            }
            mListeners.remove(index);
            if (mListeners.isEmpty() && mObserver != null) {
                mResolver.unregisterContentObserver(mObserver);
                mObserver = null;
            }
        }
    }

    private void dispatch() {
        synchronized (mListeners) {
            final int state = getStylusPenState();
            if (state == mLastState) {
                return;
            }
            mLastState = state;
            mVibration.onPenStateChanged(state == PEN_INSERTED);
            for (Delegate delegate : mListeners) {
                delegate.mHandler.post(() -> delegate.mListener.onStylusPenStateChanged(state));
            }
        }
    }

    private int find(OnStylusPenStateChangedListener listener) {
        for (int i = 0; i < mListeners.size(); i++) {
            if (mListeners.get(i).mListener == listener) {
                return i;
            }
        }
        return -1;
    }

    private static Looper callerLooper() {
        final Looper looper = Looper.myLooper();
        return looper != null ? looper : Looper.getMainLooper();
    }
}
