package com.sourabbiswas.firebasecrashlytics

import android.app.Application
import android.os.Build
import com.google.firebase.crashlytics.FirebaseCrashlytics

class CrashlyticsApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val crashlytics = FirebaseCrashlytics.getInstance()

        val appVersion = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            packageManager.getPackageInfo(
                packageName,
                android.content.pm.PackageManager.PackageInfoFlags.of(0)
            ).versionName
        } else {
            @Suppress("DEPRECATION")
            packageManager.getPackageInfo(packageName, 0).versionName
        } ?: "Unknown"

        crashlytics.setCustomKey("app_name", "Firebase Crashlytics")
        crashlytics.setCustomKey("app_version", appVersion)
        crashlytics.setCustomKey("environment", "testing")

        crashlytics.log("Application initialized successfully")
    }
}