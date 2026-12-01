package com.example.data.repository

import com.example.data.local.AchievementEntity
import com.example.data.local.AchievementSeed
import com.example.data.local.ActiveSessionEntity
import com.example.data.local.AttemptAnswerEntity
import com.example.data.local.QuestionBankSeed
import com.example.data.local.SmartIqDao
import com.example.data.local.TestAttemptEntity
import com.example.data.local.UserProfileEntity
import com.example.data.model.CustomTestRequest
import com.example.data.model.IqDifficulty
import com.example.data.model.IqQuestion
import com.example.data.model.IqScoreCalculator
import com.example.data.model.IqTopic
import com.example.data.model.TestMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt
import kotlin.random.Random

data class SessionLaunchPayload(
    val mode: TestMode,
    val titleVi: String,
    val titleEn: String,
    val questions: List<IqQuestion>,
    val timeLimitSec: Int, // 0 = untimed
    val instantFeedback: Boolean,
    val isDailyChallenge: Boolean = false,
    val dailyDateKey: String? = null
)

data class CompletedAttemptSummary(
    val attemptId: Long,
    val newlyUnlockedAchievementIds: List<String>
)

data class AttemptDetailData(
    val attempt: TestAttemptEntity,
    val items: List<ReviewedAnswerItem>,
    val topicBreakdown: Map<IqTopic, Pair<Int, Int>>
)

data class ReviewedAnswerItem(
    val question: IqQuestion,
    val selectedIndex: Int, // -1 if unanswered
    val isCorrect: Boolean
)

class IqRepository(private val dao: SmartIqDao) {

    val allQuestionsFlow: Flow<List<IqQuestion>> =
        dao.observeAllQuestions().map { list -> list.map { it.toDomain() } }

    val attemptsFlow: Flow<List<TestAttemptEntity>> = dao.observeAllAttempts()

    val allAnswersFlow: Flow<List<AttemptAnswerEntity>> = dao.observeAllAnswers()

    val activeSessionFlow: Flow<ActiveSessionEntity?> = dao.observeActiveSession()

    val achievementsFlow: Flow<List<AchievementEntity>> = dao.observeAchievements()

    val userProfileFlow: Flow<UserProfileEntity> =
        dao.observeUserProfile().map { it ?: UserProfileEntity() }

    fun observeTodayDailyCompleted(): Flow<Boolean> =
        dao.observeDailyCompleted(todayDateKey())

    suspend fun ensureInitialized() {
        val seedQuestions = QuestionBankSeed.allQuestions()
        if (dao.getQuestionCount() < seedQuestions.size) {
            dao.insertQuestions(seedQuestions)
        }
        if (dao.getAllAchievements().isEmpty()) {
            dao.insertAchievements(AchievementSeed.defaults())
        }
        if (dao.getUserProfile() == null) {
            dao.upsertUserProfile(UserProfileEntity())
        }
    }

