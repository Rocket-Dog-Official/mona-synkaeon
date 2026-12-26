/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package motorola.core_services.misc;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;

/** Asks for the touchscreen's pen mode. MotoStylusController passes it on to the hardware. */
public class MotoExtHwManager {
    private static final String TAG = "MotoExtHwManager";

    /** Read by MotoStylusController in services.core. */
    private static final String SETTING_STYLUS_MODE = "moto_stylus_mode";

    private static MotoExtHwManager sInstance;

    private final Context mContext;

    private MotoExtHwManager(Context context) {
        mContext = context.getApplicationContext();
    }

    public static synchronized MotoExtHwManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new MotoExtHwManager(context);
        }
        return sInstance;
    }

    /** @param state 1 for pen mode, 0 for finger mode */
    public void setStylusUseState(int state) {
        try {
            Settings.System.putInt(mContext.getContentResolver(), SETTING_STYLUS_MODE, state);
        } catch (RuntimeException e) {
            Log.e(TAG, "Could not set stylus mode " + state, e);
        }
    }

    /** The touchscreen of this phone has no palm setting. The app only checks that this exists. */
    public void enableStylusPalm(int state) {
    }
}
