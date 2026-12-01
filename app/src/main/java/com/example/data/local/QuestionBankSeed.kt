package com.example.data.local

object QuestionBankSeed {

    fun allQuestions(): List<QuestionEntity> =
        logicalQuestions() + numericalQuestions() + spatialQuestions() +
            QuestionBankSeedPart2.patternQuestions() +
            QuestionBankSeedPart2.verbalQuestions() +
            QuestionBankSeedPart2.analyticalQuestions() +
            QuestionBankSeedLogical.questions() +
            QuestionBankSeedNumerical.questions() +
            QuestionBankSeedSpatial.questions() +
            QuestionBankSeedPattern.questions() +
            QuestionBankSeedVerbal.questions() +
            QuestionBankSeedAnalytical.questions()

    private fun q(
        id: Int,
        topic: String,
        difficulty: String,
        promptVi: String,
        promptEn: String,
        optionsVi: List<String>,
        optionsEn: List<String>,
        correctIndex: Int,
        explanationVi: String,
        explanationEn: String,
        visualSpec: String? = null,
        timeTargetSec: Int = 45
    ) = QuestionEntity(
        id = id,
        topic = topic,
        difficulty = difficulty,
        promptVi = promptVi,
        promptEn = promptEn,
        visualSpec = visualSpec,
        optionsVi = optionsVi.joinToString("||"),
        optionsEn = optionsEn.joinToString("||"),
        correctIndex = correctIndex,
        explanationVi = explanationVi,
        explanationEn = explanationEn,
        timeTargetSec = timeTargetSec
    )

