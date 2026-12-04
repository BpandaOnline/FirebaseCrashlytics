package com.sourabbiswas.firebasecrashlytics.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sourabbiswas.firebasecrashlytics.domain.repository.CrashlyticsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CrashlyticsViewModel(
    private val repository: CrashlyticsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CrashlyticsUiState())

    val uiState = _uiState.asStateFlow()

    fun generateFatalCrash() {

        // Do not catch this exception.
        // It must reach Android's uncaught exception handler.
        repository.generateFatalCrash()
    }

    fun generateNonFatalException() {

        viewModelScope.launch {

            _uiState.value = CrashlyticsUiState(
                statusMessage = "Recording non-fatal exception...",
                isLoading = true
            )

            try {

                val result = repository.generateNonFatalException()

                _uiState.value = CrashlyticsUiState(
                    statusMessage = result,
                    isLoading = false,
                    isSuccess = true
                )

            } catch (exception: Exception) {

                _uiState.value = CrashlyticsUiState(
                    statusMessage =
                        "Failed to record exception: ${exception.message}",
                    isLoading = false,
                    isSuccess = false
                )
            }
        }
    }
}