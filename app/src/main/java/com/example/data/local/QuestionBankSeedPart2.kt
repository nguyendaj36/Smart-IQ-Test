package com.example.data.local

object QuestionBankSeedPart2 {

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

    fun patternQuestions(): List<QuestionEntity> = listOf(
        q(
            31, "PATTERN", "EASY",
            "Ma trận Raven 3×3 bên dưới có mỗi hàng và mỗi cột chứa đủ 3 hình khác nhau. Hình nào phù hợp để điền vào dấu \"?\"?",
            "In this 3×3 Raven matrix, every row and column contains all 3 distinct shapes once. Which shape fills \"?\"?",
            listOf("Hình tròn", "Hình vuông", "Hình tam giác", "Hình thoi"),
            listOf("Circle", "Square", "Triangle", "Diamond"),
            1,
            "Hàng 3 đã có Tam giác và Tròn; Cột 3 đã có Tam giác và Tròn. Do đó ô \"?\" chắc chắn là Hình vuông.",
            "Row 3 already has Triangle and Circle, and Column 3 also has Triangle and Circle. Thus \"?\" must be Square.",
            visualSpec = "MATRIX_SHAPES:LATIN_SQUARE"
        ),
        q(
            32, "PATTERN", "EASY",
            "Trong ma trận chấm tròn 3×3 bên dưới, số chấm ở cột thứ ba tuân theo quy luật theo từng hàng. Ô \"?\" có bao nhiêu chấm?",
            "In the 3×3 dot matrix below, the third column follows a row rule. How many dots belong in \"?\"?",
            listOf("5 chấm", "6 chấm", "7 chấm", "8 chấm"),
            listOf("5 dots", "6 dots", "7 dots", "8 dots"),
            2,
            "Ở mỗi hàng: Cột 1 + Cột 2 = Cột 3. Hàng 1: 1+2=3; Hàng 2: 2+3=5; Hàng 3: 3+4 = 7 chấm.",
            "In every row: Col 1 + Col 2 = Col 3. Row 1: 1+2=3; Row 2: 2+3=5; Row 3: 3+4 = 7 dots.",
            visualSpec = "MATRIX_SHAPES:COUNT_ADD"
        ),
        q(
            33, "PATTERN", "MEDIUM",
            "Quan sát ma trận 3×3 về hình dạng và kiểu tô màu. Ô dấu \"?\" là hình nào?",
            "Examine the 3×3 shape-and-fill progression matrix. Which figure completes \"?\"?",
            listOf("Tam giác viền rỗng", "Tam giác tô một nửa", "Tam giác tô đặc hoàn toàn", "Hình vuông tô đặc"),
            listOf("Hollow Triangle", "Half-Filled Triangle", "Solid Filled Triangle", "Solid Square"),
            2,
            "Mỗi hàng giữ nguyên một loại hình (Hàng 3 là Tam giác), còn kiểu tô chuyển từ trái sang phải: Rỗng → Nửa → Tô đặc. Vậy ô \"?\" là Tam giác tô đặc.",
            "Each row keeps one shape (Row 3 = Triangle) while fill progresses left-to-right: Outline → Half → Solid. Hence Solid Triangle.",
            visualSpec = "MATRIX_SHAPES:FILL_CYCLE"
        ),
        q(
            34, "PATTERN", "MEDIUM",
            "Quan sát ma trận mũi tên xoay 3×3 bên dưới. Mũi tên ở ô \"?\" chỉ về hướng nào?",
            "Study the 3×3 rotating arrow matrix below. Which direction does the arrow in \"?\" point?",
            listOf("Hướng Lên (0°)", "Hướng Phải (90°)", "Hướng Xuống (180°)", "Hướng Trái (270°)"),
            listOf("Up (0°)", "Right (90°)", "Down (180°)", "Left (270°)"),
            0,
            "Đi từ trái sang phải (và từ trên xuống dưới), mỗi bước mũi tên xoay +90° theo chiều kim đồng hồ. Hàng 3: Xuống (180°) → Trái (270°) → Lên (0°).",
            "Moving across each row (and down each column), arrows rotate +90° clockwise: Down → Left → Up (0°).",
            visualSpec = "MATRIX_SHAPES:ROTATE_CW"
        ),
        q(
            35, "PATTERN", "MEDIUM",
            "Tìm bộ chữ cái tiếp theo theo quy luật:  AZ, BY, CX, DW, ?",
            "Find the next letter pair in the pattern:  AZ, BY, CX, DW, ?",
            listOf("EV", "EU", "FV", "EX"),
            listOf("EV", "EU", "FV", "EX"),
            0,
            "Chữ cái đầu tiến dần theo bảng chữ cái (A, B, C, D, E), chữ cái thứ hai lùi dần từ cuối bảng (Z, Y, X, W, V). Kết quả là EV.",
            "First letter advances forward (A, B, C, D, E) while second letter steps backward (Z, Y, X, W, V) → EV."
        ),
        q(
            36, "PATTERN", "HARD",
            "Trong ma trận vòng tròn đồng tâm 3×3 bên dưới, số vòng tròn tăng đều theo cả hàng ngang và cột dọc. Ô \"?\" có bao nhiêu vòng đồng tâm?",
            "In this 3×3 concentric-ring matrix, ring count increases consistently across rows and columns. How many rings belong in \"?\"?",
            listOf("4 vòng", "5 vòng", "6 vòng", "7 vòng"),
            listOf("4 rings", "5 rings", "6 rings", "7 rings"),
            1,
            "Hàng 1: 1, 2, 3; Hàng 2: 2, 3, 4; Hàng 3: 3, 4, 5 vòng đồng tâm.",
            "Row 1: 1, 2, 3; Row 2: 2, 3, 4; Row 3: 3, 4, 5 concentric rings.",
            visualSpec = "MATRIX_SHAPES:NESTED_SCALE"
        ),
        q(
            37, "PATTERN", "HARD",
            "Ma trận lưới 2×2 bên dưới áp dụng phép chồng hình loại trừ (XOR): ô nào xuất hiện ở CẢ cột 1 và cột 2 sẽ biến mất ở cột 3; ô chỉ xuất hiện ở 1 trong 2 cột sẽ được giữ lại. Ô \"?\" có những phần nào được tô?",
            "In this 3×3 matrix of 2×2 mini-grids, Col 3 = Col 1 XOR Col 2 (cells filled in BOTH cancel out; cells filled in only ONE remain). Which mini-cells are filled in \"?\"?",
            listOf("2 ô bên trái", "2 ô bên phải", "2 ô chéo chính", "Cả 4 ô"),
            listOf("Left 2 cells", "Right 2 cells", "Main diagonal cells", "All 4 cells"),
            1,
            "Hàng 3: Cột 1 có (Trên-Trái, Dưới-Phải), Cột 2 có (Trên-Trái, Trên-Phải). Ô Trên-Trái trùng nhau nên triệt tiêu; còn lại Trên-Phải và Dưới-Phải (2 ô bên phải).",
            "Row 3: Col 1 has (TL, BR), Col 2 has (TL, TR). Top-Left cancels out, leaving Top-Right and Bottom-Right (right 2 cells).",
            visualSpec = "MATRIX_SHAPES:XOR_GRID"
        ),
        q(
            38, "PATTERN", "HARD",
            "Tìm quy luật chuỗi ký hiệu chữ cái:  B2, D4, G7, K11, ?",
            "Find the next code in the pattern:  B2, D4, G7, K11, ?",
            listOf("O15", "P16", "N14", "Q17"),
            listOf("O15", "P16", "N14", "Q17"),
            1,
            "Số đứng sau chính là vị trí của chữ cái trong bảng chữ cái tiếng Anh, và khoảng cách tăng dần +2, +3, +4, +5: 2→4→7→11→16. Chữ thứ 16 là P → P16.",
            "The number matches the alphabet index, increasing by +2, +3, +4, +5: 2→4→7→11→16. The 16th letter is P → P16."
        ),
        q(
            39, "PATTERN", "EXPERT",
            "Quan sát mũi tên xoay ngược chiều kim đồng hồ 90° mỗi bước: 315° (Tây Bắc) → 225° (Tây Nam) → 135° (Đông Nam) → \"?\". Bước tiếp theo là góc nào?",
            "The pointer rotates 90° counter-clockwise per frame: 315° (NW) → 225° (SW) → 135° (SE) → \"?\". What comes next?",
            listOf("Đông Bắc (45°)", "Hướng Bắc (0°)", "Tây Bắc (315°)", "Hướng Đông (90°)"),
            listOf("Northeast (45°)", "North (0°)", "Northwest (315°)", "East (90°)"),
            0,
            "Mỗi bước giảm 90°: 315° − 90° = 225°; 225° − 90° = 135°; 135° − 90° = 45° (Đông Bắc).",
            "Subtracting 90° each step: 315° → 225° → 135° → 45° (Northeast).",
            visualSpec = "SEQ_ROTATE:315,225,135"
        ),
        q(
            40, "PATTERN", "EXPERT",
            "Trong một hệ mã hóa quy luật: 2 ⊕ 3 = 13, 3 ⊕ 4 = 25, 5 ⊕ 2 = 29. Hỏi 4 ⊕ 6 bằng bao nhiêu?",
            "Under a hidden operator: 2 ⊕ 3 = 13, 3 ⊕ 4 = 25, 5 ⊕ 2 = 29. What is 4 ⊕ 6?",
            listOf("48", "50", "52", "56"),
            listOf("48", "50", "52", "56"),
            2,
            "Quy luật là a ⊕ b = a² + b². Kiểm tra: 2²+3²=13, 3²+4²=25, 5²+2²=29. Suy ra 4² + 6² = 16 + 36 = 52.",
            "The rule is a ⊕ b = a² + b². Check: 2²+3²=13, 3²+4²=25, 5²+2²=29. Thus 4² + 6² = 16 + 36 = 52."
        )
    )

