/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package motorola.core_services.view;

import android.view.View;
import android.view.ViewParent;

/** Motorola's background blur. Without it, the app draws a plain background. */
public class ViewRootImpl_wrap {
    private static final ViewRootImpl_wrap INSTANCE = new ViewRootImpl_wrap();

    private ViewRootImpl_wrap() {
    }

    public static ViewRootImpl_wrap getInstance() {
        return INSTANCE;
    }

    public boolean hasViewRootImpl(ViewParent parent) {
        return false;
    }

    public boolean applyBackgroundBlurDrawableForView(
            View view, int blurRadius, float cornerRadius, int color) {
        return false;
    }
}
