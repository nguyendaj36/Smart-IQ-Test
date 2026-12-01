package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AchievementEntity
import com.example.data.local.ActiveSessionEntity
import com.example.data.local.TestAttemptEntity
import com.example.data.local.UserProfileEntity
import com.example.data.model.AppLanguage
import com.example.data.model.CustomTestRequest
import com.example.data.model.IqDifficulty
import com.example.data.model.IqQuestion
import com.example.data.model.IqTopic
import com.example.data.model.TestMode
import com.example.data.model.ThemeMode
import com.example.data.model.TopicStatSummary
import com.example.data.repository.AppSettings
import com.example.data.repository.IqRepository
import com.example.data.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

data class DashboardUiState(
    val isReady: Boolean = false,
    val profile: UserProfileEntity = UserProfileEntity(),
    val attempts: List<TestAttemptEntity> = emptyList(),
    val allQuestions: List<IqQuestion> = emptyList(),
    val activeSession: ActiveSessionEntity? = null,
    val achievements: List<AchievementEntity> = emptyList(),
    val isDailyCompleted: Boolean = false,
    val bestIq: Int? = null,
    val latestIq: Int? = null,
    val averageIq: Int? = null,
    val totalSolvedCorrect: Int = 0,
    val streakDays: Int = 0,
    val topicStats: List<TopicStatSummary> = emptyList(),
    val errorMessage: String? = null
)

class AppViewModel(
    private val iqRepository: IqRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val settings: StateFlow<AppSettings> = settingsRepository.settingsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AppSettings()
    )

    private val _errorMessage = MutableStateFlow<String?>(null)

    private val coreDataFlow = combine(
        iqRepository.userProfileFlow,
        iqRepository.attemptsFlow,
        iqRepository.allQuestionsFlow,
        iqRepository.activeSessionFlow,
        iqRepository.achievementsFlow
    ) { profile, attempts, questions, activeSession, achievements ->
        CoreTuple(profile, attempts, questions, activeSession, achievements)
    }

    val dashboardState: StateFlow<DashboardUiState> = combine(
        coreDataFlow,
        iqRepository.observeTodayDailyCompleted(),
        _errorMessage
    ) { core, dailyDone, err ->
        val attempts = core.attempts
        val bestIq = attempts.maxOfOrNull { it.iqScore }
        val latestIq = attempts.firstOrNull()?.iqScore
        val averageIq = if (attempts.isNotEmpty()) {
            attempts.map { it.iqScore }.average().roundToInt()
        } else null
        val totalCorrect = attempts.sumOf { it.correctCount }
        val streak = iqRepository.computeDailyStreak(attempts)

        // Aggregate per-topic performance across all attempts
        val topicTotals = mutableMapOf<IqTopic, Pair<Int, Int>>()
        for (attempt in attempts) {
            val map = iqRepository.parseTopicBreakdown(attempt.topicBreakdownCsv)
            map.forEach { (topic, pair) ->
                val cur = topicTotals[topic] ?: (0 to 0)
                topicTotals[topic] = (cur.first + pair.first) to (cur.second + pair.second)
            }
        }
        val questionCountsByTopic = core.questions.groupingBy { it.topic }.eachCount()
        val topicStats = IqTopic.entries.map { topic ->
            val stats = topicTotals[topic] ?: (0 to 0)
            TopicStatSummary(
                topic = topic,
                totalAnswered = stats.second,
                correctCount = stats.first,
                questionBankCount = questionCountsByTopic[topic] ?: 0
            )
        }

        DashboardUiState(
            isReady = core.questions.isNotEmpty(),
            profile = core.profile,
            attempts = attempts,
            allQuestions = core.questions,
            activeSession = core.activeSession,
            achievements = core.achievements,
            isDailyCompleted = dailyDone,
            bestIq = bestIq,
            latestIq = latestIq,
            averageIq = averageIq,
            totalSolvedCorrect = totalCorrect,
            streakDays = streak,
            topicStats = topicStats,
            errorMessage = err
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState()
    )

    init {
        viewModelScope.launch {
            runCatching { iqRepository.ensureInitialized() }
                .onFailure { _errorMessage.value = it.localizedMessage ?: "Database init error" }
        }
    }

    fun startNewSession(
        mode: TestMode,
        topic: IqTopic? = null,
        difficulty: IqDifficulty? = null,
        customRequest: CustomTestRequest? = null,
        onReady: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                iqRepository.createSessionForMode(mode, topic, difficulty, customRequest)
                onReady()
            } catch (e: Exception) {
                _errorMessage.value = e.localizedMessage ?: "Cannot start test session"
            }
        }
    }

    fun discardActiveSession() {
        viewModelScope.launch {
            iqRepository.clearActiveSession()
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }

    // Settings mutations
    fun setThemeMode(mode: ThemeMode) = viewModelScope.launch { settingsRepository.setThemeMode(mode) }
    fun setLanguage(lang: AppLanguage) = viewModelScope.launch { settingsRepository.setLanguage(lang) }
    fun setSoundEnabled(enabled: Boolean) = viewModelScope.launch { settingsRepository.setSoundEnabled(enabled) }
    fun setVibrationEnabled(enabled: Boolean) = viewModelScope.launch { settingsRepository.setVibrationEnabled(enabled) }
    fun setFontScale(scale: Float) = viewModelScope.launch { settingsRepository.setFontScale(scale) }
    fun setOneHandedMode(enabled: Boolean) = viewModelScope.launch { settingsRepository.setOneHandedMode(enabled) }
    fun setShowTimerWarning(enabled: Boolean) = viewModelScope.launch { settingsRepository.setShowTimerWarning(enabled) }
    fun setNotificationsEnabled(enabled: Boolean) = viewModelScope.launch { settingsRepository.setNotificationsEnabled(enabled) }
    fun setReminderTime(hour: Int, minute: Int) = viewModelScope.launch { settingsRepository.setReminderTime(hour, minute) }

    // Profile mutations
    fun updateProfile(name: String, avatarIndex: Int, goalIq: Int) = viewModelScope.launch {
        iqRepository.updateUserProfile(name, avatarIndex, goalIq)
    }

    fun resetAllProgress() = viewModelScope.launch {
        iqRepository.resetAllProgress()
    }

    private data class CoreTuple(
        val profile: UserProfileEntity,
        val attempts: List<TestAttemptEntity>,
        val questions: List<IqQuestion>,
        val activeSession: ActiveSessionEntity?,
        val achievements: List<AchievementEntity>
    )
}
