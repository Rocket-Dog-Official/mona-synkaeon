/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package motorola.core_services.cli;

import android.content.Context;

/** The outer screen of Motorola's folding phones, which this phone does not have. */
public class CLIManager {
    private static final CLIManager INSTANCE = new CLIManager();

    private CLIManager() {
    }

    public static CLIManager getInstance(Context context) {
        return INSTANCE;
    }

    public static boolean isCLISupported() {
        return false;
    }

    public int getDeviceState() {
        return -1;
    }

    public int getCliRealRotation() {
        return -1;
    }
}
