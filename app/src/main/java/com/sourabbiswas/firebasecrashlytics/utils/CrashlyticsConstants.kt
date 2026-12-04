package com.sourabbiswas.firebasecrashlytics.utils

object CrashlyticsConstants {

    const val KEY_SCREEN = "screen"
    const val KEY_ACTION = "action"
    const val KEY_ERROR_TYPE = "error_type"
    const val KEY_TEST_MODE = "test_mode"

    const val SCREEN_MAIN = "main_screen"

    const val ACTION_FATAL = "fatal_crash_test"
    const val ACTION_NON_FATAL = "non_fatal_exception_test"

    const val ERROR_NULL_POINTER = "NullPointerException"

    const val TEST_MODE = "manual_assignment_test"

    const val FATAL_MESSAGE =
        "Intentional fatal NullPointerException for Crashlytics assignment"

    const val NON_FATAL_MESSAGE =
        "Intentional non-fatal NullPointerException for Crashlytics assignment"
}