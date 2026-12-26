/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package motorola.core_services.window;

import android.view.WindowManager;

/** Window types that only Motorola's system has. */
public class MotoWindowManager {
    private MotoWindowManager() {
    }

    public static class LayoutParams {
        private LayoutParams() {
        }

        /** Android's own type for windows over other apps, instead of Motorola's. */
        public static int getConstantInt_TYPE_MOTO_TRUSTED_APPS_OVERLAY() {
            return WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        }
    }
}
