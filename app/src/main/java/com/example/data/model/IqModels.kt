package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.DifficultyEasyColor
import com.example.ui.theme.DifficultyExpertColor
import com.example.ui.theme.DifficultyHardColor
import com.example.ui.theme.DifficultyMediumColor
import com.example.ui.theme.TopicAnalyticalColor
import com.example.ui.theme.TopicLogicalColor
import com.example.ui.theme.TopicNumericalColor
import com.example.ui.theme.TopicPatternColor
import com.example.ui.theme.TopicSpatialColor
import com.example.ui.theme.TopicVerbalColor
import kotlin.math.roundToInt

enum class AppLanguage(val code: String) {
    VI("vi"),
    EN("en")
}

enum class ThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark")
}

enum class IqTopic(
    val key: String,
    val titleVi: String,
    val titleEn: String,
    val subtitleVi: String,
    val subtitleEn: String,
    val accentColor: Color
) {
    LOGICAL(
        key = "LOGICAL",
        titleVi = "Tư duy Logic",
        titleEn = "Logical Reasoning",
        subtitleVi = "Suy luận mệnh đề, tam đoạn luận & chân lý",
        subtitleEn = "Deduction, syllogisms & conditional logic",
        accentColor = TopicLogicalColor
    ),
    NUMERICAL(
        key = "NUMERICAL",
        titleVi = "Dãy số & Toán học",
        titleEn = "Numerical Sequences",
        subtitleVi = "Quy luật cấp số, dãy ẩn & tính nhẩm nhanh",
        subtitleEn = "Number series, ratios & rapid arithmetic",
        accentColor = TopicNumericalColor
    ),
    SPATIAL(
        key = "SPATIAL",
        titleVi = "Hình học & Không gian",
        titleEn = "Spatial Visualization",
        subtitleVi = "Xoay hình, đối xứng, góc nhìn 2D & 3D",
        subtitleEn = "Rotations, reflections & geometric transforms",
        accentColor = TopicSpatialColor
    ),
    PATTERN(
        key = "PATTERN",
        titleVi = "Ma trận quy luật",
        titleEn = "Pattern Matrices",
        subtitleVi = "Ma trận Raven 3×3 & biến đổi biểu tượng",
        subtitleEn = "3×3 progressive matrices & symbol rules",
        accentColor = TopicPatternColor
    ),
    VERBAL(
        key = "VERBAL",
        titleVi = "Ngôn ngữ & Tương đồng",
        titleEn = "Verbal Analogies",
        subtitleVi = "Quan hệ ngữ nghĩa, loại trừ & khái niệm",
        subtitleEn = "Semantic analogies, odd-one-out & concepts",
        accentColor = TopicVerbalColor
    ),
    ANALYTICAL(
        key = "ANALYTICAL",
        titleVi = "Phân tích & Suy luận",
        titleEn = "Analytical Puzzles",
        subtitleVi = "Bài toán sắp xếp, thời gian & tối ưu hóa",
        subtitleEn = "Ordering, scheduling & deductive puzzles",
        accentColor = TopicAnalyticalColor
    );

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.VI) titleVi else titleEn
    fun subtitle(lang: AppLanguage): String = if (lang == AppLanguage.VI) subtitleVi else subtitleEn

    companion object {
        fun fromKey(key: String): IqTopic = entries.firstOrNull { it.key == key } ?: LOGICAL
    }
}

enum class IqDifficulty(
    val key: String,
    val titleVi: String,
    val titleEn: String,
    val weight: Double,
    val accentColor: Color
) {
    EASY("EASY", "Cơ bản", "Easy", 1.0, DifficultyEasyColor),
    MEDIUM("MEDIUM", "Trung bình", "Medium", 1.35, DifficultyMediumColor),
    HARD("HARD", "Nâng cao", "Hard", 1.75, DifficultyHardColor),
    EXPERT("EXPERT", "Chuyên gia", "Expert", 2.2, DifficultyExpertColor);

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.VI) titleVi else titleEn

    companion object {
        fun fromKey(key: String): IqDifficulty = entries.firstOrNull { it.key == key } ?: MEDIUM
    }
}

enum class TestMode(
    val key: String,
    val titleVi: String,
    val titleEn: String
) {
    QUICK("QUICK", "Kiểm tra IQ nhanh", "Quick IQ Test"),
    STANDARD("STANDARD", "Kiểm tra IQ tiêu chuẩn", "Standard IQ Test"),
    DEEP("DEEP", "Kiểm tra IQ chuyên sâu", "Deep IQ Test"),
    CUSTOM("CUSTOM", "Bài kiểm tra tùy chỉnh", "Custom IQ Test"),
    DAILY("DAILY", "Thử thách IQ hằng ngày", "Daily IQ Challenge"),
    TOPIC_PRACTICE("TOPIC_PRACTICE", "Luyện tập theo chủ đề", "Topic Practice"),
    DIFFICULTY_PRACTICE("DIFFICULTY_PRACTICE", "Luyện tập theo độ khó", "Difficulty Practice"),
    RANDOM_BANK("RANDOM_BANK", "Ngân hàng câu hỏi ngẫu nhiên", "Random Question Bank");

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.VI) titleVi else titleEn

    companion object {
        fun fromKey(key: String): TestMode = entries.firstOrNull { it.key == key } ?: STANDARD
    }
}

