package com.example.data.repository

import android.util.Log
import com.example.data.model.AppLanguage
import com.example.data.model.IqQuestion
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withTimeout
import java.util.concurrent.ConcurrentHashMap

private const val TAG = "AiExplanationRepo"

sealed interface AiTutorStreamEvent {
    data class Chunk(val accumulatedText: String) : AiTutorStreamEvent
    data class Completed(val fullText: String) : AiTutorStreamEvent
}

class AiExplanationRepository {

    // Ultra-fast Gemini 3 Flash-Lite model with compact output budget for near-instant TTFT.
    private val fastModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                temperature = 0.35f
                maxOutputTokens = 360
            }
        )
    }

    // Cache recent explanations in memory so reopening the same question/prompt is instantaneous.
    private val responseCache = ConcurrentHashMap<String, String>()

    fun streamExplanation(
        question: IqQuestion,
        selectedOptionIndex: Int?,
        userPrompt: String?,
        language: AppLanguage,
        forceRefresh: Boolean = false
    ): Flow<AiTutorStreamEvent> = flow {
        val normalizedPrompt = userPrompt?.trim().orEmpty()
        val cacheKey = "${question.id}|${selectedOptionIndex ?: -1}|${language.code}|$normalizedPrompt"

        if (!forceRefresh) {
            responseCache[cacheKey]?.let { cached ->
                emit(AiTutorStreamEvent.Completed(cached))
                return@flow
            }
        }

        val optionsText = question.options(language).mapIndexed { idx, text ->
            "${'A' + idx}. $text"
        }.joinToString(" | ")

        val correctLetter = 'A' + question.correctIndex
        val userChoiceText = if (selectedOptionIndex != null && selectedOptionIndex in 0..3) {
            "${'A' + selectedOptionIndex}"
        } else {
            "None"
        }

        val fullPrompt = if (language == AppLanguage.VI) {
            val task = if (normalizedPrompt.isNotEmpty()) {
                "Trả lời thẳng câu hỏi: $normalizedPrompt"
            } else {
                "Giải thích ngắn gọn tối đa 4 gạch đầu dòng: (1) Quy luật chính, (2) Vì sao $correctLetter đúng, (3) Mẹo nhận diện nhanh."
            }
            """
            Bạn là trợ lý giải câu hỏi IQ. Trả lời bằng tiếng Việt súc tích, rõ ý, dưới 140 từ.
            QUAN TRỌNG: Tuyệt đối KHÔNG dùng cú pháp LaTeX (như ${'$'}...${'$'}, \to, \times, ^\circ). Chỉ dùng văn bản thuần và ký hiệu Unicode chuẩn (→, ×, ÷, °, ², ³, ≠).
            Câu hỏi: ${question.promptVi}
            Lựa chọn: $optionsText
            Đáp án đúng: $correctLetter | Người dùng chọn: $userChoiceText
            Tóm tắt gốc: ${question.explanationVi}
            $task
            """.trimIndent()
        } else {
            val task = if (normalizedPrompt.isNotEmpty()) {
                "Answer directly: $normalizedPrompt"
            } else {
                "Explain concisely in max 4 short bullets: (1) Core rule, (2) Why $correctLetter is right, (3) Fast-recognition tip."
            }
            """
            You are a concise IQ tutor. Reply in clear English under 130 words, no fluff.
            IMPORTANT: NEVER use LaTeX syntax (no ${'$'}...${'$'}, \to, \times, ^\circ). Use plain text and standard Unicode symbols only (→, ×, ÷, °, ², ³, ≠).
            Question: ${question.promptEn}
            Choices: $optionsText
            Correct: $correctLetter | User picked: $userChoiceText
            Summary: ${question.explanationEn}
            $task
            """.trimIndent()
        }

        val accumulated = StringBuilder()
        try {
            withTimeout(45_000L) {
                fastModel.generateContentStream(fullPrompt).collect { chunk ->
                    val piece = chunk.text.orEmpty()
                    if (piece.isNotEmpty()) {
                        accumulated.append(piece)
                        emit(AiTutorStreamEvent.Chunk(accumulated.toString()))
                    }
                }
            }
            val resultText = accumulated.toString().trim()
            if (resultText.isBlank()) {
                throw IllegalStateException(
                    if (language == AppLanguage.VI) {
                        "Trợ lý AI không trả về nội dung. Vui lòng thử lại."
                    } else {
                        "AI Tutor returned an empty response. Please try again."
                    }
                )
            }
            responseCache[cacheKey] = resultText
            emit(AiTutorStreamEvent.Completed(resultText))
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "AI explanation timed out", e)
            throw e
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Firebase AI explanation failed", e)
            throw e
        }
    }.flowOn(Dispatchers.IO)
}