    private fun logicalQuestions(): List<QuestionEntity> = listOf(
        q(
            1, "LOGICAL", "EASY",
            "Tất cả các kỹ sư đều giỏi toán. Minh là kỹ sư. Kết luận nào sau đây chắc chắn đúng?",
            "All engineers are good at math. Minh is an engineer. Which conclusion must be true?",
            listOf("Minh giỏi toán", "Tất cả người giỏi toán là kỹ sư", "Minh là nhà toán học", "Không đủ dữ kiện"),
            listOf("Minh is good at math", "All math experts are engineers", "Minh is a mathematician", "Not enough data"),
            0,
            "Theo tam đoạn luận (Modus Ponens): nếu mọi A đều thuộc B và x là A thì x chắc chắn thuộc B.",
            "By direct syllogism (Modus Ponens): if every A is B and x is A, then x must be B."
        ),
        q(
            2, "LOGICAL", "EASY",
            "Nếu trời mưa thì đường ướt. Hôm nay đường KHÔNG ướt. Điều nào chắc chắn suy ra được?",
            "If it rains, the road gets wet. Today the road is NOT wet. What logically follows?",
            listOf("Hôm nay trời không mưa", "Hôm nay trời có thể mưa nhẹ", "Đường mới được lau khô", "Trời sắp mưa"),
            listOf("It did not rain today", "It might have drizzled", "The road was wiped dry", "It will rain soon"),
            0,
            "Đây là phép phản đảo (Modus Tollens): P → Q và ¬Q suy ra chắc chắn ¬P (trời không mưa).",
            "By Modus Tollens: P → Q combined with ¬Q strictly implies ¬P (it did not rain)."
        ),
        q(
            3, "LOGICAL", "EASY",
            "Trong một cuộc đua, bạn vượt qua người đang đứng ở vị trí thứ hai. Hiện tại bạn đang ở vị trí thứ mấy?",
            "In a race, you overtake the runner currently in second place. What position are you in now?",
            listOf("Thứ nhất", "Thứ hai", "Thứ ba", "Thứ tư"),
            listOf("First place", "Second place", "Third place", "Fourth place"),
            1,
            "Khi bạn vượt người thứ hai, bạn chiếm chính vị trí của họ là vị trí thứ hai (người thứ nhất vẫn ở phía trước).",
            "Overtaking the person in 2nd place puts you into 2nd place while the 1st-place runner remains ahead."
        ),
        q(
            4, "LOGICAL", "MEDIUM",
            "Một số hoa hồng là hoa đỏ. Tất cả hoa đỏ đều có hương thơm. Kết luận nào chắc chắn đúng?",
            "Some roses are red flowers. All red flowers are fragrant. Which statement must be true?",
            listOf("Tất cả hoa hồng đều có hương thơm", "Một số hoa hồng có hương thơm", "Không có hoa hồng nào không thơm", "Mọi loài hoa thơm đều là hoa hồng"),
            listOf("All roses are fragrant", "Some roses are fragrant", "No rose is odorless", "All fragrant flowers are roses"),
            1,
            "Vì tồn tại ít nhất một số hoa hồng là hoa đỏ, và mọi hoa đỏ đều thơm, nên chắc chắn có một số hoa hồng có hương thơm.",
            "Since some roses belong to the red-flower set and all red flowers are fragrant, at least some roses must be fragrant."
        ),
        q(
            5, "LOGICAL", "MEDIUM",
            "An cao hơn Bình. Chi thấp hơn An nhưng cao hơn Dũng. Bình cao hơn Chi. Ai là người cao thứ hai?",
            "An is taller than Binh. Chi is shorter than An but taller than Dung. Binh is taller than Chi. Who is the second tallest?",
            listOf("An", "Bình", "Chi", "Dũng"),
            listOf("An", "Binh", "Chi", "Dung"),
            1,
            "Thứ tự chiều cao giảm dần là: An > Bình > Chi > Dũng. Do đó Bình là người cao thứ hai.",
            "Descending height order is: An > Binh > Chi > Dung. Therefore Binh is second tallest."
        ),
        q(
            6, "LOGICAL", "MEDIUM",
            "Mệnh đề nào tương đương logic với: \"Không phải vừa có nắng vừa có gió\"?",
            "Which statement is logically equivalent to: \"It is not both sunny and windy\"?",
            listOf("Không có nắng và không có gió", "Hoặc không có nắng, hoặc không có gió (hoặc cả hai)", "Có nắng nhưng không có gió", "Nếu không có nắng thì có gió"),
            listOf("Neither sunny nor windy", "Either not sunny or not windy (or both)", "Sunny but not windy", "If not sunny then windy"),
            1,
            "Theo định luật De Morgan: ¬(A ∧ B) ≡ (¬A ∨ ¬B), nghĩa là ít nhất một trong hai điều kiện không xảy ra.",
            "By De Morgan's Law: ¬(A ∧ B) ≡ (¬A ∨ ¬B), meaning at least one condition is false."
        ),
        q(
            7, "LOGICAL", "HARD",
            "Trên bàn có 3 chiếc hộp: Hộp A ghi \"Vàng ở đây\", Hộp B ghi \"Vàng không ở đây\", Hộp C ghi \"Vàng không ở hộp A\". Biết chỉ có ĐÚNG 1 câu ghi đúng. Vàng ở hộp nào?",
            "Three boxes have labels: Box A: \"Gold is here\", Box B: \"Gold is not here\", Box C: \"Gold is not in A\". Exactly ONE label is true. Where is the gold?",
            listOf("Hộp A", "Hộp B", "Hộp C", "Không thể xác định"),
            listOf("Box A", "Box B", "Box C", "Cannot be determined"),
            1,
            "Thử từng hộp: Nếu vàng ở B → A sai, B sai, C đúng (chỉ 1 câu đúng ✓). Nếu ở A → A đúng và B đúng (2 câu). Nếu ở C → B đúng và C đúng (2 câu).",
            "Test each box: Gold in B → A false, B false, C true (exactly 1 true ✓). Gold in A gives 2 true; Gold in C gives 2 true."
        ),
        q(
            8, "LOGICAL", "HARD",
            "Nếu X là số chẵn thì Y chia hết cho 3. Nếu Y chia hết cho 3 thì Z là số lẻ. Biết Z là số chẵn. Điều nào chắc chắn đúng?",
            "If X is even, then Y is divisible by 3. If Y is divisible by 3, then Z is odd. Given Z is even, what must be true?",
            listOf("X là số lẻ", "Y là số chẵn", "X chia hết cho 3", "Y bằng 0"),
            listOf("X is odd", "Y is even", "X is divisible by 3", "Y equals 0"),
            0,
            "Z chẵn → Z không lẻ → Y không chia hết cho 3 → X không chẵn → X chắc chắn là số lẻ.",
            "Z even → Z is not odd → Y is not divisible by 3 → X is not even → X must be odd."
        ),
        q(
            9, "LOGICAL", "EXPERT",
            "Tại một hòn đảo chỉ có Hiệp sĩ (luôn nói thật) và Kẻ nói dối (luôn nói dối). Người A nói: \"Ít nhất một trong hai chúng tôi (A và B) là kẻ nói dối.\" A và B là ai?",
            "On an island of Knights (always tell truth) and Knaves (always lie), A says: \"At least one of us (A and B) is a knave.\" What are A and B?",
            listOf("A là Hiệp sĩ, B là Kẻ nói dối", "A là Kẻ nói dối, B là Hiệp sĩ", "Cả hai là Hiệp sĩ", "Cả hai là Kẻ nói dối"),
            listOf("A is a Knight, B is a Knave", "A is a Knave, B is a Knight", "Both are Knights", "Both are Knaves"),
            0,
            "Nếu A là Kẻ nói dối thì câu \"ít nhất một người nói dối\" lại thành đúng (mâu thuẫn!). Vậy A phải là Hiệp sĩ (nói thật), suy ra B bắt buộc là Kẻ nói dối.",
            "If A were a Knave, the statement would be true (contradiction). So A is a Knight telling the truth, forcing B to be a Knave."
        ),
        q(
            10, "LOGICAL", "EXPERT",
            "Có 4 lá bài trước mặt hiển thị: [E], [K], [4], [7]. Quy tắc: \"Nếu một mặt là nguyên âm thì mặt kia là số chẵn.\" Cần lật ÍT NHẤT những lá nào để kiểm chứng quy tắc?",
            "Four cards show: [E], [K], [4], [7]. Rule: \"If a card has a vowel on one side, it has an even number on the other.\" Which minimum cards must you flip to test the rule?",
            listOf("Chỉ [E] và [4]", "Chỉ [E] và [7]", "[E], [4] và [7]", "Cả 4 lá bài"),
            listOf("Only [E] and [4]", "Only [E] and [7]", "[E], [4], and [7]", "All 4 cards"),
            1,
            "Bài toán chọn Wason: Cần kiểm tra [E] (xem mặt sau có chẵn không) và [7] (số lẻ — nếu mặt sau là nguyên âm thì vi phạm). [K] và [4] không thể làm sai mệnh đề kéo theo.",
            "Classic Wason selection task: Flip [E] (must have even back) and [7] (if vowel on back, rule fails). [K] and [4] cannot falsify the implication."
        )
    )