    fun verbalQuestions(): List<QuestionEntity> = listOf(
        q(
            41, "VERBAL", "EASY",
            "Hoàn thành cặp tương đồng:  BÁC SĨ : BỆNH VIỆN  ::  GIÁO VIÊN : ?",
            "Complete the analogy:  DOCTOR : HOSPITAL  ::  TEACHER : ?",
            listOf("Sách vở", "Trường học", "Học sinh", "Bảng đen"),
            listOf("Books", "School", "Student", "Chalkboard"),
            1,
            "Quan hệ \"Nghề nghiệp : Nơi làm việc chính\". Bác sĩ làm việc tại bệnh viện, giáo viên làm việc tại trường học.",
            "Relationship is \"Profession : Workplace\". A doctor works at a hospital; a teacher works at a school."
        ),
        q(
            42, "VERBAL", "EASY",
            "Chọn từ KHÁC LOẠI nhất so với ba từ còn lại:",
            "Choose the word that is LEAST like the other three:",
            listOf("Thủy ngân", "Sắt", "Đồng", "Nhôm"),
            listOf("Mercury", "Iron", "Copper", "Aluminum"),
            0,
            "Ở điều kiện nhiệt độ phòng, Thủy ngân là kim loại duy nhất tồn tại ở thể lỏng; ba kim loại còn lại đều ở thể rắn.",
            "At room temperature, Mercury is the only liquid metal; Iron, Copper, and Aluminum are solids."
        ),
        q(
            43, "VERBAL", "EASY",
            "Hoàn thành cặp tương đồng:  MẮT : NHÌN  ::  TAI : ?",
            "Complete the analogy:  EYE : SEE  ::  EAR : ?",
            listOf("Âm thanh", "Nghe", "Âm nhạc", "Đeo"),
            listOf("Sound", "Hear", "Music", "Wear"),
            1,
            "Quan hệ \"Giác quan : Động từ chức năng\". Mắt dùng để nhìn, tai dùng để nghe.",
            "Relationship is \"Sensory organ : Primary verb function\". Eyes see; ears hear."
        ),
        q(
            44, "VERBAL", "MEDIUM",
            "Hoàn thành cặp tương đồng:  KIẾN TRÚC SƯ : BẢN VẼ  ::  NHẠC SĨ : ?",
            "Complete the analogy:  ARCHITECT : BLUEPRINT  ::  COMPOSER : ?",
            listOf("Đàn piano", "Bản tổng phổ", "Khán giả", "Sân khấu"),
            listOf("Piano", "Musical score", "Audience", "Stage"),
            1,
            "Quan hệ \"Người sáng tạo : Thiết kế kỹ thuật đại diện cho tác phẩm\". Kiến trúc sư tạo bản vẽ, nhạc sĩ sáng tác bản tổng phổ.",
            "Relationship is \"Creator : Formal notation/design\". An architect drafts a blueprint; a composer writes a musical score."
        ),
        q(
            45, "VERBAL", "MEDIUM",
            "Chọn khái niệm KHÁC LOẠI so với nhóm còn lại:",
            "Select the concept that does NOT belong with the others:",
            listOf("Hình vuông", "Hình thoi", "Hình chữ nhật", "Hình thang cân"),
            listOf("Square", "Rhombus", "Rectangle", "Isosceles trapezoid"),
            3,
            "Hình vuông, hình thoi và hình chữ nhật đều là hình bình hành (có hai cặp cạnh đối song song). Hình thang cân chỉ có một cặp cạnh đối song song.",
            "Square, rhombus, and rectangle are all parallelograms (two pairs of parallel sides); an isosceles trapezoid has only one pair."
        ),
        q(
            46, "VERBAL", "MEDIUM",
            "Hoàn thành cặp tương đồng:  NHIỆT KẾ : NHIỆT ĐỘ  ::  PHONG KẾ : ?",
            "Complete the analogy:  THERMOMETER : TEMPERATURE  ::  ANEMOMETER : ?",
            listOf("Áp suất khí quyển", "Tốc độ gió", "Độ ẩm không khí", "Lượng mưa"),
            listOf("Air pressure", "Wind speed", "Humidity", "Rainfall"),
            1,
            "Nhiệt kế đo nhiệt độ, còn phong kế (anemometer) là dụng cụ chuyên đo tốc độ gió.",
            "A thermometer measures temperature, whereas an anemometer measures wind speed."
        ),
        q(
            47, "VERBAL", "HARD",
            "Hoàn thành cặp tương đồng:  TIỀN ĐỀ : KẾT LUẬN  ::  NGUYÊN NHÂN : ?",
            "Complete the analogy:  PREMISE : CONCLUSION  ::  CAUSE : ?",
            listOf("Bằng chứng", "Hệ quả", "Giả thuyết", "Quy luật"),
            listOf("Evidence", "Effect", "Hypothesis", "Rule"),
            1,
            "Trong suy luận, tiền đề dẫn tới kết luận; trong quan hệ nhân quả, nguyên nhân dẫn tới hệ quả.",
            "A premise leads to a conclusion just as a cause leads to an effect."
        ),
        q(
            48, "VERBAL", "HARD",
            "Chọn từ có nghĩa TRÁI NGƯỢC rõ rệt nhất với \"PHÙ DU\" (tạm bợ, ngắn ngủi):",
            "Choose the clearest ANTONYM of \"EPHEMERAL\" (short-lived, fleeting):",
            listOf("Mong manh", "Vĩnh cửu", "Trừu tượng", "Thịnh vượng"),
            listOf("Fragile", "Perpetual", "Abstract", "Prosperous"),
            1,
            "\"Phù du\" chỉ sự tồn tại chóng tàn, ngắn ngủi; trái nghĩa trực tiếp nhất là \"Vĩnh cửu\" (tồn tại mãi mãi).",
            "\"Ephemeral\" means brief or fleeting; its direct antonym is \"Perpetual\" (lasting forever)."
        ),
        q(
            49, "VERBAL", "EXPERT",
            "Hoàn thành cặp tương đồng nâng cao:  LỖI THỜI : CÁCH TÂN  ::  TRÌ TRỆ : ?",
            "Complete the advanced analogy:  OBSOLETE : INNOVATION  ::  STAGNANT : ?",
            listOf("Bất động", "Động lực", "Truyền thống", "Tĩnh lặng"),
            listOf("Motionless", "Momentum", "Tradition", "Silence"),
            1,
            "Cách tân khắc phục trạng thái lỗi thời; tương tự, động lực (momentum) khắc phục sự trì trệ.",
            "Innovation remedies obsolescence just as momentum overcomes stagnation."
        ),
        q(
            50, "VERBAL", "EXPERT",
            "Chọn cặp từ có mối quan hệ TƯƠNG ĐỒNG nhất với cặp:  \"CHÂM BIẾM : HÀI HƯỚC\"",
            "Choose the pair that best matches the relationship of:  \"SATIRE : HUMOR\"",
            listOf("Bi kịch : Nỗi buồn", "Ngụ ngôn : Bài học", "Cơn bão : Chiếc dù", "Kính hiển vi : Tế bào"),
            listOf("Tragedy : Sorrow", "Fable : Moral", "Storm : Umbrella", "Microscope : Cell"),
            1,
            "Châm biếm là một thể loại văn học sử dụng hài hước để truyền tải thông điệp, giống như ngụ ngôn là thể loại truyền tải bài học đạo đức.",
            "Satire is a literary form defined by humor to convey critique, paralleling how a fable is a literary form defined by delivering a moral."
        )
    )

