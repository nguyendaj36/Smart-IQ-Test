package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ActiveSessionEntity
import com.example.data.model.IqQuestion
import com.example.data.model.TestMode
import com.example.data.repository.FeedbackManager
import com.example.data.repository.IqRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TestSessionUiState(
    val isLoading: Boolean = true,
    val session: ActiveSessionEntity? = null,
    val questions: List<IqQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val flaggedQuestionIds: Set<Int> = emptySet(),
    val remainingSeconds: Int = -1, // -1 if untimed
    val elapsedSeconds: Int = 0,
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null
) {
    val currentQuestion: IqQuestion? get() = questions.getOrNull(currentIndex)
    val answeredCount: Int get() = selectedAnswers.size
    val isTimed: Boolean get() = (session?.totalTimeSeconds ?: 0) > 0
    val instantFeedback: Boolean get() = session?.instantFeedback == true
    val mode: TestMode get() = TestMode.fromKey(session?.mode ?: TestMode.STANDARD.key)
}

class TestSessionViewModel(
    private val iqRepository: IqRepository,
    private val feedbackManager: FeedbackManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(TestSessionUiState())
    val uiState: StateFlow<TestSessionUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var autoSubmitCallback: ((Long, List<String>) -> Unit)? = null

    fun loadActiveSession(onCompleted: (Long, List<String>) -> Unit) {
        autoSubmitCallback = onCompleted
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val session = iqRepository.getActiveSession()
                if (session == null) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Không tìm thấy bài làm đang hoạt động."
                        )
                    }
                    return@launch
                }
                val questions = iqRepository.getQuestionsForSession(session)
                val parsedAnswers = parseAnswersCsv(session.answersCsv)
                val parsedFlags = session.flaggedCsv.split(",")
                    .mapNotNull { it.trim().toIntOrNull() }.toSet()

                val elapsed = if (session.totalTimeSeconds > 0 && session.remainingSeconds >= 0) {
                    (session.totalTimeSeconds - session.remainingSeconds).coerceAtLeast(0)
                } else {
                    ((System.currentTimeMillis() - session.startedAt) / 1000L).toInt().coerceAtLeast(0)
                }

                _uiState.value = TestSessionUiState(
                    isLoading = false,
                    session = session,
                    questions = questions,
                    currentIndex = session.currentIndex.coerceIn(0, (questions.size - 1).coerceAtLeast(0)),
                    selectedAnswers = parsedAnswers,
                    flaggedQuestionIds = parsedFlags,
                    remainingSeconds = session.remainingSeconds,
                    elapsedSeconds = elapsed
                )
                startTimer()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.localizedMessage ?: "Lỗi tải phiên kiểm tra."
                    )
                }
            }
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            var tickCount = 0
            while (true) {
                delay(1000L)
                val state = _uiState.value
                if (state.isLoading || state.isSubmitting || state.session == null) continue

                tickCount++
                if (state.isTimed) {
                    val nextRemaining = (state.remainingSeconds - 1).coerceAtLeast(0)
                    _uiState.update {
                        it.copy(
                            remainingSeconds = nextRemaining,
                            elapsedSeconds = it.elapsedSeconds + 1
                        )
                    }
                    if (tickCount % 5 == 0 || nextRemaining <= 10) {
                        persistCurrentState()
                    }
                    if (nextRemaining == 0) {
                        submitSession(soundEnabled = true, vibrationEnabled = true)
                        break
                    }
                } else {
                    _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
                    if (tickCount % 10 == 0) {
                        persistCurrentState()
                    }
                }
            }
        }
    }

    fun selectOption(
        questionId: Int,
        optionIndex: Int,
        soundEnabled: Boolean,
        vibrationEnabled: Boolean
    ) {
        val state = _uiState.value
        val question = state.questions.firstOrNull { it.id == questionId } ?: return
        // In instant feedback practice mode, lock first choice so user sees honest mastery
        if (state.instantFeedback && state.selectedAnswers.containsKey(questionId)) {
            return
        }

        val updatedAnswers = state.selectedAnswers.toMutableMap().apply {
            put(questionId, optionIndex)
        }
        _uiState.update { it.copy(selectedAnswers = updatedAnswers) }

        if (state.instantFeedback) {
            feedbackManager.playResultFeedback(
                isCorrect = optionIndex == question.correctIndex,
                soundEnabled = soundEnabled,
                vibrationEnabled = vibrationEnabled
            )
        } else {
            feedbackManager.playSelectionFeedback(soundEnabled, vibrationEnabled)
        }

        viewModelScope.launch { persistCurrentState() }
    }

    fun goToIndex(index: Int) {
        val maxIdx = (_uiState.value.questions.size - 1).coerceAtLeast(0)
        val clamped = index.coerceIn(0, maxIdx)
        _uiState.update { it.copy(currentIndex = clamped) }
        viewModelScope.launch { persistCurrentState() }
    }

    fun nextQuestion() = goToIndex(_uiState.value.currentIndex + 1)
    fun previousQuestion() = goToIndex(_uiState.value.currentIndex - 1)

    fun toggleFlag(questionId: Int) {
        _uiState.update { state ->
            val nextFlags = state.flaggedQuestionIds.toMutableSet()
            if (!nextFlags.add(questionId)) nextFlags.remove(questionId)
            state.copy(flaggedQuestionIds = nextFlags)
        }
        viewModelScope.launch { persistCurrentState() }
    }

    fun saveAndPause(onSaved: () -> Unit) {
        timerJob?.cancel()
        viewModelScope.launch {
            persistCurrentState()
            onSaved()
        }
    }

    fun submitSession(soundEnabled: Boolean, vibrationEnabled: Boolean) {
        val state = _uiState.value
        val session = state.session ?: return
        if (state.isSubmitting) return

        timerJob?.cancel()
        _uiState.update { it.copy(isSubmitting = true) }

        viewModelScope.launch {
            try {
                val summary = iqRepository.completeAndGradeSession(
                    session = session,
                    questions = state.questions,
                    selectedAnswers = state.selectedAnswers,
                    elapsedSec = state.elapsedSeconds.coerceAtLeast(1)
                )
                feedbackManager.playCompleteFeedback(soundEnabled, vibrationEnabled)
                autoSubmitCallback?.invoke(summary.attemptId, summary.newlyUnlockedAchievementIds)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isSubmitting = false,
                        errorMessage = e.localizedMessage ?: "Không thể chấm điểm bài làm."
                    )
                }
            }
        }
    }

    private suspend fun persistCurrentState() {
        val state = _uiState.value
        val session = state.session ?: return
        val answersCsv = state.selectedAnswers.entries.joinToString(";") { "${it.key}:${it.value}" }
        val flaggedCsv = state.flaggedQuestionIds.joinToString(",")
        iqRepository.saveActiveSession(
            session.copy(
                answersCsv = answersCsv,
                flaggedCsv = flaggedCsv,
                currentIndex = state.currentIndex,
                remainingSeconds = state.remainingSeconds
            )
        )
    }

    private fun parseAnswersCsv(csv: String): Map<Int, Int> {
        if (csv.isBlank()) return emptyMap()
        val result = mutableMapOf<Int, Int>()
        csv.split(";").forEach { pair ->
            val parts = pair.split(":")
            if (parts.size == 2) {
                val qId = parts[0].toIntOrNull()
                val ans = parts[1].toIntOrNull()
                if (qId != null && ans != null) {
                    result[qId] = ans
                }
            }
        }
        return result
    }

    override fun onCleared() {
        timerJob?.cancel()
        super.onCleared()
    }
}