    private fun numericalQuestions(): List<QuestionEntity> = listOf(
        q(
            11, "NUMERICAL", "EASY",
            "Tìm số tiếp theo trong dãy số:  2, 6, 12, 20, 30, ?",
            "Find the next number in the sequence:  2, 6, 12, 20, 30, ?",
            listOf("40", "42", "44", "48"),
            listOf("40", "42", "44", "48"),
            1,
            "Hiệu giữa các số liên tiếp tăng thêm 2: +4, +6, +8, +10, nên tiếp theo là 30 + 12 = 42 (hay n(n+1) với n = 6 → 6×7 = 42).",
            "Consecutive differences increase by 2 (+4, +6, +8, +10), so next is 30 + 12 = 42 (also n(n+1) for n=6)."
        ),
        q(
            12, "NUMERICAL", "EASY",
            "Quan sát tháp số bên dưới (mỗi ô phía trên bằng tổng hai ô ngay dưới nó). Tìm giá trị dấu \"?\":",
            "Observe the number pyramid below (each upper block equals the sum of the two blocks directly beneath it). Find \"?\":",
            listOf("29", "30", "31", "33"),
            listOf("29", "30", "31", "33"),
            2,
            "Hàng giữa: 5 + 8 = 13 và 8 + 10 = 18. Do đó đỉnh tháp là 13 + 18 = 31.",
            "Middle row: 5 + 8 = 13 and 8 + 10 = 18. Therefore the apex equals 13 + 18 = 31.",
            visualSpec = "PYRAMID_NUM:?,13,18,5,8,10"
        ),
        q(
            13, "NUMERICAL", "EASY",
            "Tìm số còn thiếu:  3, 6, 11, 18, 27, ?",
            "Find the missing number:  3, 6, 11, 18, 27, ?",
            listOf("36", "38", "39", "41"),
            listOf("36", "38", "39", "41"),
            1,
            "Quy luật: cộng liên tiếp các số lẻ tăng dần (+3, +5, +7, +9, +11). Vậy 27 + 11 = 38 (công thức n² + 2).",
            "Add consecutive odd numbers (+3, +5, +7, +9, +11): 27 + 11 = 38 (formula n² + 2)."
        ),
        q(
            14, "NUMERICAL", "MEDIUM",
            "Tìm số tiếp theo trong dãy:  1, 4, 9, 16, 25, 36, ?",
            "Find the next number in the series:  1, 4, 9, 16, 25, 36, ?",
            listOf("45", "48", "49", "52"),
            listOf("45", "48", "49", "52"),
            2,
            "Đây là dãy bình phương của các số tự nhiên liên tiếp: 1², 2², 3², 4², 5², 6², tiếp theo là 7² = 49.",
            "These are squares of consecutive integers: 1², 2², 3², 4², 5², 6², followed by 7² = 49."
        ),
        q(
            15, "NUMERICAL", "MEDIUM",
            "Tìm số tiếp theo trong dãy xen kẽ:  5, 10, 8, 16, 14, 28, ?",
            "Find the next number in the alternating series:  5, 10, 8, 16, 14, 28, ?",
            listOf("24", "26", "30", "56"),
            listOf("24", "26", "30", "56"),
            1,
            "Quy luật xen kẽ: ×2 rồi −2. (5×2=10, 10−2=8, 8×2=16, 16−2=14, 14×2=28, 28−2=26).",
            "Alternating rule: ×2 then −2. Applying −2 to 28 yields 26."
        ),
        q(
            16, "NUMERICAL", "MEDIUM",
            "Tháp số Fibonacci bên dưới tuân theo quy luật mỗi ô trên bằng tổng hai ô ngay dưới. Giá trị đỉnh \"?\" là bao nhiêu?",
            "In this Fibonacci pyramid, every upper block equals the sum of the two blocks below it. What is \"?\"?",
            listOf("52", "54", "55", "58"),
            listOf("52", "54", "55", "58"),
            2,
            "8 + 13 = 21 và 13 + 21 = 34. Suy ra ô đỉnh là 21 + 34 = 55.",
            "8 + 13 = 21 and 13 + 21 = 34, so the top value is 21 + 34 = 55.",
            visualSpec = "PYRAMID_NUM:?,21,34,8,13,21"
        ),
        q(
            17, "NUMERICAL", "HARD",
            "Tìm số tiếp theo trong dãy:  2, 3, 5, 9, 17, 33, ?",
            "Find the next term in the sequence:  2, 3, 5, 9, 17, 33, ?",
            listOf("63", "64", "65", "66"),
            listOf("63", "64", "65", "66"),
            2,
            "Hiệu giữa hai số liên tiếp nhân đôi sau mỗi bước (+1, +2, +4, +8, +16, +32). Hoặc công thức a(n) = 2×a(n-1) − 1 → 2×33 − 1 = 65.",
            "Differences double each step (+1, +2, +4, +8, +16, +32), or a(n) = 2×a(n-1) − 1 → 65."
        ),
        q(
            18, "NUMERICAL", "HARD",
            "Nếu 5 cỗ máy sản xuất 5 linh kiện trong 5 phút, thì 100 cỗ máy cùng loại sản xuất 100 linh kiện trong bao nhiêu phút?",
            "If 5 machines make 5 widgets in 5 minutes, how many minutes does it take 100 machines to make 100 widgets?",
            listOf("1 phút", "5 phút", "20 phút", "100 phút"),
            listOf("1 minute", "5 minutes", "20 minutes", "100 minutes"),
            1,
            "Mỗi máy mất 5 phút để tạo ra 1 linh kiện. Khi 100 máy chạy song song, cả 100 linh kiện đều hoàn thành sau đúng 5 phút.",
            "Each machine takes 5 minutes to produce 1 widget. Running 100 machines in parallel produces 100 widgets in 5 minutes."
        ),
        q(
            19, "NUMERICAL", "EXPERT",
            "Tìm số tiếp theo trong dãy:  1, 2, 6, 24, 120, ?",
            "Find the next number:  1, 2, 6, 24, 120, ?",
            listOf("600", "700", "720", "840"),
            listOf("600", "700", "720", "840"),
            2,
            "Đây là dãy giai thừa n!: 1!=1, 2!=2, 3!=6, 4!=24, 5!=120, tiếp theo là 6! = 120 × 6 = 720.",
            "Factorial sequence n!: 1!, 2!, 3!, 4!, 5!, followed by 6! = 120 × 6 = 720."
        ),
        q(
            20, "NUMERICAL", "EXPERT",
            "Tìm số còn thiếu trong dãy:  7, 10, 8, 11, 9, 12, ?, 13",
            "Find the missing number:  7, 10, 8, 11, 9, 12, ?, 13",
            listOf("9", "10", "11", "14"),
            listOf("9", "10", "11", "14"),
            1,
            "Dãy gồm hai dãy con đan xen tăng +1: vị trí lẻ (7, 8, 9, 10) và vị trí chẵn (10, 11, 12, 13). Số cần tìm là 10.",
            "Two interleaved +1 series: odd positions (7, 8, 9, 10) and even positions (10, 11, 12, 13). Missing term is 10."
        )
    )

