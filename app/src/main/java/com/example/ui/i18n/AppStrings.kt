package com.example.ui.i18n

import com.example.data.model.AppLanguage

class AppStrings(val lang: AppLanguage) {
    val isVi: Boolean get() = lang == AppLanguage.VI

    fun t(vi: String, en: String): String = if (isVi) vi else en

    val navHome get() = t("Trang chủ", "Home")
    val navPractice get() = t("Luyện tập", "Practice")
    val navStats get() = t("Thống kê", "Stats")
    val navProfile get() = t("Hồ sơ", "Profile")

    val appTagline get() = t("Đánh giá & Rèn luyện Trí tuệ Ngoại tuyến", "Offline Cognitive Assessment & Training")
    val estimatedIq get() = t("Chỉ số IQ ước tính", "Estimated IQ")
    val streakDays get() = t("Chuỗi ngày", "Day Streak")
    val testsDone get() = t("Bài đã làm", "Tests Taken")
    val startQuickTest get() = t("Kiểm tra nhanh ngay", "Start Quick Test")
    val resumeTitle get() = t("Bài làm đang dang dở", "Unfinished Session Found")
    val resumeButton get() = t("Tiếp tục làm bài", "Resume")
    val discardButton get() = t("Hủy bỏ", "Discard")

    val dailyChallenge get() = t("Thử thách IQ hằng ngày", "Daily IQ Challenge")
    val dailyCompleted get() = t("Đã hoàn thành hôm nay", "Completed Today")
    val dailyReady get() = t("8 câu hỏi mới mỗi ngày • Ngoại tuyến", "8 fresh questions daily • Offline")
    val startNow get() = t("Bắt đầu", "Start")
    val playAgain get() = t("Làm lại", "Retry")

    val testModesSection get() = t("Chế độ kiểm tra IQ", "IQ Assessment Modes")
    val quickModeDesc get() = t("10 câu • 8 phút • Đánh giá nhanh phản xạ logic", "10 Qs • 8 min • Fast cognitive snapshot")
    val standardModeDesc get() = t("20 câu • 18 phút • Chuẩn cân bằng 6 năng lực", "20 Qs • 18 min • Balanced 6-domain benchmark")
    val deepModeDesc get() = t("30 câu • 30 phút • Phân tích toàn diện chuyên sâu", "30 Qs • 30 min • Comprehensive deep evaluation")

    val quickToolsSection get() = t("Tùy biến & Ngân hàng câu hỏi", "Custom & Question Bank")
    val customTestTitle get() = t("Tạo bài kiểm tra tùy chỉnh", "Custom Test Builder")
    val customTestDesc get() = t("Chọn chủ đề, độ khó, số câu & giới hạn thời gian", "Pick topics, difficulty, count & timer")
    val randomBankTitle get() = t("Ngân hàng câu hỏi ngẫu nhiên", "Random Question Bank")
    val randomBankDesc get() = t("Xáo trộn 15 câu ngẫu nhiên từ kho 200 câu chuẩn", "15 randomized questions from 200 curated items")

    val practiceByTopic get() = t("Luyện tập theo chủ đề", "Practice by Topic")
    val practiceByDifficulty get() = t("Luyện tập theo độ khó", "Practice by Difficulty")
    val browseBankTitle get() = t("Khám phá ngân hàng câu hỏi", "Explore Question Bank")
    val searchPlaceholder get() = t("Tìm kiếm câu hỏi theo từ khóa...", "Search questions by keyword...")

    val submitTest get() = t("Nộp bài", "Submit")
    val nextQuestion get() = t("Câu tiếp", "Next")
    val prevQuestion get() = t("Câu trước", "Previous")
    val explanationTitle get() = t("Lời giải chi tiết", "Step-by-Step Explanation")
    val askAiTutor get() = t("Hỏi Trợ lý AI giải thích sâu hơn", "Ask AI Tutor to Explain Deeper")
    val aiOptionalBadge get() = t("Trợ lý AI (Tùy chọn)", "AI Tutor (Optional)")

    val resultTitle get() = t("Phân tích kết quả IQ", "IQ Result Analysis")
    val accuracyLabel get() = t("Độ chính xác", "Accuracy")
    val durationLabel get() = t("Thời gian", "Duration")
    val percentileLabel get() = t("Xếp hạng Top", "Percentile")
    val domainBreakdown get() = t("Phân tích 6 nhóm năng lực", "6-Domain Cognitive Breakdown")
    val answerReview get() = t("Xem lại & Giải thích đáp án", "Answer Review & Explanations")
    val filterAll get() = t("Tất cả", "All")
    val filterWrong get() = t("Câu sai", "Incorrect")
    val filterCorrect get() = t("Câu đúng", "Correct")

    val statsTitle get() = t("Thống kê & Lịch sử", "Analytics & History")
    val iqTrendTitle get() = t("Biểu đồ tiến bộ IQ", "IQ Progression Chart")
    val cognitiveProfileTitle get() = t("Bản đồ năng lực nhận thức", "Cognitive Radar Profile")
    val historyTitle get() = t("Lịch sử bài kiểm tra", "Test History")
    val noHistoryTip get() = t("Chưa có bài kiểm tra nào. Hãy làm bài kiểm tra IQ nhanh đầu tiên để xem biểu đồ phân tích!", "No tests completed yet. Take a Quick IQ Test to unlock charts and cognitive insights!")

    val profileTitle get() = t("Hồ sơ & Thành tích", "Profile & Achievements")
    val achievementsTitle get() = t("Thành tích & Huy hiệu", "Achievements & Badges")
    val settingsTitle get() = t("Cài đặt ứng dụng", "App Settings")
    val guideTitle get() = t("Hướng dẫn sử dụng & Cách tính IQ", "User Guide & IQ Methodology")
}
