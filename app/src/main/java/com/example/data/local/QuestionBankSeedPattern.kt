package com.example.data.local

object QuestionBankSeedPattern {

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
        topic = "PATTERN",
        difficulty = difficulty,
        promptVi = promptVi,
        promptEn = promptEn,
        visualSpec = visualSpec,
        optionsVi = optionsVi.joinToString("||"),
        optionsEn = optionsEn.joinToString("||"),
        correctIndex = correctIndex,
        explanationVi = explanationVi,
        explanationEn = explanationEn,
        timeTargetSec = 50
    )

    fun questions(): List<QuestionEntity> = listOf(
        q(
            132, "EASY",
            "Trong ma trận Raven 3×3 bên dưới, mỗi hàng và mỗi cột chứa đủ Hình vuông, Tam giác và Hình tròn đúng 1 lần. Hình nào điền vào ô \"?\"?",
            "In this 3×3 Raven matrix, each row and column contains Square, Triangle, and Circle once. Which shape fills \"?\"?",
            listOf("Hình tròn", "Hình vuông", "Hình tam giác", "Hình lục giác"),
            listOf("Circle", "Square", "Triangle", "Hexagon"),
            2,
            "Hàng 3 đã có Hình tròn và Hình vuông; Cột 3 cũng có Hình tròn và Hình vuông → ô \"?\" là Hình tam giác.",
            "Row 3 and Column 3 both contain Circle and Square, so \"?\" must be Triangle.",
            visualSpec = "MATRIX_SHAPES:LATIN_REV"
        ),
        q(
            133, "EASY",
            "Quan sát ma trận chấm 3×3 bên dưới: ở mỗi hàng, số chấm ở cột 3 bằng hiệu (Cột 1 − Cột 2). Ô \"?\" có bao nhiêu chấm?",
            "In this 3×3 dot matrix, each row satisfies Col 1 − Col 2 = Col 3. How many dots belong in \"?\"?",
            listOf("1 chấm", "2 chấm", "3 chấm", "4 chấm"),
            listOf("1 dot", "2 dots", "3 dots", "4 dots"),
            1,
            "Hàng 1: 5−2=3; Hàng 2: 5−1=4; Hàng 3: 4 − 2 = 2 chấm.",
            "Row 1: 5−2=3; Row 2: 5−1=4; Row 3: 4 − 2 = 2 dots.",
            visualSpec = "MATRIX_SHAPES:COUNT_SUB"
        ),
        q(
            134, "EASY",
            "Tìm chữ cái tiếp theo trong chuỗi:  A, C, E, G, I, ?",
            "Find the next letter in the sequence:  A, C, E, G, I, ?",
            listOf("J", "K", "L", "M"),
            listOf("J", "K", "L", "M"),
            1,
            "Mỗi chữ cái cách nhau +2 vị trí trong bảng chữ cái tiếng Anh (bỏ qua 1 chữ xen giữa): I → K.",
            "Advance +2 positions in the English alphabet each step: I → K."
        ),
        q(
            135, "EASY",
            "Tìm bộ ký tự tiếp theo:  AB, CD, EF, GH, ?",
            "Find the next letter pair:  AB, CD, EF, GH, ?",
            listOf("HI", "IJ", "JK", "IK"),
            listOf("HI", "IJ", "JK", "IK"),
            1,
            "Các cặp chữ cái liên tiếp không trùng lặp: AB, CD, EF, GH, tiếp theo là IJ.",
            "Consecutive non-overlapping alphabet pairs: AB, CD, EF, GH, followed by IJ."
        ),
        q(
            136, "EASY",
            "Quan sát chuỗi mũi tên quay ngược chiều kim đồng hồ 90°: 180° → 90° → 0° → \"?\". Hướng tiếp theo là gì?",
            "Observe the arrow rotating 90° counter-clockwise: 180° → 90° → 0° → \"?\". Which direction is next?",
            listOf("Hướng Lên (0°)", "Hướng Phải (90°)", "Hướng Xuống (180°)", "Hướng Trái (270°)"),
            listOf("Up (0°)", "Right (90°)", "Down (180°)", "Left (270°)"),
            3,
            "0° quay ngược chiều kim đồng hồ 90° cho góc 270° (Hướng Trái).",
            "Rotating 90° counter-clockwise from 0° (Up) points to 270° (Left).",
            visualSpec = "SEQ_ROTATE:180,90,0"
        ),
        q(
            137, "EASY",
            "Tìm số còn thiếu theo quy luật lặp:  2, 4, 2, 6, 2, 8, 2, ?",
            "Find the next number in the alternating pattern:  2, 4, 2, 6, 2, 8, 2, ?",
            listOf("2", "9", "10", "12"),
            listOf("2", "9", "10", "12"),
            2,
            "Số 2 cố định ở các vị trí lẻ; các vị trí chẵn là số chẵn tăng dần: 4, 6, 8, 10.",
            "Odd positions stay at 2 while even positions increment by +2: 4, 6, 8, 10."
        ),
        q(
            138, "MEDIUM",
            "Quan sát ma trận hình dạng và kiểu tô 3×3 bên dưới. Ô dấu \"?\" phải là hình nào?",
            "Study the 3×3 reverse fill-cycle matrix below. Which shape completes \"?\"?",
            listOf("Hình vuông tô đặc", "Hình vuông tô một nửa", "Hình vuông viền rỗng", "Hình tròn viền rỗng"),
            listOf("Solid Square", "Half-Filled Square", "Hollow Square", "Hollow Circle"),
            2,
            "Hàng 3 chứa Hình vuông và kiểu tô giảm dần từ trái sang phải: Tô đặc → Nửa → Viền rỗng. Vậy ô \"?\" là Hình vuông viền rỗng.",
            "Row 3 consists of Squares progressing left-to-right from Solid → Half → Hollow. Hence Hollow Square.",
            visualSpec = "MATRIX_SHAPES:FILL_CYCLE_REV"
        ),
        q(
            139, "MEDIUM",
            "Trong ma trận mũi tên 3×3 bên dưới, mỗi bước sang phải hoặc xuống dưới mũi tên xoay 90° NGƯỢC chiều kim đồng hồ. Ô \"?\" chỉ hướng nào?",
            "In this 3×3 arrow matrix, moving right or down rotates the arrow 90° COUNTER-CLOCKWISE. Where does \"?\" point?",
            listOf("Hướng Lên (0°)", "Hướng Phải (90°)", "Hướng Xuống (180°)", "Hướng Trái (270°)"),
            listOf("Up (0°)", "Right (90°)", "Down (180°)", "Left (270°)"),
            0,
            "Hàng 3: Xuống (180°) → Phải (90°) → Lên (0°).",
            "Row 3 rotates −90° each step: Down (180°) → Right (90°) → Up (0°).",
            visualSpec = "MATRIX_SHAPES:ROTATE_CCW"
        ),
        q(
            140, "MEDIUM",
            "Ma trận lưới 2×2 bên dưới áp dụng phép HỢP (OR): ô nào xuất hiện ở Cột 1 HOẶC Cột 2 đều sẽ được tô ở Cột 3. Ô \"?\" có các phần nào được tô?",
            "In this 3×3 matrix of 2×2 grids, Col 3 = Col 1 OR Col 2 (union of filled cells). Which cells are filled in \"?\"?",
            listOf("2 ô hàng trên", "2 ô đường chéo chính (Trên-Trái & Dưới-Phải)", "2 ô bên trái", "Cả 4 ô"),
            listOf("Top 2 cells", "Main diagonal (Top-Left & Bottom-Right)", "Left 2 cells", "All 4 cells"),
            1,
            "Hàng 3: Cột 1 tô (Trên-Trái), Cột 2 tô (Dưới-Phải). Hợp cả hai ta được 2 ô đường chéo chính (Trên-Trái & Dưới-Phải).",
            "Row 3 unites Top-Left (Col 1) and Bottom-Right (Col 2) → the main diagonal.",
            visualSpec = "MATRIX_SHAPES:OR_GRID"
        ),
        q(
            141, "MEDIUM",
            "Tìm chuỗi chữ cái tiếp theo:  A, D, G, J, M, ?",
            "Find the next letter:  A, D, G, J, M, ?",
            listOf("O", "P", "Q", "R"),
            listOf("O", "P", "Q", "R"),
            1,
            "Khoảng cách giữa các chữ cái là +3: A(1) → D(4) → G(7) → J(10) → M(13) → P(16).",
            "Step size is +3 in the alphabet: A(1), D(4), G(7), J(10), M(13), P(16)."
        ),
        q(
            142, "MEDIUM",
            "Tìm cụm tiếp theo theo quy luật:  1A, 2C, 3E, 4G, ?",
            "Find the next code:  1A, 2C, 3E, 4G, ?",
            listOf("5H", "5I", "5J", "6I"),
            listOf("5H", "5I", "5J", "6I"),
            1,
            "Phần số tăng +1 (1, 2, 3, 4, 5), phần chữ tăng +2 (A, C, E, G, I) → 5I.",
            "Number increments +1 (5) while letter advances +2 (I) → 5I."
        ),
        q(
            143, "MEDIUM",
            "Nếu mã hóa từ CAT thành DBU (tăng mỗi chữ cái lên 1 bậc), thì từ DOG sẽ được mã hóa thành gì?",
            "If CAT is encoded as DBU (+1 letter shift), how is DOG encoded?",
            listOf("EPH", "EPI", "DPH", "FOH"),
            listOf("EPH", "EPI", "DPH", "FOH"),
            0,
            "D+1 = E, O+1 = P, G+1 = H → EPH.",
            "Shifting each letter forward by 1: D→E, O→P, G→H → EPH."
        ),
        q(
            144, "MEDIUM",
            "Tìm quy luật chuỗi:  Z, X, V, T, R, ?",
            "Find the next letter in the reverse series:  Z, X, V, T, R, ?",
            listOf("O", "P", "Q", "S"),
            listOf("O", "P", "Q", "S"),
            1,
            "Đi lùi 2 bước mỗi lần trong bảng chữ cái: Z(26) → X(24) → V(22) → T(20) → R(18) → P(16).",
            "Step backward by −2 in the alphabet: Z(26), X(24), V(22), T(20), R(18), P(16)."
        ),
        q(
            145, "HARD",
            "Ma trận lưới 2×2 bên dưới áp dụng phép GIAO (AND): ô ở Cột 3 chỉ được tô khi ô đó xuất hiện ở CẢ Cột 1 VÀ Cột 2. Ô \"?\" có những phần nào được tô?",
            "In this 3×3 matrix of 2×2 grids, Col 3 = Col 1 AND Col 2 (intersection). Which mini-cells remain filled in \"?\"?",
            listOf("Chỉ 1 ô Trên-Phải", "2 ô đường chéo phụ (Trên-Phải & Dưới-Trái)", "2 ô hàng dưới", "2 ô bên trái"),
            listOf("Only Top-Right", "Anti-diagonal (Top-Right & Bottom-Left)", "Bottom 2 cells", "Left 2 cells"),
            1,
            "Hàng 3: Cột 1 có (Trên-Trái, Trên-Phải, Dưới-Trái); Cột 2 có (Trên-Phải, Dưới-Trái, Dưới-Phải). Phần chung là Trên-Phải và Dưới-Trái (đường chéo phụ).",
            "Row 3 intersects (TL, TR, BL) with (TR, BL, BR), leaving Top-Right and Bottom-Left (anti-diagonal).",
            visualSpec = "MATRIX_SHAPES:AND_GRID"
        ),
        q(
            146, "HARD",
            "Tìm quy luật ẩn của phép toán ⋆:  3 ⋆ 2 = 7,  5 ⋆ 4 = 21,  6 ⋆ 3 = 19. Hỏi  7 ⋆ 5 = ?",
            "Find the hidden rule for ⋆:  3 ⋆ 2 = 7,  5 ⋆ 4 = 21,  6 ⋆ 3 = 19. What is  7 ⋆ 5?",
            listOf("34", "35", "36", "38"),
            listOf("34", "35", "36", "38"),
            2,
            "Quy luật: a ⋆ b = a × b + 1. Kiểm tra: 3×2+1=7, 5×4+1=21, 6×3+1=19 → 7 × 5 + 1 = 36.",
            "Rule is a ⋆ b = a × b + 1: 3×2+1=7, 5×4+1=21, 6×3+1=19 → 7 × 5 + 1 = 36."
        ),
        q(
            147, "HARD",
            "Tìm ký hiệu tiếp theo:  A1, C4, E9, G16, ?",
            "Find the next code:  A1, C4, E9, G16, ?",
            listOf("H25", "I25", "I24", "J25"),
            listOf("H25", "I25", "I24", "J25"),
            1,
            "Chữ cái tăng +2 (A, C, E, G, I) và số là bình phương 1², 2², 3², 4², 5² = 25 → I25.",
            "Letters step +2 (I) and numbers are squares 1², 2², 3², 4², 5² = 25 → I25."
        ),
        q(
            148, "HARD",
            "Trong một bảng mã mật khẩu: MIND = 13-9-14-4. Vậy từ IQ được mã hóa thành cặp số nào?",
            "In a cipher: MIND = 13-9-14-4. How is the word IQ encoded?",
            listOf("8-16", "9-17", "9-18", "10-17"),
            listOf("8-16", "9-17", "9-18", "10-17"),
            1,
            "Mỗi chữ cái được thay bằng số thứ tự trong bảng chữ cái tiếng Anh (A=1..Z=26): I = 9, Q = 17 → 9-17.",
            "Each letter maps to its A1Z26 position: I = 9 and Q = 17 → 9-17."
        ),
        q(
            149, "HARD",
            "Tìm chuỗi tiếp theo trong dãy nhìn-và-đọc (Look-and-Say):  1, 11, 21, 1211, 111221, ?",
            "Find the next term in the Look-and-Say sequence:  1, 11, 21, 1211, 111221, ?",
            listOf("312211", "311221", "212211", "131122"),
            listOf("312211", "311221", "212211", "131122"),
            0,
            "Đọc số 111221 thành lời: \"ba số 1, hai số 2, một số 1\" → viết lại thành 312211.",
            "Reading 111221 aloud: \"three 1s, two 2s, one 1\" → 312211."
        ),
        q(
            150, "HARD",
            "Tìm chữ cái tiếp theo theo quy luật khoảng cách tăng dần:  A, B, D, G, K, ?",
            "Find the next letter with increasing gaps:  A, B, D, G, K, ?",
            listOf("O", "P", "Q", "N"),
            listOf("O", "P", "Q", "N"),
            1,
            "Vị trí chữ cái tăng +1, +2, +3, +4, +5: 1(A) → 2(B) → 4(D) → 7(G) → 11(K) → 16(P).",
            "Alphabet indices increase by +1, +2, +3, +4, +5: 11(K) + 5 = 16(P)."
        ),
        q(
            151, "EXPERT",
            "Tìm chữ cái tiếp theo trong dãy ẩn quen thuộc:  O, T, T, F, F, S, S, E, ?",
            "Find the next letter in this classic hidden sequence:  O, T, T, F, F, S, S, E, ?",
            listOf("N", "T", "E", "S"),
            listOf("N", "T", "E", "S"),
            0,
            "Đây là chữ cái đầu của các số đếm tiếng Anh: One, Two, Three, Four, Five, Six, Seven, Eight → Nine (N)!",
            "Initial letters of English counting numbers: One, Two, Three, Four, Five, Six, Seven, Eight → Nine (N)!"
        ),
        q(
            152, "EXPERT",
            "Tìm chữ cái tiếp theo:  J, F, M, A, M, J, J, A, ?",
            "Find the next letter:  J, F, M, A, M, J, J, A, ?",
            listOf("O", "N", "S", "D"),
            listOf("O", "N", "S", "D"),
            2,
            "Chữ cái đầu của 12 tháng tiếng Anh: Jan, Feb, Mar, Apr, May, Jun, Jul, Aug → September (S).",
            "First letters of calendar months: Jan, Feb, Mar, Apr, May, Jun, Jul, Aug → September (S)."
        ),
        q(
            153, "EXPERT",
            "Cho phép toán quy luật:  2 ◇ 5 = 17,  3 ◇ 4 = 19,  4 ◇ 6 = 34. Hỏi  5 ◇ 3 = ?",
            "Under a hidden operator:  2 ◇ 5 = 17,  3 ◇ 4 = 19,  4 ◇ 6 = 34. What is  5 ◇ 3?",
            listOf("21", "23", "25", "28"),
            listOf("21", "23", "25", "28"),
            1,
            "Quy luật là a ◇ b = a × b + a + b. Kiểm tra: 2×5+2+5=17, 3×4+3+4=19, 4×6+4+6=34. Suy ra 5 ◇ 3 = 5×3 + 5 + 3 = 23.",
            "The rule is a ◇ b = a × b + a + b. Check: 2×5+2+5=17, 3×4+3+4=19, 4×6+4+6=34. Hence 5 ◇ 3 = 15 + 5 + 3 = 23."
        ),
        q(
            154, "EXPERT",
            "Một dãy nhị phân biến đổi theo từng bước:  1, 10, 11, 100, 101, 110, ?. Số tiếp theo là gì?",
            "A binary sequence progresses as:  1, 10, 11, 100, 101, 110, ?. What comes next?",
            listOf("111", "1000", "112", "1010"),
            listOf("111", "1000", "112", "1010"),
            0,
            "Đây là biểu diễn nhị phân (cơ số 2) của các số 1, 2, 3, 4, 5, 6. Số 7 viết ở hệ nhị phân là 111.",
            "Binary representation of 1, 2, 3, 4, 5, 6. Next is 7 in binary = 111."
        )
    )
}