    fun analyticalQuestions(): List<QuestionEntity> = listOf(
        q(
            51, "ANALYTICAL", "EASY",
            "Nếu hôm kia là thứ Năm, thì ngày mai là thứ mấy?",
            "If the day before yesterday was Thursday, what day is tomorrow?",
            listOf("Thứ Bảy", "Chủ Nhật", "Thứ Hai", "Thứ Ba"),
            listOf("Saturday", "Sunday", "Monday", "Tuesday"),
            1,
            "Hôm kia là thứ Năm → Hôm qua là thứ Sáu → Hôm nay là thứ Bảy → Ngày mai là Chủ Nhật.",
            "Day before yesterday = Thursday → Yesterday = Friday → Today = Saturday → Tomorrow = Sunday."
        ),
        q(
            52, "ANALYTICAL", "EASY",
            "Một chiếc đồng hồ đánh 6 tiếng chuông mất 5 giây (tính từ tiếng đầu tiên đến tiếng cuối cùng). Hỏi để đánh 12 tiếng chuông mất bao nhiêu giây?",
            "A clock takes 5 seconds to strike 6 times (from first chime to last). How many seconds does it take to strike 12 times?",
            listOf("10 giây", "11 giây", "12 giây", "13 giây"),
            listOf("10 seconds", "11 seconds", "12 seconds", "13 seconds"),
            1,
            "6 tiếng chuông có 5 khoảng nghỉ, nên mỗi khoảng nghỉ là 5 ÷ 5 = 1 giây. 12 tiếng chuông có 11 khoảng nghỉ → 11 × 1 = 11 giây.",
            "6 chimes contain 5 intervals (1 second each). 12 chimes contain 11 intervals → 11 seconds."
        ),
        q(
            53, "ANALYTICAL", "EASY",
            "Có 10 người trong phòng họp, mỗi người bắt tay với tất cả những người còn lại đúng 1 lần. Tổng cộng có bao nhiêu cái bắt tay?",
            "There are 10 people in a meeting room. Every person shakes hands with every other person exactly once. How many handshakes occur in total?",
            listOf("40", "45", "50", "90"),
            listOf("40", "45", "50", "90"),
            1,
            "Số cái bắt tay là tổ hợp C(10, 2) = 10 × 9 ÷ 2 = 45.",
            "Total handshakes = C(10, 2) = 10 × 9 / 2 = 45."
        ),
        q(
            54, "ANALYTICAL", "MEDIUM",
            "Một hồ sen có diện tích lá sen tăng gấp đôi mỗi ngày. Sau 20 ngày lá sen phủ kín mặt hồ. Hỏi sau bao nhiêu ngày lá sen phủ được một nửa mặt hồ?",
            "A patch of lily pads doubles in size every day. It covers the entire pond in 20 days. On which day did it cover half the pond?",
            listOf("Ngày thứ 10", "Ngày thứ 15", "Ngày thứ 18", "Ngày thứ 19"),
            listOf("Day 10", "Day 15", "Day 18", "Day 19"),
            3,
            "Vì diện tích tăng gấp đôi mỗi ngày nên ngày ngay trước ngày phủ kín (ngày 20) chính là ngày phủ một nửa: ngày thứ 19.",
            "Since the area doubles daily, it covered half the pond exactly one day before full coverage: Day 19."
        ),
        q(
            55, "ANALYTICAL", "MEDIUM",
            "Một cây vợt và một quả bóng có tổng giá 110.000đ. Cây vợt đắt hơn quả bóng đúng 100.000đ. Quả bóng giá bao nhiêu?",
            "A bat and a ball cost $1.10 in total. The bat costs $1.00 more than the ball. How much does the ball cost?",
            listOf("10.000đ", "5.000đ", "15.000đ", "20.000đ"),
            listOf("$0.10", "$0.05", "$0.15", "$0.20"),
            1,
            "Gọi giá bóng là x → vợt là x + 100.000. Ta có 2x + 100.000 = 110.000 → 2x = 10.000 → x = 5.000đ.",
            "Let ball = x, bat = x + $1.00. Then 2x + 1.00 = 1.10 → 2x = 0.10 → x = $0.05."
        ),
        q(
            56, "ANALYTICAL", "MEDIUM",
            "Một con ốc sên leo tường cao 10 mét. Ban ngày nó bò lên 3 mét, ban đêm tụt xuống 2 mét. Đến ngày thứ mấy thì ốc sên chạm đỉnh tường?",
            "A snail climbs a 10-meter wall. Each day it climbs up 3 meters, and each night it slips down 2 meters. On which day does it reach the top?",
            listOf("Ngày thứ 7", "Ngày thứ 8", "Ngày thứ 9", "Ngày thứ 10"),
            listOf("Day 7", "Day 8", "Day 9", "Day 10"),
            1,
            "Hết 7 ngày đêm, ốc sên ở độ cao 7 mét. Sang ban ngày thứ 8, nó leo thêm 3 mét lên đúng 10 mét và chạm đỉnh trước khi trời tối!",
            "After 7 full days/nights it reaches 7 meters. During Day 8 it climbs 3 meters to reach 10 meters without slipping back."
        ),
        q(
            57, "ANALYTICAL", "HARD",
            "Năm cuốn sách (Toán, Lý, Hóa, Sinh, Sử) xếp trên giá từ trái sang phải: Toán ở bên trái Lý; Hóa nằm giữa Lý và Sinh; Sử nằm ngoài cùng bên phải. Cuốn sách nào đứng thứ hai từ trái sang?",
            "Five books (Math, Physics, Chem, Bio, History) sit left-to-right: Math is left of Physics; Chem is between Physics and Bio; History is rightmost. Which book is 2nd from the left?",
            listOf("Toán", "Lý", "Hóa", "Sinh"),
            listOf("Math", "Physics", "Chem", "Bio"),
            1,
            "Thứ tự duy nhất thỏa mãn tất cả điều kiện là: Toán – Lý – Hóa – Sinh – Sử. Vậy Lý đứng vị trí thứ 2 từ trái sang.",
            "The unique left-to-right arrangement is Math – Physics – Chem – Bio – History, so Physics is 2nd from left."
        ),
        q(
            58, "ANALYTICAL", "HARD",
            "Bạn có 8 đồng xu giống hệt nhau, trong đó có ĐÚNG 1 đồng xu giả nhẹ hơn. Với cân đĩa hai bên, cần ÍT NHẤT bao nhiêu lần cân để chắc chắn tìm ra đồng xu giả?",
            "You have 8 identical-looking coins, one of which is counterfeit and lighter. Using a balance scale, what is the MINIMUM number of weighings guaranteed to find it?",
            listOf("1 lần cân", "2 lần cân", "3 lần cân", "4 lần cân"),
            listOf("1 weighing", "2 weighings", "3 weighings", "4 weighings"),
            1,
            "Chia thành 3 nhóm (3, 3, 2). Lần 1 cân (3 vs 3): nếu bằng nhau thì đồng giả ở nhóm 2 (cân lần 2 ra ngay); nếu lệch thì lấy nhóm 3 nhẹ hơn cân (1 vs 1) ra ngay! Tổng chỉ 2 lần.",
            "Split into groups of (3, 3, 2). Weigh 3 vs 3: if balanced, weigh the remaining 2; if unbalanced, weigh 1 vs 1 from the lighter 3. Guaranteed in 2 weighings!"
        ),
        q(
            59, "ANALYTICAL", "EXPERT",
            "Một người đi ô tô từ A đến B với vận tốc 40 km/h, rồi quay ngược từ B về A với vận tốc 60 km/h. Vận tốc trung bình cho cả hành trình đi và về là bao nhiêu?",
            "A driver travels from A to B at 40 km/h and returns from B to A at 60 km/h. What is the average speed for the entire round trip?",
            listOf("48 km/h", "50 km/h", "52 km/h", "45 km/h"),
            listOf("48 km/h", "50 km/h", "52 km/h", "45 km/h"),
            0,
            "Vận tốc trung bình trên cùng quãng đường là trung bình điều hòa: 2×v1×v2 / (v1+v2) = (2×40×60) / (40+60) = 4800 / 100 = 48 km/h.",
            "Round-trip average speed is the harmonic mean: 2·v1·v2 / (v1+v2) = 4800 / 100 = 48 km/h (not 50 km/h!)."
        ),
        q(
            60, "ANALYTICAL", "EXPERT",
            "Trong một hộp kín có 5 tất trắng, 7 tất đen và 9 tất xanh. Bạn cần rút nhắm mắt ÍT NHẤT bao nhiêu chiếc tất để CHẮC CHẮN có ít nhất 1 đôi cùng màu (2 chiếc giống màu nhau)?",
            "A dark drawer holds 5 white, 7 black, and 9 blue socks. What is the MINIMUM number of socks you must draw blindly to GUARANTEE at least 1 matching pair (2 socks of the same color)?",
            listOf("3 chiếc", "4 chiếc", "6 chiếc", "8 chiếc"),
            listOf("3 socks", "4 socks", "6 socks", "8 socks"),
            1,
            "Theo nguyên lý Dirichlet (Pigeonhole): có 3 màu nên trong trường hợp xấu nhất 3 chiếc đầu có 3 màu khác nhau. Chiếc thứ 4 chắc chắn trùng màu với một trong 3 chiếc trước!",
            "By the Pigeonhole Principle: with 3 colors, the first 3 draws could all differ, so the 4th sock guarantees a matching pair."
        )
    )
}
