package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SmartIqDao {

    // Questions
    @Query("SELECT * FROM questions ORDER BY id ASC")
    fun observeAllQuestions(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions ORDER BY id ASC")
    suspend fun getAllQuestions(): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE id IN (:ids)")
    suspend fun getQuestionsByIds(ids: List<Int>): List<QuestionEntity>

    @Query("SELECT COUNT(*) FROM questions")
    suspend fun getQuestionCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuestionEntity>)

    // Test Attempts
    @Query("SELECT * FROM test_attempts ORDER BY completedAt DESC")
    fun observeAllAttempts(): Flow<List<TestAttemptEntity>>

    @Query("SELECT * FROM test_attempts ORDER BY completedAt DESC")
    suspend fun getAllAttempts(): List<TestAttemptEntity>

    @Query("SELECT * FROM test_attempts WHERE id = :attemptId LIMIT 1")
    suspend fun getAttemptById(attemptId: Long): TestAttemptEntity?

    @Query("SELECT EXISTS(SELECT 1 FROM test_attempts WHERE isDailyChallenge = 1 AND dailyDateKey = :dateKey)")
    fun observeDailyCompleted(dateKey: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: TestAttemptEntity): Long

    @Query("DELETE FROM test_attempts")
    suspend fun clearAllAttempts()

    // Attempt Answers
    @Query("SELECT * FROM attempt_answers WHERE attemptId = :attemptId ORDER BY orderIndex ASC")
    suspend fun getAnswersForAttempt(attemptId: Long): List<AttemptAnswerEntity>

    @Query("SELECT * FROM attempt_answers")
    fun observeAllAnswers(): Flow<List<AttemptAnswerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnswers(answers: List<AttemptAnswerEntity>)

    @Query("DELETE FROM attempt_answers")
    suspend fun clearAllAnswers()

    // Active Session (Auto-Save & Crash Recovery)
    @Query("SELECT * FROM active_sessions WHERE sessionId = 1 LIMIT 1")
    fun observeActiveSession(): Flow<ActiveSessionEntity?>

    @Query("SELECT * FROM active_sessions WHERE sessionId = 1 LIMIT 1")
    suspend fun getActiveSession(): ActiveSessionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveActiveSession(session: ActiveSessionEntity)

    @Query("DELETE FROM active_sessions")
    suspend fun clearActiveSession()

    // Achievements
    @Query("SELECT * FROM achievements ORDER BY isUnlocked DESC, id ASC")
    fun observeAchievements(): Flow<List<AchievementEntity>>

    @Query("SELECT * FROM achievements")
    suspend fun getAllAchievements(): List<AchievementEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievements(achievements: List<AchievementEntity>)

    // User Profile
    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    fun observeUserProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    suspend fun getUserProfile(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserProfile(profile: UserProfileEntity)
}
