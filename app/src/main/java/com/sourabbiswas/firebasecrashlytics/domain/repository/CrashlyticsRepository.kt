package com.sourabbiswas.firebasecrashlytics.domain.repository

interface CrashlyticsRepository {

    fun generateFatalCrash(): Nothing

    fun generateNonFatalException(): String
}