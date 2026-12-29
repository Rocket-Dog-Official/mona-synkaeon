/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.mona.dolby;

import android.app.Application;

public class DolbyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        DolbyController.get(this).start();
    }
}
