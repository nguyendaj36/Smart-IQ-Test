package com.example.data.local

object QuestionBankSeedLogical {

    private fun q(
        id: Int,
        difficulty: String,
        promptVi: String,
        promptEn: String,
        optionsVi: List<String>,
        optionsEn: List<String>,
        correctIndex: Int,
        explanationVi: String,
        explanationEn: String
    ) = QuestionEntity(
        id = id,
        topic = "LOGICAL",
        difficulty = difficulty,
        promptVi = promptVi,
        promptEn = promptEn,
        visualSpec = null,
        optionsVi = optionsVi.joinToString("||"),
        optionsEn = optionsEn.joinToString("||"),
        correctIndex = correctIndex,
        explanationVi = explanationVi,
        explanationEn = explanationEn,
        timeTargetSec = 45
    )

    fun questions(): List<QuestionEntity> = listOf(
        q(
            61, "EASY",
            "Mọi loài chim đều có lông vũ. Chim cánh cụt là một loài chim. Kết luận nào đúng?",
            "All birds have feathers. Penguins are birds. Which conclusion is valid?",
            listOf("Chim cánh cụt có lông vũ", "Chim cánh cụt biết bay", "Mọi động vật có lông vũ là cánh cụt", "Chim cánh cụt không phải chim"),
            listOf("Penguins have feathers", "Penguins can fly", "All feathered animals are penguins", "Penguins are not birds"),
            0,
            "Theo suy luận diễn dịch: Mọi A đều có B; x là A → x có B (chim cánh cụt có lông vũ).",
            "Deductive syllogism: All A have B; x is A → x has B (penguins have feathers)."
        ),
        q(
            62, "EASY",
            "Không có loài cá nào biết leo cây. Cá hồi là một loài cá. Kết luận nào chắc chắn đúng?",
            "No fish can climb trees. Salmon is a fish. What must be true?",
            listOf("Cá hồi không biết leo cây", "Một số cá hồi leo được cây", "Chỉ có cá hồi sống dưới nước", "Mọi loài không leo cây đều là cá"),
            listOf("Salmon cannot climb trees", "Some salmon climb trees", "Only salmon live in water", "All non-climbers are fish"),
            0,
            "Nếu tập hợp cá hoàn toàn tách rời tập hợp biết leo cây, thì cá hồi (thuộc tập cá) chắc chắn không biết leo cây.",
            "Since fish and tree-climbers are disjoint sets, salmon (a fish) cannot climb trees."
        ),
        q(
            63, "EASY",
            "Nam lớn tuổi hơn Lan. Lan lớn tuổi hơn Huy. Ai là người trẻ tuổi nhất?",
            "Nam is older than Lan. Lan is older than Huy. Who is the youngest?",
            listOf("Nam", "Lan", "Huy", "Không xác định được"),
            listOf("Nam", "Lan", "Huy", "Cannot be determined"),
            2,
            "Quan hệ bắc cầu: Nam > Lan > Huy. Vậy Huy là người trẻ tuổi nhất.",
            "Transitive ordering: Nam > Lan > Huy. Therefore Huy is the youngest."
        ),
        q(
            64, "EASY",
            "Nếu đèn giao thông màu đỏ thì xe phải dừng lại. Xe đang chạy qua ngã tư đúng luật. Điều nào đúng?",
            "If the traffic light is red, cars must stop. A car legally drives through the intersection. What follows?",
            listOf("Đèn giao thông không phải màu đỏ", "Đèn giao thông chắc chắn màu xanh", "Đèn giao thông bị hỏng", "Xe đang chạy ngược chiều"),
            listOf("The light is not red", "The light must be green", "The light is broken", "The car is reversing"),
            0,
            "Theo Modus Tollens: xe không dừng đúng luật suy ra đèn không phải màu đỏ (có thể là xanh hoặc vàng nhấp nháy).",
            "By Modus Tollens: not stopping legally implies the light is not red (it could be green or flashing yellow)."
        ),
        q(
            65, "EASY",
            "Tất cả quả táo trong giỏ đều màu đỏ. Lan lấy ra một quả màu xanh từ một chiếc giỏ khác. Kết luận nào đúng?",
            "All apples in Basket A are red. Lan pulls a green fruit from Basket B. Which conclusion holds?",
            listOf("Quả đó không nằm trong giỏ A", "Không có quả táo nào màu xanh", "Giỏ B chỉ chứa táo", "Lan đã lấy nhầm táo đỏ"),
            listOf("That fruit is not from Basket A", "No apples are green", "Basket B only has apples", "Lan actually took a red apple"),
            0,
            "Vì mọi quả táo trong giỏ A đều đỏ nên quả xanh chắc chắn không thuộc nhóm táo đỏ của giỏ A.",
            "Since Basket A only contains red apples, a green fruit cannot come from Basket A."
        ),
        q(
            66, "EASY",
            "Hôm nay là thứ Hai hoặc thứ Ba. Hôm nay không phải thứ Hai. Vậy hôm nay là thứ mấy?",
            "Today is either Monday or Tuesday. Today is not Monday. What day is today?",
            listOf("Thứ Hai", "Thứ Ba", "Thứ Tư", "Chủ Nhật"),
            listOf("Monday", "Tuesday", "Wednesday", "Sunday"),
            1,
            "Theo quy tắc loại trừ tuyển (Disjunctive Syllogism): (A ∨ B) và ¬A suy ra chắc chắn B (Thứ Ba).",
            "By Disjunctive Syllogism: (A ∨ B) and ¬A strictly yields B (Tuesday)."
        ),
        q(
            67, "MEDIUM",
            "Chỉ những thành viên có thẻ VIP mới được vào phòng chờ. Minh đang ngồi trong phòng chờ. Điều nào chắc chắn đúng?",
            "Only VIP cardholders may enter the lounge. Minh is inside the lounge. What must be true?",
            listOf("Minh có thẻ VIP", "Mọi người có thẻ VIP đều đang ở phòng chờ", "Minh là quản lý phòng chờ", "Không ai ngoài Minh có thẻ VIP"),
            listOf("Minh holds a VIP card", "All VIP cardholders are in the lounge", "Minh manages the lounge", "Only Minh has a VIP card"),
            0,
            "\"Chỉ A mới được B\" nghĩa là B → A. Minh ở phòng chờ (B) nên chắc chắn Minh có thẻ VIP (A).",
            "\"Only A can B\" translates to B → A. Since Minh is in the lounge (B), Minh must hold a VIP card (A)."
        ),
        q(
            68, "MEDIUM",
            "Phủ định logic của mệnh đề \"Tất cả sinh viên lớp này đều đỗ kỳ thi\" là gì?",
            "What is the exact logical negation of \"All students in this class passed the exam\"?",
            listOf("Không có sinh viên nào đỗ kỳ thi", "Có ít nhất một sinh viên không đỗ kỳ thi", "Đa số sinh viên không đỗ kỳ thi", "Chỉ có một sinh viên đỗ kỳ thi"),
            listOf("No students passed the exam", "At least one student did not pass the exam", "Most students failed the exam", "Only one student passed"),
            1,
            "Phủ định của lượng từ phổ quát ∀x P(x) là ∃x ¬P(x): chỉ cần tồn tại ít nhất một sinh viên không đỗ.",
            "The negation of ∀x P(x) is ∃x ¬P(x): at least one student did not pass."
        ),
        q(
            69, "MEDIUM",
            "Nếu tôi học bài thì tôi đạt điểm cao. Nếu tôi đạt điểm cao thì tôi được thưởng. Mệnh đề nào chắc chắn đúng?",
            "If I study, I get high grades. If I get high grades, I receive a reward. Which statement must be true?",
            listOf("Nếu tôi học bài thì tôi được thưởng", "Nếu tôi được thưởng thì tôi đã học bài", "Nếu tôi không học bài thì tôi không được thưởng", "Tôi chắc chắn đang được thưởng"),
            listOf("If I study, I receive a reward", "If I receive a reward, I studied", "If I don't study, I get no reward", "I am definitely rewarded"),
            0,
            "Theo tính bắc cầu của phép kéo theo (Hypothetical Syllogism): (A → B) và (B → C) suy ra (A → C).",
            "By Hypothetical Syllogism: (A → B) and (B → C) logically implies (A → C)."
        ),
        q(
            70, "MEDIUM",
            "Mệnh đề nào tương đương với: \"Nếu trời lạnh thì tôi mặc áo khoác\"?",
            "Which statement is logically equivalent to: \"If it is cold, I wear a jacket\"?",
            listOf("Nếu tôi mặc áo khoác thì trời lạnh", "Nếu tôi không mặc áo khoác thì trời không lạnh", "Nếu trời không lạnh thì tôi không mặc áo khoác", "Trời lạnh và tôi mặc áo khoác"),
            listOf("If I wear a jacket, it is cold", "If I do not wear a jacket, it is not cold", "If it is not cold, I do not wear a jacket", "It is cold and I wear a jacket"),
            1,
            "Một mệnh đề kéo theo (P → Q) luôn tương đương logic với mệnh đề phản đảo của nó (¬Q → ¬P).",
            "An implication (P → Q) is always logically equivalent to its contrapositive (¬Q → ¬P)."
        ),
        q(
            71, "MEDIUM",
            "Một số bác sĩ thích chơi cờ vua. Mọi người thích chơi cờ vua đều kiên nhẫn. Kết luận nào chắc chắn đúng?",
            "Some doctors enjoy chess. Everyone who enjoys chess is patient. Which statement must follow?",
            listOf("Một số bác sĩ là người kiên nhẫn", "Tất cả bác sĩ đều kiên nhẫn", "Mọi người kiên nhẫn đều là bác sĩ", "Không có bác sĩ nào nóng vội"),
            listOf("Some doctors are patient", "All doctors are patient", "All patient people are doctors", "No doctor is impatient"),
            0,
            "Nhóm giao giữa \"bác sĩ\" và \"thích cờ vua\" khác rỗng, và nhóm này nằm trọn trong tập \"kiên nhẫn\" → có một số bác sĩ kiên nhẫn.",
            "The non-empty overlap of doctors who enjoy chess lies entirely inside the set of patient people."
        ),
        q(
            72, "MEDIUM",
            "Phát biểu nào tương đương logic với: \"Không phải (An đi học HOẶC Bình đi học)\"?",
            "Which statement is equivalent to: \"It is false that (An goes to school OR Binh goes to school)\"?",
            listOf("An không đi học và Bình không đi học", "Hoặc An không đi học hoặc Bình không đi học", "An đi học còn Bình nghỉ", "Cả hai đều đi học"),
            listOf("Neither An nor Binh goes to school", "Either An or Binh skips school", "An goes while Binh stays", "Both go to school"),
            0,
            "Theo định luật De Morgan: ¬(A ∨ B) ≡ (¬A ∧ ¬B), nghĩa là cả hai người đều không đi học.",
            "By De Morgan's Law: ¬(A ∨ B) ≡ (¬A ∧ ¬B), so neither attends school."
        ),
        q(
            73, "MEDIUM",
            "Trong một nhóm 4 bạn: chỉ khi Trời nắng thì Mai mới đi bơi. Hôm nay Mai đi bơi. Điều nào chắc chắn đúng?",
            "Mai swims ONLY IF it is sunny. Today Mai is swimming. What must be true?",
            listOf("Hôm nay trời nắng", "Hôm nay trời mưa", "Mọi ngày nắng Mai đều đi bơi", "Không xác định được thời tiết"),
            listOf("It is sunny today", "It is raining today", "Mai swims every sunny day", "Weather cannot be determined"),
            0,
            "\"P chỉ khi Q\" tương đương P → Q. Vì Mai đi bơi (P đúng) nên chắc chắn trời nắng (Q đúng).",
            "\"P only if Q\" means P → Q. Since Mai is swimming (P), it must be sunny (Q)."
        ),
        q(
            74, "HARD",
            "Ba người bạn A, B, C mặc áo Đỏ, Xanh, Vàng (mỗi người 1 màu). Biết: A không mặc Đỏ; B mặc Xanh hoặc Vàng; C không mặc Xanh và không mặc Vàng. Ai mặc áo Xanh?",
            "A, B, and C wear Red, Blue, and Yellow (distinct). A is not in Red; B wears Blue or Yellow; C wears neither Blue nor Yellow. Who wears Blue?",
            listOf("A", "B", "C", "Chưa đủ dữ kiện để kết luận"),
            listOf("A", "B", "C", "Insufficient data to decide"),
            3,
            "C không mặc Xanh và Vàng → C chắc chắn mặc Đỏ. Còn lại Xanh và Vàng cho A và B, nhưng cả A và B đều có thể mặc Xanh hoặc Vàng → chưa đủ dữ kiện!",
            "C must wear Red. Both A and B can validly wear either Blue or Yellow under the clues, so it cannot be uniquely determined."
        ),
        q(
            75, "HARD",
            "Nếu máy chủ A bật thì máy chủ B tắt. Nếu máy chủ B tắt thì đèn báo sáng. Hiện tại đèn báo ĐANG TẮT. Kết luận nào đúng?",
            "If Server A is ON, Server B is OFF. If Server B is OFF, the indicator lamp is LIT. Currently the lamp is OFF. What is true?",
            listOf("Máy chủ A đang tắt và máy chủ B đang bật", "Máy chủ A đang bật và máy chủ B đang bật", "Cả hai máy chủ đều tắt", "Máy chủ A đang bật còn B tắt"),
            listOf("Server A is OFF and Server B is ON", "Server A is ON and Server B is ON", "Both servers are OFF", "Server A is ON and B is OFF"),
            0,
            "Đèn tắt → máy chủ B KHÔNG tắt (tức B đang bật) → máy chủ A KHÔNG bật (tức A đang tắt).",
            "Lamp OFF → Server B is not OFF (so B is ON) → Server A is not ON (so A is OFF)."
        ),
        q(
            76, "HARD",
            "Có 3 chiếc tủ chứa Trà, Cà phê và Hỗn hợp (Trà + Cà phê), nhưng TẤT CẢ nhãn dán bên ngoài đều bị dán SAI. Bạn được mở 1 tủ và lấy ra đúng 1 gói để biết chính xác nội dung cả 3 tủ. Bạn nên mở tủ có nhãn nào?",
            "Three jars contain Tea, Coffee, and Mixed, but ALL labels are WRONG. You may draw 1 item from 1 jar to identify all three. Which labeled jar should you pick from?",
            listOf("Tủ dán nhãn \"Trà\"", "Tủ dán nhãn \"Cà phê\"", "Tủ dán nhãn \"Hỗn hợp\"", "Mở tủ nào cũng được"),
            listOf("Jar labeled \"Tea\"", "Jar labeled \"Coffee\"", "Jar labeled \"Mixed\"", "Any jar works"),
            2,
            "Vì tủ \"Hỗn hợp\" bị dán sai nên bên trong chắc chắn thuần Trà hoặc thuần Cà phê. Giả sử rút ra Trà → tủ đó là Trà; tủ nhãn \"Cà phê\" không thể là Cà phê và không thể là Trà → là Hỗn hợp; tủ còn lại là Cà phê!",
            "Since \"Mixed\" is mislabeled, it holds pure Tea or pure Coffee. Drawing one item identifies it immediately and forces the remaining two jars uniquely."
        ),
        q(
            77, "HARD",
            "Trong một lớp học, không có học sinh nào thích cả Bóng đá và Bóng rổ. Một số học sinh thích Bóng đá và thích Bơi. Kết luận nào chắc chắn đúng?",
            "In a class, no student likes both Football and Basketball. Some students like both Football and Swimming. Which conclusion is valid?",
            listOf("Một số học sinh thích Bơi nhưng không thích Bóng rổ", "Không ai thích cả Bơi và Bóng rổ", "Mọi học sinh thích Bơi đều thích Bóng đá", "Đa số lớp thích Bóng rổ"),
            listOf("Some swimmers do not like Basketball", "Nobody likes both Swimming and Basketball", "All swimmers like Football", "Most students like Basketball"),
            0,
            "Những bạn thích cả Bóng đá và Bơi chắc chắn không thích Bóng rổ (vì Bóng đá và Bóng rổ loại trừ nhau) → tồn tại người thích Bơi mà không thích Bóng rổ.",
            "The students who like Football and Swimming cannot like Basketball, proving some swimmers do not like Basketball."
        ),
        q(
            78, "HARD",
            "Bốn người phát biểu về việc ai làm vỡ bình hoa:\n• An: \"Bình làm vỡ.\"\n• Bình: \"Dũng làm vỡ.\"\n• Chi: \"Tôi không làm vỡ.\"\n• Dũng: \"Bình nói dối.\"\nBiết chỉ có ĐÚNG 1 người nói thật. Ai làm vỡ bình hoa?",
            "Four suspects say:\n• An: \"Binh broke it.\"\n• Binh: \"Dung broke it.\"\n• Chi: \"I didn't break it.\"\n• Dung: \"Binh is lying.\"\nExactly ONE person tells the truth. Who broke the vase?",
            listOf("An", "Bình", "Chi", "Dũng"),
            listOf("An", "Binh", "Chi", "Dung"),
            2,
            "Bình và Dũng mâu thuẫn nhau nên 1 trong 2 người nói thật → An và Chi chắc chắn nói dối. Vì Chi nói \"Tôi không làm vỡ\" là dối, nên CHÍNH CHI là người làm vỡ!",
            "Binh and Dung contradict each other, so the sole truth-teller is one of them. Thus Chi is lying when saying \"I didn't break it\" → Chi broke it!"
        ),
        q(
            79, "HARD",
            "Nếu P đúng thì Q sai. Nếu R đúng thì Q đúng. Hiện tại P và R có thể cùng đúng không?",
            "If P is true, Q is false. If R is true, Q is true. Can P and R both be true simultaneously?",
            listOf("Không bao giờ", "Có, nếu Q cũng đúng", "Có, nếu Q sai", "Luôn luôn cùng đúng"),
            listOf("Never", "Yes, if Q is true", "Yes, if Q is false", "Always together"),
            0,
            "Nếu P và R cùng đúng thì Q vừa phải sai (từ P) vừa phải đúng (từ R), gây mâu thuẫn logic. Vậy P và R không bao giờ cùng đúng.",
            "If both P and R were true, Q would have to be both false and true — a contradiction. Thus they can never both be true."
        ),
        q(
            80, "EXPERT",
            "Trên đảo Hiệp sĩ (luôn nói thật) và Kẻ nói dối (luôn nói dối), bạn gặp A và B. A nói: \"Cả hai chúng tôi đều là Kẻ nói dối.\" A và B thuộc nhóm nào?",
            "On the Knights (truth) & Knaves (lies) island, A says: \"Both of us are Knaves.\" What are A and B?",
            listOf("A là Kẻ nói dối, B là Hiệp sĩ", "A là Hiệp sĩ, B là Kẻ nói dối", "Cả hai đều là Kẻ nói dối", "Cả hai đều là Hiệp sĩ"),
            listOf("A is a Knave, B is a Knight", "A is a Knight, B is a Knave", "Both are Knaves", "Both are Knights"),
            0,
            "Hiệp sĩ không thể tự nhận mình nói dối → A là Kẻ nói dối. Vì lời A nói dối nên \"cả hai là kẻ nói dối\" là sai → B phải là Hiệp sĩ!",
            "A Knight could never claim to be a Knave, so A is a Knave. Since A lied about both being Knaves, B must be a Knight."
        ),
        q(
            81, "EXPERT",
            "Trên đảo Hiệp sĩ và Kẻ nói dối, A nói: \"Nếu tôi là Hiệp sĩ thì B cũng là Hiệp sĩ.\" Kết luận chắc chắn nhất là gì?",
            "On the Knights & Knaves island, A says: \"If I am a Knight, then B is also a Knight.\" What must be true?",
            listOf("A là Hiệp sĩ và B là Hiệp sĩ", "A là Kẻ nói dối và B là Hiệp sĩ", "Chỉ chắc chắn B là Hiệp sĩ", "Cả hai là Kẻ nói dối"),
            listOf("Both A and B are Knights", "A is a Knave, B is a Knight", "Only B is guaranteed a Knight", "Both are Knaves"),
            0,
            "Giả sử A là Kẻ nói dối → mệnh đề kéo theo \"Nếu A là Hiệp sĩ thì...\" có tiền đề sai nên tự động ĐÚNG (mâu thuẫn vì Kẻ nói dối không nói câu đúng!). Vậy A phải là Hiệp sĩ, và câu nói đúng suy ra B cũng là Hiệp sĩ!",
            "If A were a Knave, the conditional \"If A is a Knight...\" would be vacuously true (impossible for a Knave!). Hence A is a Knight, forcing B to be a Knight too."
        ),
        q(
            82, "EXPERT",
            "Có 3 công tắc ngoài phòng kín nối với 3 bóng đèn sợi đốt bên trong. Bạn chỉ được vào phòng ĐÚNG 1 lần. Làm sao xác định chính xác công tắc nào ứng với bóng đèn nào?",
            "Three switches outside a closed room control 3 incandescent bulbs inside. You may enter ONCE. How can you match every switch to its bulb?",
            listOf("Bật công tắc 1 vài phút rồi tắt, bật công tắc 2 rồi vào phòng kiểm tra ánh sáng và độ ấm bóng", "Bật cả 3 công tắc cùng lúc rồi vào phòng", "Bật công tắc 1 và 2 rồi vào phòng", "Không thể xác định chỉ với 1 lần vào phòng"),
            listOf("Turn #1 on for minutes then off, turn #2 on, enter and check light + warmth", "Flip all 3 switches on and enter", "Flip #1 and #2 on and enter", "Impossible in a single visit"),
            0,
            "Khi vào phòng: bóng đang sáng → công tắc 2; bóng tắt nhưng sờ thấy ấm → công tắc 1; bóng tắt và nguội lạnh → công tắc 3.",
            "Inside: lit bulb = switch #2; off but warm bulb = switch #1; off and cold bulb = switch #3."
        ),
        q(
            83, "EXPERT",
            "Mệnh đề: \"Mọi số nguyên tố lớn hơn 2 đều là số lẻ.\" Biết số nguyên dương k là số chẵn và k > 2. Kết luận nào đúng?",
            "Statement: \"Every prime number greater than 2 is odd.\" Given positive integer k is even and k > 2, what follows?",
            listOf("k không phải số nguyên tố", "k là số nguyên tố", "k chia hết cho 3", "k = 4"),
            listOf("k is not a prime number", "k is a prime number", "k is divisible by 3", "k = 4"),
            0,
            "Phản đảo trực tiếp: k > 2 và k không lẻ (chẵn) → k chắc chắn là hợp số (không phải số nguyên tố).",
            "By contrapositive: since k > 2 and k is not odd, k cannot be prime."
        ),
        q(
            84, "EXPERT",
            "Trong một giải cờ vua, điều kiện vào chung kết là: \"Thắng trận bán kết VÀ không vi phạm thời gian\". Hùng KHÔNG vào chung kết dù KHÔNG vi phạm thời gian. Điều nào chắc chắn đúng?",
            "Final qualification requires: \"Win the semifinal AND commit no time violation.\" Hung did NOT qualify despite having NO time violation. What must be true?",
            listOf("Hùng đã không thắng trận bán kết", "Hùng bỏ cuộc trước bán kết", "Đối thủ của Hùng bị loại", "Hùng thắng nhưng bị trừ điểm"),
            listOf("Hung did not win the semifinal", "Hung forfeited early", "Hung's opponent was disqualified", "Hung won with a penalty"),
            0,
            "Vì điều kiện đủ (A ∧ B) không đạt trong khi B đúng, bắt buộc A phải sai: Hùng không thắng trận bán kết.",
            "Since (A ∧ B) is false while B is true, A must be false: Hung did not win the semifinal."
        )
    )
}
