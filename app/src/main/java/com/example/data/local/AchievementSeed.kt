package com.example.data.local

object AchievementSeed {
    fun defaults(): List<AchievementEntity> = listOf(
        AchievementEntity(
            id = "first_test",
            titleVi = "Bước Khởi Đầu",
            titleEn = "First Spark",
            descriptionVi = "Hoàn thành bài kiểm tra IQ đầu tiên của bạn",
            descriptionEn = "Complete your very first IQ assessment",
            iconKey = "bolt",
            target = 1
        ),
        AchievementEntity(
            id = "iq_115",
            titleVi = "Tư Duy Vượt Chuẩn",
            titleEn = "Superior Mind",
            descriptionVi = "Đạt chỉ số IQ từ 115 trở lên trong một bài thi",
            descriptionEn = "Achieve an IQ score of 115 or higher",
            iconKey = "trending",
            target = 115
        ),
        AchievementEntity(
            id = "iq_130",
            titleVi = "Đỉnh Cao Trí Tuệ",
            titleEn = "Mensa Tier",
            descriptionVi = "Đạt chỉ số IQ từ 130 trở lên trong một bài thi",
            descriptionEn = "Achieve an IQ score of 130 or higher",
            iconKey = "diamond",
            target = 130
        ),
        AchievementEntity(
            id = "perfect_score",
            titleVi = "Tuyệt Đối 100%",
            titleEn = "Flawless Precision",
            descriptionVi = "Trả lời chính xác 100% trong một bài kiểm tra hoặc luyện tập",
            descriptionEn = "Score 100% accuracy in any test or drill",
            iconKey = "verified",
            target = 1
        ),
        AchievementEntity(
            id = "daily_first",
            titleVi = "Thử Thách Hằng Ngày",
            titleEn = "Daily Challenger",
            descriptionVi = "Hoàn thành Thử thách IQ hằng ngày",
            descriptionEn = "Complete a Daily IQ Challenge",
            iconKey = "calendar",
            target = 1
        ),
        AchievementEntity(
            id = "streak_3",
            titleVi = "Bền Bỉ 3 Ngày",
            titleEn = "3-Day Streak",
            descriptionVi = "Duy trì luyện tập hoặc kiểm tra liên tục 3 ngày",
            descriptionEn = "Maintain a 3-day cognitive training streak",
            iconKey = "flame",
            target = 3
        ),
        AchievementEntity(
            id = "deep_diver",
            titleVi = "Chinh Phục Chuyên Sâu",
            titleEn = "Deep Analyst",
            descriptionVi = "Hoàn thành bài Kiểm tra IQ chuyên sâu (30 câu)",
            descriptionEn = "Finish the 30-question Deep IQ Test",
            iconKey = "psychology",
            target = 1
        ),
        AchievementEntity(
            id = "custom_architect",
            titleVi = "Kiến Trúc Sư Đề Thi",
            titleEn = "Test Architect",
            descriptionVi = "Tạo và hoàn thành 1 bài kiểm tra tùy chỉnh",
            descriptionEn = "Build and finish a Custom IQ Test",
            iconKey = "tune",
            target = 1
        ),
        AchievementEntity(
            id = "solved_50",
            titleVi = "50 Câu Chinh Phục",
            titleEn = "Half-Century Solver",
            descriptionVi = "Trả lời đúng tổng cộng 50 câu hỏi IQ",
            descriptionEn = "Answer 50 IQ questions correctly overall",
            iconKey = "trophy",
            target = 50
        ),
        AchievementEntity(
            id = "all_topics",
            titleVi = "Toàn Năng 6 Lĩnh Vực",
            titleEn = "6-Domain Polymath",
            descriptionVi = "Trả lời đúng ít nhất 1 câu ở cả 6 chủ đề IQ",
            descriptionEn = "Answer correctly in all 6 cognitive domains",
            iconKey = "hub",
            target = 6
        )
    )
}