    fun todayDateKey(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    suspend fun createSessionForMode(
        mode: TestMode,
        topic: IqTopic? = null,
        difficulty: IqDifficulty? = null,
        customRequest: CustomTestRequest? = null
    ): ActiveSessionEntity {
        ensureInitialized()
        val all = dao.getAllQuestions().map { it.toDomain() }
        val payload = when (mode) {
            TestMode.QUICK -> SessionLaunchPayload(
                mode = TestMode.QUICK,
                titleVi = TestMode.QUICK.titleVi,
                titleEn = TestMode.QUICK.titleEn,
                questions = pickBalancedQuestions(all, 10),
                timeLimitSec = 8 * 60,
                instantFeedback = false
            )
            TestMode.STANDARD -> SessionLaunchPayload(
                mode = TestMode.STANDARD,
                titleVi = TestMode.STANDARD.titleVi,
                titleEn = TestMode.STANDARD.titleEn,
                questions = pickBalancedQuestions(all, 20),
                timeLimitSec = 18 * 60,
                instantFeedback = false
            )
            TestMode.DEEP -> SessionLaunchPayload(
                mode = TestMode.DEEP,
                titleVi = TestMode.DEEP.titleVi,
                titleEn = TestMode.DEEP.titleEn,
                questions = pickBalancedQuestions(all, 30),
                timeLimitSec = 30 * 60,
                instantFeedback = false
            )
            TestMode.DAILY -> {
                val dateKey = todayDateKey()
                val seed = dateKey.hashCode().toLong()
                val seededList = all.shuffled(Random(seed)).take(8)
                SessionLaunchPayload(
                    mode = TestMode.DAILY,
                    titleVi = "Thử thách ngày $dateKey",
                    titleEn = "Daily Challenge ($dateKey)",
                    questions = seededList,
                    timeLimitSec = 10 * 60,
                    instantFeedback = false,
                    isDailyChallenge = true,
                    dailyDateKey = dateKey
                )
            }
            TestMode.TOPIC_PRACTICE -> {
                val targetTopic = topic ?: IqTopic.LOGICAL
                val filtered = all.filter { it.topic == targetTopic }.shuffled().take(15)
                SessionLaunchPayload(
                    mode = TestMode.TOPIC_PRACTICE,
                    titleVi = "Luyện tập: ${targetTopic.titleVi}",
                    titleEn = "Practice: ${targetTopic.titleEn}",
                    questions = filtered,
                    timeLimitSec = 0,
                    instantFeedback = true
                )
            }
            TestMode.DIFFICULTY_PRACTICE -> {
                val targetDiff = difficulty ?: IqDifficulty.MEDIUM
                val filtered = all.filter { it.difficulty == targetDiff }.shuffled().take(15)
                SessionLaunchPayload(
                    mode = TestMode.DIFFICULTY_PRACTICE,
                    titleVi = "Độ khó: ${targetDiff.titleVi}",
                    titleEn = "Difficulty: ${targetDiff.titleEn}",
                    questions = filtered,
                    timeLimitSec = 0,
                    instantFeedback = true
                )
            }
            TestMode.RANDOM_BANK -> SessionLaunchPayload(
                mode = TestMode.RANDOM_BANK,
                titleVi = TestMode.RANDOM_BANK.titleVi,
                titleEn = TestMode.RANDOM_BANK.titleEn,
                questions = all.shuffled().take(15),
                timeLimitSec = 15 * 60,
                instantFeedback = false
            )
            TestMode.CUSTOM -> {
                val req = customRequest ?: CustomTestRequest()
                val filtered = all.filter {
                    it.topic in req.topics && it.difficulty in req.difficulties
                }.ifEmpty { all }
                val selected = filtered.shuffled().take(req.questionCount.coerceIn(5, filtered.size))
                SessionLaunchPayload(
                    mode = TestMode.CUSTOM,
                    titleVi = "Đề tùy chỉnh (${selected.size} câu)",
                    titleEn = "Custom Test (${selected.size} Qs)",
                    questions = selected,
                    timeLimitSec = req.timeLimitMinutes * 60,
                    instantFeedback = req.instantFeedback
                )
            }
        }

        val now = System.currentTimeMillis()
        val activeSession = ActiveSessionEntity(
            sessionId = 1,
            mode = payload.mode.key,
            titleVi = payload.titleVi,
            titleEn = payload.titleEn,
            questionIdsCsv = payload.questions.joinToString(",") { it.id.toString() },
            answersCsv = "",
            flaggedCsv = "",
            currentIndex = 0,
            remainingSeconds = if (payload.timeLimitSec > 0) payload.timeLimitSec else -1,
            totalTimeSeconds = payload.timeLimitSec,
            instantFeedback = payload.instantFeedback,
            isDailyChallenge = payload.isDailyChallenge,
            dailyDateKey = payload.dailyDateKey,
            startedAt = now,
            updatedAt = now
        )
        dao.saveActiveSession(activeSession)
        return activeSession
    }

    private fun pickBalancedQuestions(all: List<IqQuestion>, count: Int): List<IqQuestion> {
        val byTopic = IqTopic.entries.associateWith { t -> all.filter { it.topic == t }.shuffled().toMutableList() }
        val chosen = mutableListOf<IqQuestion>()
        var round = 0
        while (chosen.size < count && round < 15) {
            for (topic in IqTopic.entries) {
                if (chosen.size >= count) break
                val bucket = byTopic[topic]
                if (!bucket.isNullOrEmpty()) {
                    chosen.add(bucket.removeAt(0))
                }
            }
            round++
        }
        return chosen.sortedBy { it.difficulty.ordinal }.let { list ->
            // Mild progressive ramp: easier questions first, harder near end
            val chunk1 = list.take(list.size / 3).shuffled()
            val chunk2 = list.drop(list.size / 3).take(list.size / 3).shuffled()
            val chunk3 = list.drop((list.size / 3) * 2).shuffled()
            chunk1 + chunk2 + chunk3
        }
    }

    suspend fun getActiveSession(): ActiveSessionEntity? = dao.getActiveSession()

    suspend fun saveActiveSession(session: ActiveSessionEntity) {
        dao.saveActiveSession(session.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun clearActiveSession() {
        dao.clearActiveSession()
    }

    suspend fun getQuestionsForSession(session: ActiveSessionEntity): List<IqQuestion> {
        val ids = session.questionIdsCsv.split(",").mapNotNull { it.trim().toIntOrNull() }
        if (ids.isEmpty()) return emptyList()
        val fetched = dao.getQuestionsByIds(ids).associateBy { it.id }
        return ids.mapNotNull { fetched[it]?.toDomain() }
    }

    suspend fun completeAndGradeSession(
        session: ActiveSessionEntity,
        questions: List<IqQuestion>,
        selectedAnswers: Map<Int, Int>,
        elapsedSec: Int
    ): CompletedAttemptSummary {
        val correctCount = questions.count { q -> selectedAnswers[q.id] == q.correctIndex }
        val total = questions.size.coerceAtLeast(1)
        val accuracy = ((correctCount.toDouble() / total) * 100.0).roundToInt()
        val iqScore = IqScoreCalculator.calculateIq(
            questions = questions,
            selectedAnswers = selectedAnswers,
            durationSec = elapsedSec,
            totalAllowedSec = session.totalTimeSeconds
        )

        val breakdownMap = mutableMapOf<IqTopic, Pair<Int, Int>>()
        for (q in questions) {
            val prev = breakdownMap[q.topic] ?: (0 to 0)
            val inc = if (selectedAnswers[q.id] == q.correctIndex) 1 else 0
            breakdownMap[q.topic] = (prev.first + inc) to (prev.second + 1)
        }
        val breakdownCsv = breakdownMap.entries.joinToString(";") { (topic, pair) ->
            "${topic.key}:${pair.first}:${pair.second}"
        }

        val now = System.currentTimeMillis()
        val attemptId = dao.insertAttempt(
            TestAttemptEntity(
                mode = session.mode,
                titleVi = session.titleVi,
                titleEn = session.titleEn,
                startedAt = session.startedAt,
                completedAt = now,
                iqScore = iqScore,
                accuracyPercent = accuracy,
                correctCount = correctCount,
                totalQuestions = questions.size,
                durationSec = elapsedSec.coerceAtLeast(1),
                topicBreakdownCsv = breakdownCsv,
                isDailyChallenge = session.isDailyChallenge,
                dailyDateKey = session.dailyDateKey
            )
        )

        val answerEntities = questions.mapIndexed { idx, q ->
            val picked = selectedAnswers[q.id] ?: -1
            AttemptAnswerEntity(
                attemptId = attemptId,
                questionId = q.id,
                selectedIndex = picked,
                isCorrect = picked == q.correctIndex,
                orderIndex = idx
            )
        }
        dao.insertAnswers(answerEntities)
        dao.clearActiveSession()

        val newlyUnlocked = evaluateAndUpdateAchievements(
            latestAttemptIq = iqScore,
            latestAccuracy = accuracy,
            latestMode = TestMode.fromKey(session.mode),
            latestIsDaily = session.isDailyChallenge
        )

        return CompletedAttemptSummary(
            attemptId = attemptId,
            newlyUnlockedAchievementIds = newlyUnlocked
        )
    }

    private suspend fun evaluateAndUpdateAchievements(
        latestAttemptIq: Int,
        latestAccuracy: Int,
        latestMode: TestMode,
        latestIsDaily: Boolean
    ): List<String> {
        val currentAchievements = dao.getAllAchievements().ifEmpty { AchievementSeed.defaults() }
        val allAttempts = dao.getAllAttempts()
        val allQuestionsMap = dao.getAllQuestions().associateBy { it.id }

        val totalCorrectOverall = allAttempts.sumOf { it.correctCount }
        val bestIq = maxOf(latestAttemptIq, allAttempts.maxOfOrNull { it.iqScore } ?: 0)
        val streak = computeDailyStreak(allAttempts)

        // Check how many distinct topics have >= 1 correct answer across attempts
        val topicsSolved = mutableSetOf<String>()
        for (attempt in allAttempts) {
            attempt.topicBreakdownCsv.split(";").forEach { entry ->
                val parts = entry.split(":")
                if (parts.size == 3 && (parts[1].toIntOrNull() ?: 0) > 0) {
                    topicsSolved.add(parts[0])
                }
            }
        }
        // Safeguard using question bank count reference
        val _unused = allQuestionsMap.size

        val now = System.currentTimeMillis()
        val newlyUnlocked = mutableListOf<String>()

        val updated = currentAchievements.map { ach ->
            val newProgress = when (ach.id) {
                "first_test" -> allAttempts.size.coerceAtMost(1)
                "iq_115" -> bestIq.coerceAtMost(115)
                "iq_130" -> bestIq.coerceAtMost(130)
                "perfect_score" -> if (latestAccuracy == 100 || ach.isUnlocked) 1 else 0
                "daily_first" -> if (latestIsDaily || allAttempts.any { it.isDailyChallenge }) 1 else 0
                "streak_3" -> streak.coerceAtMost(3)
                "deep_diver" -> if (latestMode == TestMode.DEEP || allAttempts.any { it.mode == TestMode.DEEP.key }) 1 else 0
                "custom_architect" -> if (latestMode == TestMode.CUSTOM || allAttempts.any { it.mode == TestMode.CUSTOM.key }) 1 else 0
                "solved_50" -> totalCorrectOverall.coerceAtMost(50)
                "all_topics" -> topicsSolved.size.coerceAtMost(6)
                else -> ach.progress
            }
            val nowUnlocked = ach.isUnlocked || newProgress >= ach.target
            if (!ach.isUnlocked && nowUnlocked) {
                newlyUnlocked.add(ach.id)
            }
            ach.copy(
                progress = maxOf(ach.progress, newProgress),
                isUnlocked = nowUnlocked,
                unlockedAt = if (!ach.isUnlocked && nowUnlocked) now else ach.unlockedAt
            )
        }
        dao.insertAchievements(updated)
        return newlyUnlocked
    }

    fun computeDailyStreak(attempts: List<TestAttemptEntity>): Int {
        if (attempts.isEmpty()) return 0
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val distinctDays = attempts.map { sdf.format(Date(it.completedAt)) }.toSet()

        val cal = Calendar.getInstance()
        val today = sdf.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val yesterday = sdf.format(cal.time)

        val startCal = Calendar.getInstance()
        if (today !in distinctDays) {
            if (yesterday !in distinctDays) return 0
            startCal.add(Calendar.DAY_OF_YEAR, -1)
        }

        var streak = 0
        while (true) {
            val key = sdf.format(startCal.time)
            if (key in distinctDays) {
                streak++
                startCal.add(Calendar.DAY_OF_YEAR, -1)
            } else {
                break
            }
        }
        return streak
    }

    suspend fun getAttemptDetail(attemptId: Long): AttemptDetailData? {
        val attempt = dao.getAttemptById(attemptId) ?: return null
        val answers = dao.getAnswersForAttempt(attemptId)
        val qIds = answers.map { it.questionId }
        val qMap = dao.getQuestionsByIds(qIds).associateBy { it.id }

        val items = answers.mapNotNull { ans ->
            val q = qMap[ans.questionId]?.toDomain() ?: return@mapNotNull null
            ReviewedAnswerItem(
                question = q,
                selectedIndex = ans.selectedIndex,
                isCorrect = ans.isCorrect
            )
        }

        val breakdown = parseTopicBreakdown(attempt.topicBreakdownCsv)
        return AttemptDetailData(attempt, items, breakdown)
    }

    fun parseTopicBreakdown(csv: String): Map<IqTopic, Pair<Int, Int>> {
        if (csv.isBlank()) return emptyMap()
        val result = linkedMapOf<IqTopic, Pair<Int, Int>>()
        csv.split(";").forEach { entry ->
            val parts = entry.split(":")
            if (parts.size == 3) {
                val topic = IqTopic.fromKey(parts[0])
                val correct = parts[1].toIntOrNull() ?: 0
                val total = parts[2].toIntOrNull() ?: 0
                result[topic] = correct to total
            }
        }
        return result
    }

    suspend fun updateUserProfile(displayName: String, avatarIndex: Int, goalIq: Int) {
        val current = dao.getUserProfile() ?: UserProfileEntity()
        dao.upsertUserProfile(
            current.copy(
                displayName = displayName.trim().ifBlank { current.displayName },
                avatarIndex = avatarIndex.coerceIn(0, 5),
                goalIq = goalIq.coerceIn(90, 150)
            )
        )
    }

    suspend fun resetAllProgress() {
        dao.clearActiveSession()
        dao.clearAllAnswers()
        dao.clearAllAttempts()
        dao.insertAchievements(AchievementSeed.defaults())
    }
}
