package com.pluscubed.logcat.util;

import android.content.Context;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.pluscubed.logcat.BuildConfig;

/**
 * Wrapper for play build flavor to initialize Firebase Crashlytics.
 *
 * Replaces the legacy Fabric SDK, which stopped reporting crashes in November 2020.
 */
public class CrashlyticsWrapper {
    public static void initCrashlytics(Context context) {
        // Mirror the old Fabric behavior: only collect crashes from release builds.
        FirebaseCrashlytics.getInstance()
                .setCrashlyticsCollectionEnabled(!BuildConfig.DEBUG);
    }
}
