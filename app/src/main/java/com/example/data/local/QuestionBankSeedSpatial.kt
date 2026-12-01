package com.example.data.local

object QuestionBankSeedSpatial {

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
        topic = "SPATIAL",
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
            109, "EASY",
            "Mũi tên xoay đều +90° theo chiều kim đồng hồ từ hướng Phải (90°). Ở vị trí \"?\", mũi tên chỉ hướng nào?",
            "The arrow rotates +90° clockwise starting from Right (90°). Which direction does it point at \"?\"?",
            listOf("Hướng Lên (0°)", "Hướng Phải (90°)", "Hướng Xuống (180°)", "Hướng Trái (270°)"),
            listOf("Up (0°)", "Right (90°)", "Down (180°)", "Left (270°)"),
            0,
            "Chuỗi góc: 90° (Phải) → 180° (Xuống) → 270° (Trái) → 360° ≡ 0° (Hướng Lên).",
            "Angles advance +90°: 90° (Right) → 180° (Down) → 270° (Left) → 0° (Up).",
            visualSpec = "SEQ_ROTATE:90,180,270"
        ),
        q(
            110, "EASY",
            "Quan sát dãy vòng phân số chia 6 phần bằng nhau. Ở ô \"?\", phần tô màu là bao nhiêu?",
            "Observe the 6-slice fraction wheels below. What fraction is shaded at \"?\"?",
            listOf("3/6", "4/6", "5/6", "6/6"),
            listOf("3/6", "4/6", "5/6", "6/6"),
            1,
            "Mỗi bước tăng thêm 1/6: 1/6 → 2/6 → 3/6 → 4/6.",
            "Shaded area adds +1/6 per step: 1/6 → 2/6 → 3/6 → 4/6.",
            visualSpec = "FRACTION_WHEEL:1/6,2/6,3/6"
        ),
        q(
            111, "EASY",
            "Chấm sáng di chuyển thẳng theo đường chéo chính từ góc trên-trái xuống góc dưới-phải trong lưới 3×3. Bước trước đó là trên-trái, chính giữa, dưới-phải; nếu quay vòng lại từ đầu thì bước tiếp theo là ô nào?",
            "The glowing dot moves along the main diagonal (Top-Left → Center → Bottom-Right). If it cycles back to the start, which cell comes next?",
            listOf("Góc trên bên trái", "Góc trên bên phải", "Ô chính giữa", "Góc dưới bên trái"),
            listOf("Top-left corner", "Top-right corner", "Center square", "Bottom-left corner"),
            0,
            "Chu kỳ 3 ô đường chéo chính lặp lại: Trên-Trái → Giữa → Dưới-Phải → quay lại Trên-Trái.",
            "The 3-step diagonal cycle repeats: Top-Left → Center → Bottom-Right → Top-Left.",
            visualSpec = "GRID_DOT_MOVE:0,4,8"
        ),
        q(
            112, "EASY",
            "Quan sát dãy đa giác giảm dần số cạnh: 8 cạnh, 7 cạnh, 6 cạnh. Hình thay cho \"?\" có bao nhiêu cạnh?",
            "Observe the regular polygons decreasing in sides: 8, 7, 6 sides. How many sides does \"?\" have?",
            listOf("3 cạnh", "4 cạnh", "5 cạnh (Ngũ giác)", "9 cạnh"),
            listOf("3 sides", "4 sides", "5 sides (Pentagon)", "9 sides"),
            2,
            "Mỗi hình giảm 1 cạnh: 8 → 7 → 6 → 5 cạnh (Ngũ giác đều).",
            "Each step subtracts 1 side: 8 → 7 → 6 → 5 sides (Pentagon).",
            visualSpec = "SEQ_POLYGONS:8,7,6"
        ),
        q(
            113, "EASY",
            "Quan sát 3 chiếc đồng hồ tăng đều thời gian: 12:00 → 12:30 → 1:00 → \"?\". Đồng hồ thứ tư chỉ mấy giờ?",
            "Observe the 3 clocks advancing uniformly: 12:00 → 12:30 → 1:00 → \"?\". What time is next?",
            listOf("1:15", "1:30", "2:00", "2:30"),
            listOf("1:15", "1:30", "2:00", "2:30"),
            1,
            "Mỗi bước cộng thêm đúng 30 phút: 1:00 + 30 phút = 1:30.",
            "Each clock advances by 30 minutes: 1:00 + 30 min = 1:30.",
            visualSpec = "CLOCK_ANGLES:12:00,12:30,1:00"
        ),
        q(
            114, "EASY",
            "Một hình lập phương tiêu chuẩn có bao nhiêu đỉnh, bao nhiêu cạnh và bao nhiêu mặt?",
            "How many vertices, edges, and faces does a standard cube have?",
            listOf("6 đỉnh, 12 cạnh, 8 mặt", "8 đỉnh, 12 cạnh, 6 mặt", "8 đỉnh, 8 cạnh, 6 mặt", "12 đỉnh, 8 cạnh, 6 mặt"),
            listOf("6 vertices, 12 edges, 8 faces", "8 vertices, 12 edges, 6 faces", "8 vertices, 8 edges, 6 faces", "12 vertices, 8 edges, 6 faces"),
            1,
            "Khối lập phương luôn có 8 đỉnh, 12 cạnh và 6 mặt vuông (thỏa công thức Euler: V − E + F = 8 − 12 + 6 = 2).",
            "A cube has 8 vertices, 12 edges, and 6 faces (satisfying Euler's formula V − E + F = 2)."
        ),
        q(
            115, "MEDIUM",
            "Quan sát lưới khối lập phương bên dưới. Khi gấp thành hình 3D, mặt đối diện với mặt số 1 là mặt số mấy?",
            "Using the unfolded cube net below, when folded into a 3D cube, which face is opposite face 1?",
            listOf("Mặt số 3", "Mặt số 4", "Mặt số 5", "Mặt số 6"),
            listOf("Face 3", "Face 4", "Face 5", "Face 6"),
            2,
            "Trên trục dọc [1, 3, 5, 6], các mặt cách nhau 1 ô sẽ đối diện nhau khi gấp lại: 1 đối diện 5, và 3 đối diện 6.",
            "Along the vertical strip [1, 3, 5, 6], alternating faces become opposites when folded: 1 opposite 5, 3 opposite 6.",
            visualSpec = "CUBE_NET:STANDARD"
        ),
        q(
            116, "MEDIUM",
            "Mũi tên quay từng góc +45° theo chiều kim đồng hồ: 90° → 135° → 180° → \"?\". Góc tiếp theo là hướng nào?",
            "The pointer turns +45° clockwise each frame: 90° → 135° → 180° → \"?\". Which direction comes next?",
            listOf("Đông Nam (135°)", "Tây Nam (225°)", "Tây (270°)", "Tây Bắc (315°)"),
            listOf("Southeast (135°)", "Southwest (225°)", "West (270°)", "Northwest (315°)"),
            1,
            "180° + 45° = 225° (hướng Tây Nam).",
            "180° + 45° = 225° (Southwest).",
            visualSpec = "SEQ_ROTATE:90,135,180"
        ),
        q(
            117, "MEDIUM",
            "Quan sát 3 đồng hồ bên dưới: 3:00 → 4:30 → 6:00 → \"?\". Thời gian tiếp theo là mấy giờ?",
            "Observe the 3 clocks: 3:00 → 4:30 → 6:00 → \"?\". What time belongs at \"?\"?",
            listOf("7:00", "7:15", "7:30", "8:00"),
            listOf("7:00", "7:15", "7:30", "8:00"),
            2,
            "Mỗi đồng hồ tăng thêm đúng 1 giờ 30 phút: 6:00 + 1h30 = 7:30.",
            "Each step adds 1 hour 30 minutes: 6:00 + 1h30 = 7:30.",
            visualSpec = "CLOCK_ANGLES:3:00,4:30,6:00"
        ),
        q(
            118, "MEDIUM",
            "Chấm sáng di chuyển dọc theo viền ngoài lưới 3×3 ngược chiều kim đồng hồ: Trên-Trái (1,1) → Giữa-Trái (2,1) → Dưới-Trái (3,1). Ô tiếp theo của chấm sáng là vị trí nào?",
            "The dot travels down the left column of the 3×3 grid: Top-Left (row 1, col 1) → Mid-Left (row 2, col 1) → Bottom-Left (row 3, col 1). Continuing counter-clockwise along the border, which cell is next?",
            listOf("Dưới - Giữa (hàng 3, cột 2)", "Ô chính giữa (hàng 2, cột 2)", "Trên - Giữa (hàng 1, cột 2)", "Góc trên bên phải"),
            listOf("Bottom-Center (row 3, col 2)", "Center (row 2, col 2)", "Top-Center (row 1, col 2)", "Top-Right corner"),
            0,
            "Đi ngược chiều kim đồng hồ dọc viền ngoài từ cột trái xuống góc dưới-trái, ô liền kề bên phải là Dưới - Giữa (hàng 3, cột 2).",
            "Moving counter-clockwise along the perimeter past Bottom-Left leads immediately to Bottom-Center (row 3, col 2).",
            visualSpec = "GRID_DOT_MOVE:0,3,6"
        ),
        q(
            119, "MEDIUM",
            "Quan sát vòng tròn chia 12 phần bằng nhau (như mặt đồng hồ): 2/12 → 5/12 → 8/12 → \"?\". Bước tiếp theo tô mấy phần?",
            "Observe the 12-slice fraction wheels: 2/12 → 5/12 → 8/12 → \"?\". How many slices are shaded next?",
            listOf("9/12", "10/12", "11/12", "12/12"),
            listOf("9/12", "10/12", "11/12", "12/12"),
            2,
            "Mỗi bước tăng thêm +3/12: 2 → 5 → 8 → 11 phần (11/12).",
            "Each step adds +3/12: 2 → 5 → 8 → 11/12.",
            visualSpec = "FRACTION_WHEEL:2/12,5/12,8/12"
        ),
        q(
            120, "MEDIUM",
            "Dãy đa giác đều tăng số cạnh theo cấp số cộng +2: 4 cạnh (Vuông) → 6 cạnh (Lục giác) → 8 cạnh (Bát giác) → \"?\". Hình tiếp theo có bao nhiêu cạnh?",
            "Regular polygons increase by +2 sides: 4 (Square) → 6 (Hexagon) → 8 (Octagon) → \"?\". How many sides next?",
            listOf("9 cạnh", "10 cạnh (Thập giác)", "12 cạnh", "16 cạnh"),
            listOf("9 sides", "10 sides (Decagon)", "12 sides", "16 sides"),
            1,
            "Số cạnh tăng +2 mỗi bước: 4 → 6 → 8 → 10 cạnh (Thập giác đều).",
            "Side count adds +2 per frame: 4 → 6 → 8 → 10 sides (Decagon).",
            visualSpec = "SEQ_POLYGONS:4,6,8"
        ),
        q(
            121, "MEDIUM",
            "Nếu bạn đứng quay mặt về hướng Bắc, sau đó quay 90° sang phải, rồi quay 180°, cuối cùng quay 90° sang trái. Bạn đang quay mặt về hướng nào?",
            "You face North, turn 90° right, then 180°, and finally 90° left. Which direction are you facing now?",
            listOf("Hướng Bắc", "Hướng Nam", "Hướng Đông", "Hướng Tây"),
            listOf("North", "South", "East", "West"),
            1,
            "Bắc (0°) + 90° (Đông) + 180° (Tây, 270°) − 90° (Nam, 180°). Tổng góc quay = 90 + 180 − 90 = 180° → Hướng Nam.",
            "Net rotation: +90° + 180° − 90° = +180° from North → facing South."
        ),
        q(
            122, "HARD",
            "Mũi tên quay +135° theo chiều kim đồng hồ sau mỗi bước: 0° → 135° → 270° → \"?\". Vị trí thứ tư là góc nào?",
            "The arrow rotates +135° clockwise each step: 0° → 135° → 270° → \"?\". What is the 4th angle?",
            listOf("Đông Bắc (45°)", "Đông (90°)", "Đông Nam (135°)", "Bắc (0°)"),
            listOf("Northeast (45°)", "East (90°)", "Southeast (135°)", "North (0°)"),
            0,
            "270° + 135° = 405°; trừ đi 360° ta được 45° (hướng Đông Bắc).",
            "270° + 135° = 405° ≡ 45° (Northeast).",
            visualSpec = "SEQ_ROTATE:0,135,270"
        ),
        q(
            123, "HARD",
            "Quan sát 3 đồng hồ bên dưới: 10:15 → 11:00 → 11:45 → \"?\". Chiếc đồng hồ thứ tư chỉ mấy giờ?",
            "Observe the 3 clocks: 10:15 → 11:00 → 11:45 → \"?\". What time is shown on the 4th clock?",
            listOf("12:15", "12:30", "12:45", "1:00"),
            listOf("12:15", "12:30", "12:45", "1:00"),
            1,
            "Mỗi bước tăng đúng 45 phút: 10:15 → 11:00 → 11:45 → 12:30.",
            "Each step advances by 45 minutes: 10:15 → 11:00 → 11:45 → 12:30.",
            visualSpec = "CLOCK_ANGLES:10:15,11:00,11:45"
        ),
        q(
            124, "HARD",
            "Trong lưới khối lập phương bên dưới, khi gấp thành hình 3D, mặt số 3 đối diện với mặt số mấy?",
            "In the unfolded cube net below, when folded into 3D, which face is opposite face 3?",
            listOf("Mặt số 1", "Mặt số 2", "Mặt số 5", "Mặt số 6"),
            listOf("Face 1", "Face 2", "Face 5", "Face 6"),
            3,
            "Khi lấy mặt 3 làm đáy: mặt 1, 2, 4, 5 tạo thành 4 mặt xung quanh, còn mặt 6 gập thành nắp trên đối diện trực tiếp với mặt 3.",
            "With face 3 as the base, faces 1, 2, 4, 5 form the four walls and face 6 folds over as the top opposite face 3.",
            visualSpec = "CUBE_NET:STANDARD"
        ),
        q(
            125, "HARD",
            "Góc nhỏ giữa kim giờ và kim phút lúc đúng 3 giờ 30 phút là bao nhiêu độ?",
            "What is the smaller angle between the hour and minute hands at exactly 3:30?",
            listOf("60°", "75°", "80°", "90°"),
            listOf("60°", "75°", "80°", "90°"),
            1,
            "Lúc 3:30, kim phút ở số 6 (180°), kim giờ ở chính giữa số 3 và số 4 (3,5 × 30° = 105°). Góc giữa hai kim = 180° − 105° = 75°.",
            "At 3:30, minute hand = 180°, hour hand = 3.5 × 30° = 105°. Angle = 180° − 105° = 75°."
        ),
        q(
            126, "HARD",
            "Quan sát vòng tròn 8 phần giảm dần vùng tô màu: 7/8 → 5/8 → 3/8 → \"?\". Hình tiếp theo còn tô bao nhiêu phần?",
            "Observe the 8-slice wheels decreasing in shaded area: 7/8 → 5/8 → 3/8 → \"?\". What fraction remains next?",
            listOf("0/8", "1/8", "2/8", "4/8"),
            listOf("0/8", "1/8", "2/8", "4/8"),
            1,
            "Mỗi bước giảm đi 2/8: 7/8 → 5/8 → 3/8 → 1/8.",
            "Each step subtracts 2/8: 7/8 → 5/8 → 3/8 → 1/8.",
            visualSpec = "FRACTION_WHEEL:7/8,5/8,3/8"
        ),
        q(
            127, "HARD",
            "Nếu gấp đôi một tờ giấy hình vuông 3 lần liên tiếp rồi cắt bỏ một lỗ tròn nhỏ ở chính giữa phần giấy đã gấp, khi mở tờ giấy ra hoàn toàn sẽ có bao nhiêu lỗ tròn?",
            "A square sheet of paper is folded in half 3 times, and a single hole is punched through the center of the folded packet. How many holes appear when completely unfolded?",
            listOf("3 lỗ", "4 lỗ", "6 lỗ", "8 lỗ"),
            listOf("3 holes", "4 holes", "6 holes", "8 holes"),
            3,
            "Mỗi lần gấp đôi làm số lớp giấy tăng gấp đôi: 2³ = 8 lớp giấy, nên 1 lần bấm lỗ xuyên qua sẽ tạo ra 8 lỗ tròn đối xứng.",
            "Three halving folds create 2³ = 8 stacked layers, so punching once produces 8 symmetrical holes."
        ),
        q(
            128, "EXPERT",
            "Một khối lập phương lớn 4×4×4 được sơn kín 6 mặt ngoài rồi cắt thành 64 khối nhỏ 1×1×1. Có bao nhiêu khối nhỏ KHÔNG bị sơn mặt nào (nằm hoàn toàn bên trong)?",
            "A 4×4×4 cube is painted on all 6 outer faces and cut into 64 unit cubes. How many unit cubes have ZERO painted faces?",
            listOf("4 khối", "8 khối", "12 khối", "16 khối"),
            listOf("4 cubes", "8 cubes", "12 cubes", "16 cubes"),
            1,
            "Phần lõi bên trong không chạm mặt ngoài tạo thành khối lập phương nhỏ kích thước (4−2)³ = 2³ = 8 khối.",
            "The unpainted interior core forms a (4−2)³ = 2³ = 8 unit cube block."
        ),
        q(
            129, "EXPERT",
            "Cũng với khối lập phương 4×4×4 sơn kín 6 mặt ngoài và cắt thành 64 khối nhỏ, có bao nhiêu khối nhỏ được sơn ĐÚNG 1 mặt?",
            "For the same painted 4×4×4 cube cut into 64 unit cubes, how many unit cubes have EXACTLY 1 painted face?",
            listOf("16 khối", "24 khối", "32 khối", "36 khối"),
            listOf("16 cubes", "24 cubes", "32 cubes", "36 cubes"),
            1,
            "Trên mỗi mặt 4×4, phần trung tâm không chạm cạnh gồm (4−2)² = 4 khối. Nhân với 6 mặt = 6 × 4 = 24 khối.",
            "Each of the 6 faces has a (4−2)² = 4 inner-face squares → 6 × 4 = 24 unit cubes."
        ),
        q(
            130, "EXPERT",
            "Một hình lập phương đặt trên bàn với mặt trên là số 6 và mặt trước là số 2 (quy ước xúc xắc chuẩn: tổng 2 mặt đối diện bằng 7). Lăn xúc xắc 1 bước về phía trước (về phía bạn). Mặt trên mới là số mấy?",
            "A standard die (opposite faces sum to 7) rests with 6 on top and 2 facing you. Roll it 1 step forward toward you. Which number is now on top?",
            listOf("Số 1", "Số 2", "Số 5", "Số 6"),
            listOf("1", "2", "5", "6"),
            2,
            "Khi lăn về phía trước: mặt trên (6) chuyển ra mặt trước, còn mặt sau sẽ lăn lên làm mặt trên mới. Vì mặt trước ban đầu là 2 nên mặt sau là 7 − 2 = 5 → mặt trên mới là số 5!",
            "Rolling forward brings the back face onto the top. Opposite of front (2) is 7 − 2 = 5, so 5 lands on top."
        ),
        q(
            131, "EXPERT",
            "Tổng số đo các góc trong của một đa giác lồi 8 cạnh (bát giác) bằng bao nhiêu độ?",
            "What is the sum of all interior angles of a convex 8-sided polygon (octagon)?",
            listOf("720°", "900°", "1080°", "1260°"),
            listOf("720°", "900°", "1080°", "1260°"),
            2,
            "Công thức tổng góc trong đa giác n cạnh là (n − 2) × 180° = (8 − 2) × 180° = 6 × 180° = 1080°.",
            "Sum of interior angles = (n − 2) × 180° = 6 × 180° = 1080°."
        )
    )
}