    private fun spatialQuestions(): List<QuestionEntity> = listOf(
        q(
            21, "SPATIAL", "EASY",
            "Quan sát chuỗi mũi tên quay đều theo chiều kim đồng hồ bên dưới. Ở bước dấu \"?\", mũi tên sẽ chỉ về hướng nào?",
            "Observe the arrow rotating steadily clockwise below. At \"?\", which direction will it point?",
            listOf("Hướng Lên (0°)", "Hướng Phải (90°)", "Hướng Xuống (180°)", "Hướng Trái (270°)"),
            listOf("Up (0°)", "Right (90°)", "Down (180°)", "Left (270°)"),
            3,
            "Mỗi bước mũi tên xoay +90° theo chiều kim đồng hồ: 0° (Lên) → 90° (Phải) → 180° (Xuống) → 270° (Trái).",
            "Each step rotates +90° clockwise: 0° (Up) → 90° (Right) → 180° (Down) → 270° (Left).",
            visualSpec = "SEQ_ROTATE:0,90,180"
        ),
        q(
            22, "SPATIAL", "EASY",
            "Quan sát dãy đa giác đều bên dưới. Hình tiếp theo thay cho dấu \"?\" có bao nhiêu cạnh?",
            "Observe the sequence of regular polygons below. How many sides does the next polygon at \"?\" have?",
            listOf("6 cạnh (Lục giác)", "7 cạnh (Thất giác)", "8 cạnh (Bát giác)", "9 cạnh (Cửu giác)"),
            listOf("6 sides (Hexagon)", "7 sides (Heptagon)", "8 sides (Octagon)", "9 sides (Nonagon)"),
            1,
            "Số cạnh tăng thêm 1 sau mỗi hình: Tam giác (3) → Hình vuông (4) → Ngũ giác (5) → Lục giác (6) → Thất giác (7 cạnh).",
            "Side count increments by +1 each frame: 3 → 4 → 5 → 6 → 7 sides (Heptagon).",
            visualSpec = "SEQ_POLYGONS:3,4,5,6"
        ),
        q(
            23, "SPATIAL", "EASY",
            "Chấm sáng di chuyển lần lượt qua các góc của lưới 3×3 theo chiều kim đồng hồ. Vị trí tiếp theo của chấm sáng là góc nào?",
            "The glowing dot moves sequentially across corners of the 3×3 grid clockwise. Which corner comes next?",
            listOf("Góc trên bên trái", "Góc trên bên phải", "Góc dưới bên trái", "Ô chính giữa"),
            listOf("Top-left corner", "Top-right corner", "Bottom-left corner", "Center square"),
            2,
            "Chấm đi qua: Trên-Trái → Trên-Phải → Dưới-Phải, nên bước tiếp theo theo chiều kim đồng hồ là Góc dưới bên trái.",
            "Clockwise corner traversal: Top-Left → Top-Right → Bottom-Right → Bottom-Left.",
            visualSpec = "GRID_DOT_MOVE:0,2,8"
        ),
        q(
            24, "SPATIAL", "MEDIUM",
            "Quan sát 3 chiếc đồng hồ theo quy luật tăng đều thời gian. Chiếc đồng hồ thứ tư ở dấu \"?\" sẽ chỉ mấy giờ?",
            "Observe the 3 clocks following a uniform time progression. What time will the 4th clock at \"?\" display?",
            listOf("4:15", "4:30", "4:45", "5:00"),
            listOf("4:15", "4:30", "4:45", "5:00"),
            2,
            "Mỗi đồng hồ tăng thêm đúng 1 giờ 15 phút: 1:00 → 2:15 → 3:30 → 4:45.",
            "Each clock advances by exactly 1 hour 15 minutes: 1:00 → 2:15 → 3:30 → 4:45.",
            visualSpec = "CLOCK_ANGLES:1:00,2:15,3:30"
        ),
        q(
            25, "SPATIAL", "MEDIUM",
            "Mũi tên quay từng góc 45° theo chiều kim đồng hồ. Sau 3 vị trí như hình vẽ (0°, 45°, 90°), hướng tiếp theo là gì?",
            "The pointer rotates 45° clockwise each step. After 0°, 45°, and 90°, which direction is next?",
            listOf("Đông Bắc (45°)", "Đông Nam (135°)", "Tây Nam (225°)", "Nam (180°)"),
            listOf("Northeast (45°)", "Southeast (135°)", "Southwest (225°)", "South (180°)"),
            1,
            "Cộng thêm 45° vào 90° (hướng Đông) ta được 135° (hướng Đông Nam).",
            "Adding 45° clockwise to 90° (East) yields 135° (Southeast).",
            visualSpec = "SEQ_ROTATE:0,45,90"
        ),
        q(
            26, "SPATIAL", "MEDIUM",
            "Quan sát dãy vòng tròn chia 8 phần bằng nhau. Ở bước \"?\", có bao nhiêu phần được tô màu?",
            "Observe the circles divided into 8 equal slices. At \"?\", what fraction of the wheel is shaded?",
            listOf("6/8", "7/8", "8/8", "4/8"),
            listOf("6/8", "7/8", "8/8", "4/8"),
            1,
            "Số phần tô màu tăng thêm 2/8 mỗi bước: 1/8 → 3/8 → 5/8 → 7/8.",
            "Shaded slices increase by +2/8 per step: 1/8 → 3/8 → 5/8 → 7/8.",
            visualSpec = "FRACTION_WHEEL:1/8,3/8,5/8"
        ),
        q(
            27, "SPATIAL", "HARD",
            "Quan sát lưới trải phẳng của khối lập phương bên dưới. Khi gấp lại thành khối lập phương 3D, mặt đối diện với mặt số 2 là mặt số mấy?",
            "Observe the unfolded cube net below. When folded into a 3D cube, which face is directly opposite face 2?",
            listOf("Mặt số 1", "Mặt số 4", "Mặt số 5", "Mặt số 6"),
            listOf("Face 1", "Face 4", "Face 5", "Face 6"),
            1,
            "Khi lấy mặt số 3 làm đáy: mặt 2 gập lên bên trái, mặt 4 gập lên bên phải nên 2 đối diện 4. Tương tự 1 đối diện 5 và 3 đối diện 6.",
            "Taking face 3 as the base: face 2 folds up on the left and face 4 folds up on the right, making 2 opposite 4 (also 1↔5, 3↔6).",
            visualSpec = "CUBE_NET:STANDARD"
        ),
        q(
            28, "SPATIAL", "HARD",
            "Hình chữ F nằm bên trái trục gương thẳng đứng nét đứt. Ảnh phản chiếu qua gương nằm bên phải có đặc điểm nào đúng?",
            "An F-shaped figure stands left of the dashed vertical mirror axis. Which property describes its horizontal reflection?",
            listOf("Hai nhánh ngang quay sang trái, thanh dọc ở bên phải", "Hai nhánh ngang quay xuống dưới", "Hình giữ nguyên hướng sang phải", "Hai nhánh ngang quay sang phải, thanh dọc ở dưới"),
            listOf("Horizontal arms point left, vertical stem on right", "Horizontal arms point downward", "Shape remains pointing right", "Arms point right, stem on bottom"),
            0,
            "Phản xạ qua gương thẳng đứng đảo ngược chiều trái-phải nhưng giữ nguyên chiều trên-dưới: thanh dọc chuyển sang bên phải và hai nhánh ngang chỉ sang trái.",
            "A vertical mirror flips left-right while preserving top-bottom: the vertical stem moves to the right and both arms point left.",
            visualSpec = "MIRROR_SHAPE:F_FLAG"
        ),
        q(
            29, "SPATIAL", "HARD",
            "Dãy đa giác bên dưới tăng số cạnh theo cấp số cộng: 3 cạnh, 5 cạnh, 7 cạnh. Hình ở vị trí \"?\" có bao nhiêu cạnh?",
            "The polygons below follow an arithmetic side progression: 3, 5, 7 sides. How many sides does the shape at \"?\" have?",
            listOf("8 cạnh", "9 cạnh", "10 cạnh", "11 cạnh"),
            listOf("8 sides", "9 sides", "10 sides", "11 sides"),
            1,
            "Mỗi bước số cạnh tăng thêm +2: 3 → 5 → 7 → 9 cạnh (Cửu giác đều).",
            "Each step adds +2 sides: 3 → 5 → 7 → 9 sides (regular nonagon).",
            visualSpec = "SEQ_POLYGONS:3,5,7"
        ),
        q(
            30, "SPATIAL", "EXPERT",
            "Một khối lập phương lớn kích thước 3×3×3 được sơn kín màu xanh ở cả 6 mặt ngoài, sau đó cắt thành 27 khối lập phương nhỏ 1×1×1. Có bao nhiêu khối nhỏ được sơn ĐÚNG 2 mặt?",
            "A 3×3×3 cube is painted blue on all 6 outer faces, then cut into 27 unit cubes (1×1×1). How many small cubes have EXACTLY 2 painted faces?",
            listOf("6 khối", "8 khối", "12 khối", "16 khối"),
            listOf("6 cubes", "8 cubes", "12 cubes", "16 cubes"),
            2,
            "Các khối được sơn đúng 2 mặt nằm ở chính giữa mỗi cạnh của khối lập phương. Khối lập phương có 12 cạnh, mỗi cạnh có 1 khối giữa → tổng cộng 12 khối.",
            "Cubes with exactly 2 painted faces sit at the center of each edge. A cube has 12 edges with 1 middle cube each → 12 cubes."
        )
    )
}
