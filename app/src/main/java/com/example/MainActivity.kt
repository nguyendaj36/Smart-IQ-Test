package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.SmartIqDatabase
import com.example.data.repository.AiExplanationRepository
import com.example.data.repository.FeedbackManager
import com.example.data.repository.IqRepository
import com.example.data.repository.SettingsRepository
import com.example.data.repository.configureAppCheck
import com.example.ui.navigation.SmartIqApp
import com.example.ui.theme.SmartIqTheme
import com.example.ui.viewmodel.AppViewModel
import com.example.ui.viewmodel.ResultViewModel
import com.example.ui.viewmodel.TestSessionViewModel

class MainActivity : ComponentActivity() {

    private lateinit var iqRepository: IqRepository
    private lateinit var settingsRepository: SettingsRepository
    private lateinit var feedbackManager: FeedbackManager
    private lateinit var aiRepository: AiExplanationRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent BEFORE UI, ViewModels, or Firebase calls.
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        val db = SmartIqDatabase.getInstance(applicationContext)
        iqRepository = IqRepository(db.smartIqDao())
        settingsRepository = SettingsRepository(applicationContext)
        feedbackManager = FeedbackManager(applicationContext)
        aiRepository = AiExplanationRepository()

        val factory = SmartIqViewModelFactory(
            iqRepository = iqRepository,
            settingsRepository = settingsRepository,
            feedbackManager = feedbackManager,
            aiRepository = aiRepository
        )

        setContent {
            val appViewModel: AppViewModel = viewModel(factory = factory)
            val testSessionViewModel: TestSessionViewModel = viewModel(factory = factory)
            val resultViewModel: ResultViewModel = viewModel(factory = factory)

            val settings by appViewModel.settings.collectAsStateWithLifecycle()

            SmartIqTheme(
                themeMode = settings.themeMode,
                fontScale = settings.fontScale
            ) {
                SmartIqApp(
                    appViewModel = appViewModel,
                    testSessionViewModel = testSessionViewModel,
                    resultViewModel = resultViewModel
                )
            }
        }
    }
}

private class SmartIqViewModelFactory(
    private val iqRepository: IqRepository,
    private val settingsRepository: SettingsRepository,
    private val feedbackManager: FeedbackManager,
    private val aiRepository: AiExplanationRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AppViewModel::class.java) -> {
                AppViewModel(iqRepository, settingsRepository) as T
            }
            modelClass.isAssignableFrom(TestSessionViewModel::class.java) -> {
                TestSessionViewModel(iqRepository, feedbackManager) as T
            }
            modelClass.isAssignableFrom(ResultViewModel::class.java) -> {
                ResultViewModel(iqRepository, aiRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