data class CustomTestRequest(
    val topics: Set<IqTopic> = IqTopic.entries.toSet(),
    val difficulties: Set<IqDifficulty> = IqDifficulty.entries.toSet(),
    val questionCount: Int = 15,
    val timeLimitMinutes: Int = 15, // 0 means untimed
    val instantFeedback: Boolean = false
)

data class IqQuestion(
    val id: Int,
    val topic: IqTopic,
    val difficulty: IqDifficulty,
    val promptVi: String,
    val promptEn: String,
    val visualSpec: String?,
    val optionsVi: List<String>,
    val optionsEn: List<String>,
    val correctIndex: Int,
    val explanationVi: String,
    val explanationEn: String,
    val timeTargetSec: Int
) {
    fun prompt(lang: AppLanguage): String = if (lang == AppLanguage.VI) promptVi else promptEn
    fun options(lang: AppLanguage): List<String> = if (lang == AppLanguage.VI) optionsVi else optionsEn
    fun explanation(lang: AppLanguage): String = if (lang == AppLanguage.VI) explanationVi else explanationEn
}

data class TopicStatSummary(
    val topic: IqTopic,
    val totalAnswered: Int,
    val correctCount: Int,
    val questionBankCount: Int
) {
    val accuracyPercent: Int
        get() = if (totalAnswered == 0) 0 else ((correctCount.toDouble() / totalAnswered) * 100).roundToInt()
}

data class IqClassification(
    val titleVi: String,
    val titleEn: String,
    val descriptionVi: String,
    val descriptionEn: String,
    val percentile: Int
) {
    fun title(lang: AppLanguage): String = if (lang == AppLanguage.VI) titleVi else titleEn
    fun description(lang: AppLanguage): String = if (lang == AppLanguage.VI) descriptionVi else descriptionEn
}

object IqScoreCalculator {

    fun calculateIq(
        questions: List<IqQuestion>,
        selectedAnswers: Map<Int, Int>,
        durationSec: Int,
        totalAllowedSec: Int
    ): Int {
        if (questions.isEmpty()) return 100

        var weightedCorrect = 0.0
        var totalWeight = 0.0
        for (q in questions) {
            totalWeight += q.difficulty.weight
            val picked = selectedAnswers[q.id]
            if (picked != null && picked == q.correctIndex) {
                weightedCorrect += q.difficulty.weight
            }
        }
        val weightedRatio = if (totalWeight > 0) weightedCorrect / totalWeight else 0.0
        val avgDifficultyWeight = totalWeight / questions.size

        // Base IQ centered around 100 (range ~72 to 144 from weighted mastery)
        val difficultyAdjust = (avgDifficultyWeight - 1.45) * 8.0
        val baseIq = 74.0 + (weightedRatio * 68.0) + difficultyAdjust

        // Small speed efficiency bonus only when accuracy >= 60% and timed
        val speedBonus = if (weightedRatio >= 0.60 && totalAllowedSec > 0) {
            val timeRatio = (durationSec.toDouble() / totalAllowedSec.toDouble()).coerceIn(0.15, 1.0)
            ((1.0 - timeRatio) * 6.0 * weightedRatio)
        } else {
            0.0
        }

        return (baseIq + speedBonus).roundToInt().coerceIn(70, 150)
    }

    fun classify(iq: Int): IqClassification = when {
        iq >= 135 -> IqClassification(
            titleVi = "Thiên tài vượt trội",
            titleEn = "Exceptional Genius",
            descriptionVi = "Khả năng suy luận trừu tượng, nhận diện quy luật và giải quyết vấn đề ở nhóm top 1%.",
            descriptionEn = "Abstract reasoning, pattern synthesis, and problem-solving in the top 1%.",
            percentile = 99
        )
        iq >= 125 -> IqClassification(
            titleVi = "Rất cao",
            titleEn = "Very Superior",
            descriptionVi = "Tư duy logic sắc bén, xử lý nhanh các bài toán đa tầng và cấu trúc phức tạp.",
            descriptionEn = "Sharp logical reasoning and rapid mastery of multi-layered cognitive tasks.",
            percentile = 95
        )
        iq >= 115 -> IqClassification(
            titleVi = "Cao trên chuẩn",
            titleEn = "Superior",
            descriptionVi = "Năng lực phân tích và thích ứng tốt vượt mức trung bình phổ thông.",
            descriptionEn = "Strong analytical ability and cognitive adaptability well above average.",
            percentile = 84
        )
        iq >= 105 -> IqClassification(
            titleVi = "Khá tốt",
            titleEn = "High Average",
            descriptionVi = "Nền tảng suy luận vững vàng, có tiềm năng bứt phá khi luyện thêm các dạng nâng cao.",
            descriptionEn = "Solid reasoning foundation with strong upside on harder pattern challenges.",
            percentile = 68
        )
        iq >= 90 -> IqClassification(
            titleVi = "Trung bình chuẩn",
            titleEn = "Average",
            descriptionVi = "Đạt chuẩn nhận thức phổ thông. Luyện tập đều đặn theo từng chủ đề sẽ cải thiện tốc độ đáng kể.",
            descriptionEn = "Within the standard cognitive range. Targeted topic drills will lift speed and accuracy.",
            percentile = 50
        )
        else -> IqClassification(
            titleVi = "Đang phát triển",
            titleEn = "Developing",
            descriptionVi = "Hãy bắt đầu từ chế độ Luyện tập Cơ bản với giải thích từng bước để xây nền tảng quy luật.",
            descriptionEn = "Start with Easy Practice mode and step-by-step explanations to build pattern fluency.",
            percentile = 25
        )
    }
}
