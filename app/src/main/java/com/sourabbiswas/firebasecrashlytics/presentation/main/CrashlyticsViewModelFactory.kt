package com.sourabbiswas.firebasecrashlytics.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sourabbiswas.firebasecrashlytics.domain.repository.CrashlyticsRepository

class CrashlyticsViewModelFactory(
    private val repository: CrashlyticsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(CrashlyticsViewModel::class.java)) {
            return CrashlyticsViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}