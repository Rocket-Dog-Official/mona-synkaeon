/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package com.motorola.android.provider;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.Settings;

/**
 * Motorola's own settings tables. There is no such provider here, so they are kept in Android's
 * System table, which apps in priv-app may write to.
 *
 * <p>The app looks these methods up by name in each class, so they cannot be inherited.
 */
public final class MotorolaSettings {
    private MotorolaSettings() {
    }

    /** Kept in Settings.System under the prefix "moto_global_". */
    public static final class Global {
        private static final String PREFIX = "moto_global_";

        private Global() {
        }

        public static Uri getUriFor(String name) {
            return Settings.System.getUriFor(PREFIX + name);
        }

        public static String getString(ContentResolver resolver, String name) {
            return Settings.System.getString(resolver, PREFIX + name);
        }

        public static boolean putString(ContentResolver resolver, String name, String value) {
            return Settings.System.putString(resolver, PREFIX + name, value);
        }

        public static int getInt(ContentResolver resolver, String name, int def) {
            return Settings.System.getInt(resolver, PREFIX + name, def);
        }

        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return Settings.System.putInt(resolver, PREFIX + name, value);
        }

        public static long getLong(ContentResolver resolver, String name, long def) {
            return Settings.System.getLong(resolver, PREFIX + name, def);
        }

        public static boolean putLong(ContentResolver resolver, String name, long value) {
            return Settings.System.putLong(resolver, PREFIX + name, value);
        }

        public static float getFloat(ContentResolver resolver, String name, float def) {
            return Settings.System.getFloat(resolver, PREFIX + name, def);
        }

        public static boolean putFloat(ContentResolver resolver, String name, float value) {
            return Settings.System.putFloat(resolver, PREFIX + name, value);
        }
    }

    /** Kept in Settings.System under the prefix "moto_secure_". */
    public static final class Secure {
        private static final String PREFIX = "moto_secure_";

        private Secure() {
        }

        public static Uri getUriFor(String name) {
            return Settings.System.getUriFor(PREFIX + name);
        }

        public static String getString(ContentResolver resolver, String name) {
            return Settings.System.getString(resolver, PREFIX + name);
        }

        public static boolean putString(ContentResolver resolver, String name, String value) {
            return Settings.System.putString(resolver, PREFIX + name, value);
        }

        public static int getInt(ContentResolver resolver, String name, int def) {
            return Settings.System.getInt(resolver, PREFIX + name, def);
        }

        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return Settings.System.putInt(resolver, PREFIX + name, value);
        }

        public static long getLong(ContentResolver resolver, String name, long def) {
            return Settings.System.getLong(resolver, PREFIX + name, def);
        }

        public static boolean putLong(ContentResolver resolver, String name, long value) {
            return Settings.System.putLong(resolver, PREFIX + name, value);
        }

        public static float getFloat(ContentResolver resolver, String name, float def) {
            return Settings.System.getFloat(resolver, PREFIX + name, def);
        }

        public static boolean putFloat(ContentResolver resolver, String name, float value) {
            return Settings.System.putFloat(resolver, PREFIX + name, value);
        }
    }

    /** Kept in Settings.System under the prefix "moto_system_". */
    public static final class System {
        private static final String PREFIX = "moto_system_";

        private System() {
        }

        public static Uri getUriFor(String name) {
            return Settings.System.getUriFor(PREFIX + name);
        }

        public static String getString(ContentResolver resolver, String name) {
            return Settings.System.getString(resolver, PREFIX + name);
        }

        public static boolean putString(ContentResolver resolver, String name, String value) {
            return Settings.System.putString(resolver, PREFIX + name, value);
        }

        public static int getInt(ContentResolver resolver, String name, int def) {
            return Settings.System.getInt(resolver, PREFIX + name, def);
        }

        public static boolean putInt(ContentResolver resolver, String name, int value) {
            return Settings.System.putInt(resolver, PREFIX + name, value);
        }

        public static long getLong(ContentResolver resolver, String name, long def) {
            return Settings.System.getLong(resolver, PREFIX + name, def);
        }

        public static boolean putLong(ContentResolver resolver, String name, long value) {
            return Settings.System.putLong(resolver, PREFIX + name, value);
        }

        public static float getFloat(ContentResolver resolver, String name, float def) {
            return Settings.System.getFloat(resolver, PREFIX + name, def);
        }

        public static boolean putFloat(ContentResolver resolver, String name, float value) {
            return Settings.System.putFloat(resolver, PREFIX + name, value);
        }
    }
}
