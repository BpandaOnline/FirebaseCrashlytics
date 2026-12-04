package com.sourabbiswas.firebasecrashlytics.presentation.main

data class CrashlyticsUiState(
    val statusMessage: String = "Ready for testing",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false
)