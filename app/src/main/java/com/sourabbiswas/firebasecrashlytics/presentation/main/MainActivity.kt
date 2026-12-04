package com.sourabbiswas.firebasecrashlytics.presentation.main

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.firebase.crashlytics.FirebaseCrashlytics
//import com.sourabbis.firebasecrashlytics.data.repository.CrashlyticsRepositoryImpl
import com.sourabbiswas.firebasecrashlytics.R
import com.sourabbiswas.firebasecrashlytics.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: CrashlyticsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupWindowInsets()
        setupViewModel()
        setupClickListeners()
        observeUiState()
    }

    private fun setupWindowInsets() {

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    private fun setupViewModel() {

        val repository = CrashlyticsRepositoryImpl(
            FirebaseCrashlytics.getInstance()
        )

        val factory = CrashlyticsViewModelFactory(repository)

        viewModel = ViewModelProvider(
            this,
            factory
        )[CrashlyticsViewModel::class.java]
    }

    private fun setupClickListeners() {

        binding.fatalButton.setOnClickListener {

            binding.statusText.text = getString(
                R.string.fatal_crash_triggered
            )

            viewModel.generateFatalCrash()
        }

        binding.nonFatalButton.setOnClickListener {

            viewModel.generateNonFatalException()
        }
    }

    private fun observeUiState() {

        lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.uiState.collect { state ->

                    binding.statusText.text = state.statusMessage

                    binding.nonFatalButton.isEnabled = !state.isLoading

                    binding.nonFatalButton.text = if (state.isLoading) {
                        getString(R.string.recording_exception)
                    } else {
                        getString(R.string.non_fatal_button)
                    }

                    val statusColor = when {
                        state.isLoading -> R.color.accent_blue
                        state.isSuccess -> R.color.success_green
                        else -> R.color.text_primary
                    }

                    binding.statusText.setTextColor(
                        ContextCompat.getColor(this@MainActivity, statusColor)
                    )
                }
            }
        }
    }
}