package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.IqDifficulty
import com.example.data.model.IqQuestion
import com.example.data.model.IqTopic

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey val id: Int,
    val topic: String,
    val difficulty: String,
    val promptVi: String,
    val promptEn: String,
    val visualSpec: String? = null,
    val optionsVi: String, // Pipe-separated 4 options
    val optionsEn: String,
    val correctIndex: Int,
    val explanationVi: String,
    val explanationEn: String,
    val timeTargetSec: Int = 45
) {
    fun toDomain(): IqQuestion = IqQuestion(
        id = id,
        topic = IqTopic.fromKey(topic),
        difficulty = IqDifficulty.fromKey(difficulty),
        promptVi = promptVi,
        promptEn = promptEn,
        visualSpec = visualSpec,
        optionsVi = optionsVi.split("||"),
        optionsEn = optionsEn.split("||"),
        correctIndex = correctIndex,
        explanationVi = explanationVi,
        explanationEn = explanationEn,
        timeTargetSec = timeTargetSec
    )
}

@Entity(tableName = "test_attempts")
data class TestAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val mode: String,
    val titleVi: String,
    val titleEn: String,
    val startedAt: Long,
    val completedAt: Long,
    val iqScore: Int,
    val accuracyPercent: Int,
    val correctCount: Int,
    val totalQuestions: Int,
    val durationSec: Int,
    val topicBreakdownCsv: String, // TOPIC:correct:total;TOPIC2:correct:total
    val isDailyChallenge: Boolean = false,
    val dailyDateKey: String? = null
)

@Entity(tableName = "attempt_answers")
data class AttemptAnswerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val attemptId: Long,
    val questionId: Int,
    val selectedIndex: Int, // -1 if unanswered
    val isCorrect: Boolean,
    val orderIndex: Int
)

@Entity(tableName = "active_sessions")
data class ActiveSessionEntity(
    @PrimaryKey val sessionId: Int = 1, // Singleton row for crash/exit recovery
    val mode: String,
    val titleVi: String,
    val titleEn: String,
    val questionIdsCsv: String,
    val answersCsv: String, // "qId:selectedIdx;qId:selectedIdx"
    val flaggedCsv: String, // "qId,qId"
    val currentIndex: Int,
    val remainingSeconds: Int, // -1 if untimed
    val totalTimeSeconds: Int, // 0 if untimed
    val instantFeedback: Boolean,
    val isDailyChallenge: Boolean,
    val dailyDateKey: String?,
    val startedAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val titleVi: String,
    val titleEn: String,
    val descriptionVi: String,
    val descriptionEn: String,
    val iconKey: String,
    val progress: Int = 0,
    val target: Int = 1,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long? = null
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val displayName: String = "Nhà tư duy",
    val avatarIndex: Int = 0,
    val goalIq: Int = 125,
    val dailyGoalQuestions: Int = 10,
    val createdAt: Long = System.currentTimeMillis()
)
