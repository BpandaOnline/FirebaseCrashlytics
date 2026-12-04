package com.sourabbiswas.firebasecrashlytics.presentation.main

import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.sourabbiswas.firebasecrashlytics.domain.repository.CrashlyticsRepository
import com.sourabbiswas.firebasecrashlytics.utils.CrashlyticsConstants

class CrashlyticsRepositoryImpl(
    private val crashlytics: FirebaseCrashlytics
) : CrashlyticsRepository {

    private fun addDebuggingContext(action: String) {

        crashlytics.setCustomKey(
            CrashlyticsConstants.KEY_SCREEN,
            CrashlyticsConstants.SCREEN_MAIN
        )

        crashlytics.setCustomKey(
            CrashlyticsConstants.KEY_ACTION,
            action
        )

        crashlytics.setCustomKey(
            CrashlyticsConstants.KEY_ERROR_TYPE,
            CrashlyticsConstants.ERROR_NULL_POINTER
        )

        crashlytics.setCustomKey(
            CrashlyticsConstants.KEY_TEST_MODE,
            CrashlyticsConstants.TEST_MODE
        )
    }

    override fun generateFatalCrash(): Nothing {

        addDebuggingContext(CrashlyticsConstants.ACTION_FATAL)

        crashlytics.log(CrashlyticsConstants.FATAL_MESSAGE)

        // Intentionally generate an uncaught NullPointerException.
        val testValue: String? = null
        testValue!!.length

        // This line should never execute.
        throw IllegalStateException("Fatal test failed to generate a crash")
    }

    override fun generateNonFatalException(): String {

        addDebuggingContext(CrashlyticsConstants.ACTION_NON_FATAL)

        crashlytics.log(CrashlyticsConstants.NON_FATAL_MESSAGE)

        return try {

            // Intentionally generate a NullPointerException.
            val testValue: String? = null
            testValue!!.length

            "No exception was generated"

        } catch (exception: NullPointerException) {

            crashlytics.log(
                "NullPointerException caught. Recording as non-fatal."
            )

            crashlytics.recordException(exception)

            "Non-fatal exception successfully recorded!"
        }
    }
}