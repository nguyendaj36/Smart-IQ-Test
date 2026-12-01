package com.example.data.local

object QuestionBankSeedNumerical {

    private fun q(
        id: Int,
        difficulty: String,
        promptVi: String,
        promptEn: String,
        optionsVi: List<String>,
        optionsEn: List<String>,
        correctIndex: Int,
        explanationVi: String,
        explanationEn: String,
        visualSpec: String? = null
    ) = QuestionEntity(
        id = id,
        topic = "NUMERICAL",
        difficulty = difficulty,
        promptVi = promptVi,
        promptEn = promptEn,
        visualSpec = visualSpec,
        optionsVi = optionsVi.joinToString("||"),
        optionsEn = optionsEn.joinToString("||"),
        correctIndex = correctIndex,
        explanationVi = explanationVi,
        explanationEn = explanationEn,
        timeTargetSec = 45
    )

    fun questions(): List<QuestionEntity> = listOf(
        q(
            85, "EASY",
            "Tìm số tiếp theo trong cấp số cộng:  7, 13, 19, 25, 31, ?",
            "Find the next number in the arithmetic series:  7, 13, 19, 25, 31, ?",
            listOf("35", "36", "37", "39"),
            listOf("35", "36", "37", "39"),
            2,
            "Mỗi số tăng thêm +6 so với số liền trước: 31 + 6 = 37.",
            "Constant difference of +6 each step: 31 + 6 = 37."
        ),
        q(
            86, "EASY",
            "Tìm số tiếp theo trong dãy:  3, 6, 12, 24, 48, ?",
            "Find the next term:  3, 6, 12, 24, 48, ?",
            listOf("72", "84", "96", "108"),
            listOf("72", "84", "96", "108"),
            2,
            "Đây là cấp số nhân với công bội ×2: 48 × 2 = 96.",
            "Geometric progression with ratio ×2: 48 × 2 = 96."
        ),
        q(
            87, "EASY",
            "Quan sát tháp số bên dưới (mỗi ô trên bằng tổng hai ô ngay dưới). Tìm giá trị đỉnh \"?\":",
            "In the number pyramid below (each upper cell = sum of two below it), find \"?\":",
            listOf("19", "20", "21", "22"),
            listOf("19", "20", "21", "22"),
            1,
            "Hàng giữa: 3 + 5 = 8 và 5 + 7 = 12. Đỉnh tháp = 8 + 12 = 20.",
            "Middle row: 3 + 5 = 8 and 5 + 7 = 12. Apex = 8 + 12 = 20.",
            visualSpec = "PYRAMID_NUM:?,8,12,3,5,7"
        ),
        q(
            88, "EASY",
            "Tìm số tiếp theo trong dãy giảm dần:  100, 91, 82, 73, 64, ?",
            "Find the next number in the descending sequence:  100, 91, 82, 73, 64, ?",
            listOf("53", "54", "55", "56"),
            listOf("53", "54", "55", "56"),
            2,
            "Mỗi bước giảm đúng 9 đơn vị: 64 − 9 = 55.",
            "Each step subtracts 9: 64 − 9 = 55."
        ),
        q(
            89, "EASY",
            "Tìm số còn thiếu:  4, 9, 16, 25, ?, 49",
            "Find the missing number:  4, 9, 16, 25, ?, 49",
            listOf("32", "34", "36", "40"),
            listOf("32", "34", "36", "40"),
            2,
            "Dãy các số chính phương: 2², 3², 4², 5², 6² = 36, 7².",
            "Consecutive perfect squares: 2², 3², 4², 5², 6² = 36, 7²."
        ),
        q(
            90, "EASY",
            "Tính nhẩm nhanh: 15% của 200 bằng bao nhiêu?",
            "Mental arithmetic: What is 15% of 200?",
            listOf("25", "30", "35", "40"),
            listOf("25", "30", "35", "40"),
            1,
            "15% của 100 là 15, do đó 15% của 200 là 15 × 2 = 30.",
            "15% of 100 is 15, so 15% of 200 equals 30."
        ),
        q(
            91, "EASY",
            "Quan sát tháp số cộng bên dưới. Giá trị ô đỉnh \"?\" là bao nhiêu?",
            "Observe the addition pyramid below. What value belongs at the top \"?\"?",
            listOf("40", "42", "44", "46"),
            listOf("40", "42", "44", "46"),
            2,
            "Hàng giữa: 9 + 11 = 20 và 11 + 13 = 24. Vậy đỉnh tháp = 20 + 24 = 44.",
            "Middle row: 9 + 11 = 20 and 11 + 13 = 24. Top = 20 + 24 = 44.",
            visualSpec = "PYRAMID_NUM:?,20,24,9,11,13"
        ),
        q(
            92, "MEDIUM",
            "Tìm số tiếp theo trong dãy Fibonacci biến thể:  1, 1, 2, 3, 5, 8, 13, 21, ?",
            "Find the next Fibonacci term:  1, 1, 2, 3, 5, 8, 13, 21, ?",
            listOf("31", "33", "34", "35"),
            listOf("31", "33", "34", "35"),
            2,
            "Mỗi số bằng tổng 2 số đứng ngay trước nó: 13 + 21 = 34.",
            "Each term is the sum of the two preceding terms: 13 + 21 = 34."
        ),
        q(
            93, "MEDIUM",
            "Tìm số tiếp theo trong dãy lập phương:  1, 8, 27, 64, ?",
            "Find the next cube number:  1, 8, 27, 64, ?",
            listOf("100", "121", "125", "144"),
            listOf("100", "121", "125", "144"),
            2,
            "Dãy lập phương n³: 1³=1, 2³=8, 3³=27, 4³=64, tiếp theo là 5³ = 125.",
            "Cube series n³: 1³, 2³, 3³, 4³, followed by 5³ = 125."
        ),
        q(
            94, "MEDIUM",
            "Tìm số tiếp theo trong dãy số nguyên tố:  2, 3, 5, 7, 11, 13, 17, ?",
            "Find the next prime number:  2, 3, 5, 7, 11, 13, 17, ?",
            listOf("19", "21", "23", "25"),
            listOf("19", "21", "23", "25"),
            0,
            "Đây là dãy các số nguyên tố liên tiếp. Sau 17 là 19 (chỉ chia hết cho 1 và 19).",
            "Consecutive prime numbers; the prime immediately after 17 is 19."
        ),
        q(
            95, "MEDIUM",
            "Tìm số tiếp theo:  81, 27, 9, 3, 1, ?",
            "Find the next term:  81, 27, 9, 3, 1, ?",
            listOf("0", "1/2", "1/3", "1/9"),
            listOf("0", "1/2", "1/3", "1/9"),
            2,
            "Mỗi số bằng số trước chia cho 3 (lũy thừa giảm dần của 3): 1 ÷ 3 = 1/3.",
            "Divide by 3 each step: 1 ÷ 3 = 1/3."
        ),
        q(
            96, "MEDIUM",
            "Quan sát tháp số bên dưới (mỗi ô trên bằng tổng 2 ô dưới). Tìm giá trị ô giữa có dấu \"?\":",
            "In this addition pyramid (each upper cell = sum of two below), find the missing middle value \"?\":",
            listOf("17", "18", "19", "21"),
            listOf("17", "18", "19", "21"),
            1,
            "Hai ô dưới của \"?\" là 7 và 11, nên ? = 7 + 11 = 18 (kiểm tra đỉnh: 18 + 20 = 38 ✓).",
            "The two cells beneath \"?\" are 7 and 11, giving 7 + 11 = 18 (check apex: 18 + 20 = 38 ✓).",
            visualSpec = "PYRAMID_NUM:38,?,20,7,11,9"
        ),
        q(
            97, "MEDIUM",
            "Tìm số tiếp theo trong dãy:  2, 5, 11, 23, 47, ?",
            "Find the next number:  2, 5, 11, 23, 47, ?",
            listOf("93", "94", "95", "96"),
            listOf("93", "94", "95", "96"),
            2,
            "Quy luật a(n) = 2 × a(n−1) + 1: 47 × 2 + 1 = 95.",
            "Rule is a(n) = 2 × a(n−1) + 1: 47 × 2 + 1 = 95."
        ),
        q(
            98, "MEDIUM",
            "Tìm số tiếp theo:  1, 3, 6, 10, 15, 21, ?",
            "Find the next triangular number:  1, 3, 6, 10, 15, 21, ?",
            listOf("26", "27", "28", "30"),
            listOf("26", "27", "28", "30"),
            2,
            "Dãy số tam giác (cộng thêm +2, +3, +4, +5, +6, +7): 21 + 7 = 28.",
            "Triangular numbers (+2, +3, +4, +5, +6, +7): 21 + 7 = 28."
        ),
        q(
            99, "HARD",
            "Tìm số tiếp theo:  4, 7, 12, 21, 38, ?",
            "Find the next number:  4, 7, 12, 21, 38, ?",
            listOf("69", "71", "73", "75"),
            listOf("69", "71", "73", "75"),
            1,
            "Hiệu bậc 1 là 3, 5, 9, 17 (hiệu bậc 2 nhân đôi: 2, 4, 8, 16). Hiệu tiếp theo = 17 + 16 = 33 → 38 + 33 = 71 (hoặc a(n) = 2×a(n−1) − (n−1)).",
            "Rule: a(n) = 2·a(n−1) − (n−1): 2×4−1=7, 2×7−2=12, 2×12−3=21, 2×21−4=38, next = 2×38−5 = 71."
        ),
        q(
            100, "HARD",
            "Tìm số tiếp theo trong dãy:  0, 7, 26, 63, 124, ?",
            "Find the next number:  0, 7, 26, 63, 124, ?",
            listOf("214", "215", "216", "217"),
            listOf("214", "215", "216", "217"),
            1,
            "Công thức là n³ − 1: 1³−1=0, 2³−1=7, 3³−1=26, 4³−1=63, 5³−1=124, tiếp theo 6³ − 1 = 216 − 1 = 215.",
            "Formula is n³ − 1: 1³−1=0, ..., 5³−1=124, next is 6³ − 1 = 215."
        ),
        q(
            101, "HARD",
            "Tìm số còn thiếu:  2, 12, 30, 56, 90, ?",
            "Find the next number:  2, 12, 30, 56, 90, ?",
            listOf("126", "130", "132", "140"),
            listOf("126", "130", "132", "140"),
            2,
            "Quy luật tích hai số liên tiếp bắt đầu từ số lẻ: 1×2=2, 3×4=12, 5×6=30, 7×8=56, 9×10=90, tiếp theo 11×12 = 132.",
            "Products of consecutive pairs starting on odd numbers: 1×2, 3×4, 5×6, 7×8, 9×10, next 11×12 = 132."
        ),
        q(
            102, "HARD",
            "Quan sát tháp số bên dưới (mỗi ô trên bằng tổng 2 ô dưới). Giá trị ô đáy giữa \"?\" là bao nhiêu?",
            "In this addition pyramid (upper cell = sum of two below), find the missing bottom-center number \"?\":",
            listOf("10", "12", "14", "15"),
            listOf("10", "12", "14", "15"),
            1,
            "Ô giữa trái = 18 = 6 + ? → ? = 12. Kiểm tra ô giữa phải: 12 + 14 = 26, và đỉnh 18 + 26 = 44 ✓.",
            "Left-middle = 18 = 6 + ? → ? = 12. Verify right-middle: 12 + 14 = 26, apex: 18 + 26 = 44 ✓.",
            visualSpec = "PYRAMID_NUM:44,18,26,6,?,14"
        ),
        q(
            103, "HARD",
            "Nếu tăng chiều dài hình chữ nhật thêm 20% và giảm chiều rộng đi 20%, diện tích hình chữ nhật thay đổi thế nào?",
            "If a rectangle's length increases by 20% and width decreases by 20%, how does its area change?",
            listOf("Không đổi", "Giảm 4%", "Tăng 4%", "Giảm 2%"),
            listOf("Unchanged", "Decreases by 4%", "Increases by 4%", "Decreases by 2%"),
            1,
            "Diện tích mới = 1,20 × 0,80 = 0,96 diện tích ban đầu → giảm 4%.",
            "New area = 1.20 × 0.80 = 0.96 of the original area → decreases by 4%."
        ),
        q(
            104, "HARD",
            "Tìm số tiếp theo trong dãy đan xen:  3, 4, 9, 16, 27, 64, ?",
            "Find the next term in the interleaved series:  3, 4, 9, 16, 27, 64, ?",
            listOf("81", "128", "192", "256"),
            listOf("81", "128", "192", "256"),
            0,
            "Vị trí lẻ là lũy thừa của 3 (3¹, 3², 3³, 3⁴ = 81); vị trí chẵn là lũy thừa của 4 (4¹, 4², 4³). Vị trí thứ 7 là 81.",
            "Odd positions are powers of 3 (3, 9, 27, 81); even positions are powers of 4 (4, 16, 64). Position 7 is 81."
        ),
        q(
            105, "EXPERT",
            "Tìm số tiếp theo trong dãy:  1, 2, 5, 14, 42, ?",
            "Find the next Catalan number:  1, 2, 5, 14, 42, ?",
            listOf("120", "126", "132", "144"),
            listOf("120", "126", "132", "144"),
            2,
            "Đây là dãy số Catalan C(n) = C(2n, n)/(n+1): C(1)=1, C(2)=2, C(3)=5, C(4)=14, C(5)=42, tiếp theo C(6) = 132.",
            "Catalan numbers C(n) = (2n)! / ((n+1)!n!): C(1)=1, C(2)=2, C(3)=5, C(4)=14, C(5)=42, C(6) = 132."
        ),
        q(
            106, "EXPERT",
            "Tìm số tiếp theo:  2, 6, 15, 31, 56, ?",
            "Find the next term:  2, 6, 15, 31, 56, ?",
            listOf("88", "90", "92", "96"),
            listOf("88", "90", "92", "96"),
            2,
            "Hiệu giữa các số liên tiếp là bình phương tăng dần: +4 (+2²), +9 (+3²), +16 (+4²), +25 (+5²), tiếp theo +36 (+6²) → 56 + 36 = 92.",
            "Differences are consecutive squares: +2², +3², +4², +5², next +6² (+36): 56 + 36 = 92."
        ),
        q(
            107, "EXPERT",
            "Tổng các số nguyên từ 1 đến 100 là bao nhiêu?",
            "What is the sum of all integers from 1 to 100?",
            listOf("4950", "5000", "5050", "5100"),
            listOf("4950", "5000", "5050", "5100"),
            2,
            "Áp dụng công thức Gauss: n(n+1)/2 = 100 × 101 ÷ 2 = 5050.",
            "Using Gauss's formula: n(n+1)/2 = 100 × 101 / 2 = 5050."
        ),
        q(
            108, "EXPERT",
            "Tìm số tiếp theo:  3, 12, 27, 48, 75, ?",
            "Find the next number:  3, 12, 27, 48, 75, ?",
            listOf("102", "105", "108", "112"),
            listOf("102", "105", "108", "112"),
            2,
            "Mỗi số có dạng 3 × n²: 3×1²=3, 3×2²=12, 3×3²=27, 3×4²=48, 3×5²=75, tiếp theo 3 × 6² = 3 × 36 = 108.",
            "Formula is 3 × n²: 3×1², 3×2², 3×3², 3×4², 3×5², next 3 × 6² = 108."
        )
    )
}
