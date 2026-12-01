package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.AppLanguage
import com.example.data.model.IqQuestion
import com.example.data.repository.AiExplanationRepository
import com.example.data.repository.AiTutorStreamEvent
import com.example.data.repository.AttemptDetailData
import com.example.data.repository.IqRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "ResultViewModel"

sealed interface AiTutorUiState {
    data object Idle : AiTutorUiState
    data object Loading : AiTutorUiState
    data class Streaming(val text: String) : AiTutorUiState
    data class Success(val text: String) : AiTutorUiState
    data class Error(val message: String) : AiTutorUiState
}

data class ResultUiState(
    val isLoading: Boolean = true,
    val detail: AttemptDetailData? = null,
    val errorMessage: String? = null
)

class ResultViewModel(
    private val iqRepository: IqRepository,
    private val aiRepository: AiExplanationRepository
) : ViewModel() {

    private val _resultState = MutableStateFlow(ResultUiState())
    val resultState: StateFlow<ResultUiState> = _resultState.asStateFlow()

    private val _aiState = MutableStateFlow<AiTutorUiState>(AiTutorUiState.Idle)
    val aiState: StateFlow<AiTutorUiState> = _aiState.asStateFlow()

    private var aiJob: Job? = null

    fun loadAttempt(attemptId: Long) {
        viewModelScope.launch {
            _resultState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val data = iqRepository.getAttemptDetail(attemptId)
                if (data == null) {
                    _resultState.update {
                        it.copy(isLoading = false, errorMessage = "Không tìm thấy dữ liệu bài thi.")
                    }
                } else {
                    _resultState.value = ResultUiState(isLoading = false, detail = data)
                }
            } catch (e: Exception) {
                _resultState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.localizedMessage ?: "Lỗi tải phân tích kết quả."
                    )
                }
            }
        }
    }

    fun requestAiExplanation(
        question: IqQuestion,
        selectedOptionIndex: Int?,
        userPrompt: String? = null,
        language: AppLanguage,
        forceRefresh: Boolean = false
    ) {
        aiJob?.cancel()
        aiJob = viewModelScope.launch {
            _aiState.value = AiTutorUiState.Loading
            try {
                aiRepository.streamExplanation(
                    question = question,
                    selectedOptionIndex = selectedOptionIndex,
                    userPrompt = userPrompt,
                    language = language,
                    forceRefresh = forceRefresh
                ).collect { event ->
                    when (event) {
                        is AiTutorStreamEvent.Chunk -> {
                            _aiState.value = AiTutorUiState.Streaming(event.accumulatedText)
                        }
                        is AiTutorStreamEvent.Completed -> {
                            _aiState.value = AiTutorUiState.Success(event.fullText)
                        }
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Tutor timed out", e)
                _aiState.value = AiTutorUiState.Error(
                    if (language == AppLanguage.VI) {
                        "Trợ lý AI phản hồi quá lâu (45 giây). Vui lòng kiểm tra kết nối mạng và thử lại."
                    } else {
                        "AI Tutor timed out after 45 seconds. Please check your connection and retry."
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Tutor explanation failed", e)
                _aiState.value = AiTutorUiState.Error(
                    e.localizedMessage ?: if (language == AppLanguage.VI) {
                        "Không thể kết nối Trợ lý AI. Lời giải ngoại tuyến vẫn luôn sẵn sàng bên dưới."
                    } else {
                        "Unable to reach AI Tutor. The offline explanation remains available."
                    }
                )
            }
        }
    }

    fun resetAiState() {
        aiJob?.cancel()
        _aiState.value = AiTutorUiState.Idle
    }
}
