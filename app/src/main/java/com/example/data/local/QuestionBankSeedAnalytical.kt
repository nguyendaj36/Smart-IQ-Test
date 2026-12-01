package com.example.data.local

object QuestionBankSeedAnalytical {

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
        topic = "ANALYTICAL",
        difficulty = difficulty,
        promptVi = promptVi,
        promptEn = promptEn,
        visualSpec = null,
        optionsVi = optionsVi.joinToString("||"),
        optionsEn = optionsEn.joinToString("||"),
        correctIndex = correctIndex,
        explanationVi = explanationVi,
        explanationEn = explanationEn,
        timeTargetSec = 55
    )

    fun questions(): List<QuestionEntity> = listOf(
        q(
            178, "EASY",
            "Nếu hôm nay là thứ Tư, thì 10 ngày nữa sẽ là thứ mấy?",
            "If today is Wednesday, what day of the week will it be 10 days from now?",
            listOf("Thứ Sáu", "Thứ Bảy", "Chủ Nhật", "Thứ Hai"),
            listOf("Friday", "Saturday", "Sunday", "Monday"),
            1,
            "10 ngày = 1 tuần (7 ngày) + 3 ngày dư. Thứ Tư + 3 ngày = Thứ Bảy.",
            "10 days = 1 week + 3 remainder days. Wednesday + 3 days = Saturday."
        ),
        q(
            179, "EASY",
            "Một gia đình có 4 người con gái, mỗi người con gái đều có đúng 1 anh trai. Tổng cộng gia đình đó có bao nhiêu người con?",
            "A family has 4 daughters, and each daughter has exactly 1 brother. How many children are in the family?",
            listOf("5 người con", "6 người con", "8 người con", "9 người con"),
            listOf("5 children", "6 children", "8 children", "9 children"),
            0,
            "Cả 4 cô con gái đều dùng chung 1 người anh trai duy nhất → 4 + 1 = 5 người con.",
            "All 4 daughters share the same 1 brother → 4 + 1 = 5 children."
        ),
        q(
            180, "EASY",
            "Khi tôi 10 tuổi, em tôi bằng một nửa tuổi tôi. Bây giờ tôi 30 tuổi. Em tôi bao nhiêu tuổi?",
            "When I was 10, my sibling was half my age. Now I am 30. How old is my sibling?",
            listOf("15 tuổi", "20 tuổi", "25 tuổi", "28 tuổi"),
            listOf("15 years old", "20 years old", "25 years old", "28 years old"),
            2,
            "Khi tôi 10 tuổi, em tôi 5 tuổi (kém tôi 5 tuổi). Hiệu số tuổi không đổi nên khi tôi 30 tuổi, em tôi 30 − 5 = 25 tuổi.",
            "The age difference stays constant at 5 years: 30 − 5 = 25 years old."
        ),
        q(
            181, "EASY",
            "Một sợi dây dài 24 mét. Nếu mỗi lần cắt mất 2 giây để chia sợi dây thành các đoạn bằng nhau dài 4 mét, tổng thời gian cắt là bao nhiêu giây?",
            "A 24-meter rope is cut into equal 4-meter pieces. If each cut takes 2 seconds, how many seconds are needed in total?",
            listOf("10 giây", "12 giây", "14 giây", "16 giây"),
            listOf("10 seconds", "12 seconds", "14 seconds", "16 seconds"),
            0,
            "24 ÷ 4 = 6 đoạn. Để tạo ra 6 đoạn chỉ cần 6 − 1 = 5 nhát cắt → 5 × 2 = 10 giây.",
            "24 ÷ 4 = 6 pieces, which requires only 5 cuts → 5 × 2 = 10 seconds."
        ),
        q(
            182, "EASY",
            "Trong một hàng dọc, An đứng thứ 7 tính từ đầu hàng và đứng thứ 9 tính từ cuối hàng. Hàng đó có tất cả bao nhiêu người?",
            "In a single line, An is 7th from the front and 9th from the back. How many people are in the line?",
            listOf("14 người", "15 người", "16 người", "17 người"),
            listOf("14 people", "15 people", "16 people", "17 people"),
            1,
            "An được tính 2 lần nên tổng số người = 7 + 9 − 1 = 15 người.",
            "Since An is counted twice, total people = 7 + 9 − 1 = 15."
        ),
        q(
            183, "EASY",
            "Một chiếc xe đi với vận tốc đều 60 km/h. Để đi hết quãng đường 45 km, xe cần bao nhiêu phút?",
            "A car travels at a constant 60 km/h. How many minutes does it take to travel 45 km?",
            listOf("35 phút", "40 phút", "45 phút", "50 phút"),
            listOf("35 minutes", "40 minutes", "45 minutes", "50 minutes"),
            2,
            "60 km/h nghĩa là đúng 1 km mỗi phút → 45 km mất đúng 45 phút.",
            "60 km/h equals exactly 1 km per minute → 45 km takes 45 minutes."
        ),
        q(
            184, "MEDIUM",
            "Một cửa hàng có 2 loại xe: xe đạp (2 bánh) và xe xích lô (3 bánh). Đếm được tất cả 10 xe và 24 bánh. Hỏi có bao nhiêu xe xích lô?",
            "A shop has bicycles (2 wheels) and tricycles (3 wheels). There are 10 vehicles and 24 wheels in total. How many tricycles are there?",
            listOf("3 chiếc", "4 chiếc", "5 chiếc", "6 chiếc"),
            listOf("3 tricycles", "4 tricycles", "5 tricycles", "6 tricycles"),
            1,
            "Giả sử cả 10 xe đều là xe đạp → 20 bánh. Số bánh dư ra là 24 − 20 = 4 bánh, mỗi xe xích lô hơn xe đạp 1 bánh → có 4 xe xích lô.",
            "If all 10 were bicycles, there would be 20 wheels. The 4 extra wheels correspond to 4 tricycles."
        ),
        q(
            185, "MEDIUM",
            "Vòi nước A chảy đầy bể trong 3 giờ. Vòi nước B chảy đầy bể đó trong 6 giờ. Nếu mở cả hai vòi cùng lúc thì sau bao lâu bể đầy?",
            "Pipe A fills a tank in 3 hours. Pipe B fills the same tank in 6 hours. Opened together, how long do they take to fill the tank?",
            listOf("1,5 giờ", "2 giờ", "2,5 giờ", "4,5 giờ"),
            listOf("1.5 hours", "2 hours", "2.5 hours", "4.5 hours"),
            1,
            "Trong 1 giờ, cả hai vòi chảy được 1/3 + 1/6 = 3/6 = 1/2 bể → mất đúng 2 giờ để đầy bể.",
            "Combined rate = 1/3 + 1/6 = 1/2 tank per hour → 2 hours to fill."
        ),
        q(
            186, "MEDIUM",
            "Một công ty có 60% nhân viên biết tiếng Anh, 50% biết tiếng Nhật và ai cũng biết ít nhất một trong hai thứ tiếng. Bao nhiêu phần trăm nhân viên biết CẢ hai thứ tiếng?",
            "In a company, 60% speak English, 50% speak Japanese, and everyone speaks at least one of the two. What percentage speak BOTH?",
            listOf("5%", "10%", "15%", "20%"),
            listOf("5%", "10%", "15%", "20%"),
            1,
            "Theo nguyên lý bù trừ: |A ∩ B| = |A| + |B| − |A ∪ B| = 60% + 50% − 100% = 10%.",
            "By Inclusion-Exclusion: 60% + 50% − 100% = 10% speak both languages."
        ),
        q(
            187, "MEDIUM",
            "Bác sĩ kê cho bạn 3 viên thuốc và dặn cứ cách 30 phút uống 1 viên. Từ lúc uống viên đầu tiên đến lúc uống xong viên cuối cùng mất bao nhiêu phút?",
            "A doctor prescribes 3 pills to be taken 30 minutes apart. How many minutes pass from taking the 1st pill to taking the 3rd pill?",
            listOf("30 phút", "60 phút", "90 phút", "120 phút"),
            listOf("30 minutes", "60 minutes", "90 minutes", "120 minutes"),
            1,
            "Viên 1 lúc 0 phút, viên 2 lúc 30 phút, viên 3 lúc 60 phút → tổng cộng chỉ 60 phút!",
            "Pill 1 at 0 min, Pill 2 at 30 min, Pill 3 at 60 min → 60 minutes total."
        ),
        q(
            188, "MEDIUM",
            "Có 16 đội bóng đá thi đấu loại trực tiếp (thua 1 trận bị loại ngay) để tìm ra 1 đội vô địch duy nhất. Cần tổ chức tất cả bao nhiêu trận đấu?",
            "16 teams enter a single-elimination knockout tournament to crown 1 champion. How many matches must be played in total?",
            listOf("14 trận", "15 trận", "16 trận", "31 trận"),
            listOf("14 matches", "15 matches", "16 matches", "31 matches"),
            1,
            "Mỗi trận đấu loại đúng 1 đội. Để còn lại 1 nhà vô địch cần loại 16 − 1 = 15 đội → đúng 15 trận đấu.",
            "Each match eliminates 1 team. Eliminating 15 of 16 teams requires exactly 15 matches."
        ),
        q(
            189, "MEDIUM",
            "Hiện tại tổng số tuổi của cha và con là 50 tuổi. Biết cha hơn con 26 tuổi. Hiện tại người con bao nhiêu tuổi?",
            "A father and child have a combined age of 50. The father is 26 years older than the child. How old is the child now?",
            listOf("10 tuổi", "12 tuổi", "14 tuổi", "16 tuổi"),
            listOf("10 years old", "12 years old", "14 years old", "16 years old"),
            1,
            "Tuổi con = (Tổng − Hiệu) ÷ 2 = (50 − 26) ÷ 2 = 24 ÷ 2 = 12 tuổi (cha 38 tuổi).",
            "Child's age = (50 − 26) / 2 = 12 years old (father is 38)."
        ),
        q(
            190, "MEDIUM",
            "Một người mua đồng hồ giá 700.000đ, bán đi được 800.000đ. Sau đó người này mua lại chính chiếc đồng hồ đó giá 900.000đ và bán ra giá 1.000.000đ. Tổng cộng người này lãi bao nhiêu?",
            "A trader buys a watch for $70, sells it for $80, buys it back for $90, and sells it again for $100. What is the total net profit?",
            listOf("100.000đ", "200.000đ", "300.000đ", "Hòa vốn"),
            listOf("$10", "$20", "$30", "$0 (break even)"),
            1,
            "Tổng chi: 700k + 900k = 1.600k. Tổng thu: 800k + 1.000k = 1.800k. Lãi ròng = 200.000đ (mỗi giao dịch lãi 100.000đ).",
            "Total spent = $70 + $90 = $160; total received = $80 + $100 = $180 → net profit = $20."
        ),
        q(
            191, "HARD",
            "Trong một hộp có 4 bi đỏ và 6 bi xanh. Lấy ngẫu nhiên 1 viên bi. Xác suất để lấy được viên bi màu đỏ là bao nhiêu?",
            "A box holds 4 red marbles and 6 blue marbles. If 1 marble is drawn at random, what is the probability it is red?",
            listOf("20%", "30%", "40%", "60%"),
            listOf("20%", "30%", "40%", "60%"),
            2,
            "Tổng số bi = 4 + 6 = 10 viên. Xác suất rút bi đỏ = 4/10 = 40%.",
            "Total marbles = 10; probability of red = 4/10 = 40%."
        ),
        q(
            192, "HARD",
            "Từ 4 chữ số khác nhau {1, 2, 3, 4}, có thể lập được bao nhiêu số có 3 chữ số ĐÔI MỘT KHÁC NHAU?",
            "Using the digits {1, 2, 3, 4} without repetition, how many distinct 3-digit numbers can be formed?",
            listOf("12 số", "18 số", "24 số", "64 số"),
            listOf("12 numbers", "18 numbers", "24 numbers", "64 numbers"),
            2,
            "Chỉnh hợp P(4, 3) = 4 × 3 × 2 = 24 số.",
            "Permutations P(4, 3) = 4 × 3 × 2 = 24 distinct numbers."
        ),
        q(
            193, "HARD",
            "Một đoàn tàu dài 200 mét chạy với vận tốc 20 m/s đi qua một cây cầu dài 400 mét. Tính từ lúc đầu tàu lên cầu đến lúc đuôi tàu rời khỏi cầu mất bao nhiêu giây?",
            "A 200-meter train moving at 20 m/s crosses a 400-meter bridge. How many seconds pass from when the front enters until the tail completely clears the bridge?",
            listOf("20 giây", "25 giây", "30 giây", "35 giây"),
            listOf("20 seconds", "25 seconds", "30 seconds", "35 seconds"),
            2,
            "Tổng quãng đường đầu tàu phải đi = chiều dài cầu + chiều dài tàu = 400 + 200 = 600 mét → Thời gian = 600 ÷ 20 = 30 giây.",
            "Total distance to clear = bridge + train = 400 + 200 = 600 m → 600 / 20 = 30 seconds."
        ),
        q(
            194, "HARD",
            "Một chiếc đồng hồ điện tử hiển thị giờ từ 00:00 đến 23:59. Trong một ngày, đồng hồ hiển thị đối xứng hoàn toàn (ví dụ 01:10, 12:21, 23:32) bao nhiêu lần?",
            "On a 24-hour digital clock (00:00 to 23:59), how many palindromic times (like 01:10, 12:21, 23:32) appear in a single day?",
            listOf("12 lần", "14 lần", "16 lần", "24 lần"),
            listOf("12 times", "14 times", "16 times", "24 times"),
            2,
            "Giờ hợp lệ có dạng AB:BA với BA < 60: 00:00, 01:10, 02:20, 03:30, 04:40, 05:50 (6); 10:01..15:51 (6); 20:02, 21:12, 22:22, 23:32 (4). Tổng = 6 + 6 + 4 = 16 lần!",
            "Valid AB:BA where BA < 60: 00–05 (6), 10–15 (6), and 20–23 (4) → 6 + 6 + 4 = 16 palindromic times."
        ),
        q(
            195, "HARD",
            "Bốn người cần đi qua cây cầu tối chỉ chịu được tối đa 2 người cùng lúc và chỉ có 1 đèn pin. Thời gian qua cầu của từng người là 1, 2, 5 và 10 phút (2 người đi cùng tính theo người chậm hơn). Thời gian NGẮN NHẤT để cả 4 người qua cầu là bao nhiêu phút?",
            "Four people cross a dark bridge (max 2 at a time, 1 flashlight). Crossing times are 1, 2, 5, and 10 min (pairs move at the slower speed). What is the SHORTEST total time for all four to cross?",
            listOf("17 phút", "18 phút", "19 phút", "21 phút"),
            listOf("17 minutes", "18 minutes", "19 minutes", "21 minutes"),
            0,
            "Tối ưu: (1,2) qua = 2p → (1) quay lại = 1p → (5,10) qua = 10p → (2) quay lại = 2p → (1,2) qua = 2p. Tổng = 2 + 1 + 10 + 2 + 2 = 17 phút!",
            "Optimal strategy: (1,2) cross [2] → 1 returns [1] → (5,10) cross [10] → 2 returns [2] → (1,2) cross [2] = 17 minutes!"
        ),
        q(
            196, "HARD",
            "Một chiếc đồng hồ cơ chạy đúng giờ. Trong vòng 12 giờ (từ 00:00 đến trước 12:00), kim giờ và kim phút chồng khít lên nhau bao nhiêu lần?",
            "On an accurate analog clock, how many times do the hour and minute hands overlap in a 12-hour period (00:00 up to, not repeating, 12:00)?",
            listOf("10 lần", "11 lần", "12 lần", "13 lần"),
            listOf("10 times", "11 times", "12 times", "13 times"),
            1,
            "Kim phút quay 12 vòng trong khi kim giờ quay 1 vòng, nên hiệu số vòng quay là 12 − 1 = 11 lần trùng nhau trong mỗi chu kỳ 12 giờ.",
            "The minute hand completes 12 revolutions while the hour hand completes 1, yielding 12 − 1 = 11 overlaps per 12 hours."
        ),
        q(
            197, "EXPERT",
            "Trong bài toán 3 cánh cửa Monty Hall: sau 1 cánh cửa là ô tô, sau 2 cánh cửa kia là dê. Bạn chọn Cửa 1. Người dẫn chương trình (biết rõ đáp án) mở Cửa 3 cho thấy con dê và hỏi bạn có muốn ĐỔI sang Cửa 2 không. Xác suất thắng ô tô nếu bạn ĐỔI sang Cửa 2 là bao nhiêu?",
            "In the Monty Hall problem (1 car, 2 goats), you pick Door 1. The host opens Door 3 revealing a goat and lets you switch to Door 2. What is your probability of winning if you SWITCH?",
            listOf("1/3 (33,3%)", "1/2 (50%)", "2/3 (66,7%)", "3/4 (75%)"),
            listOf("1/3 (33.3%)", "1/2 (50%)", "2/3 (66.7%)", "3/4 (75%)"),
            2,
            "Xác suất chọn trúng ngay từ đầu là 1/3; xác suất ô tô nằm ở 2 cửa còn lại là 2/3. Khi người dẫn loại bỏ cửa dê trong nhóm đó, toàn bộ xác suất 2/3 dồn sang Cửa 2!",
            "Your initial pick has a 1/3 chance; the other two doors hold 2/3 combined. Opening a goat door concentrates that full 2/3 probability onto Door 2."
        ),
        q(
            198, "EXPERT",
            "Bạn có hai đồng hồ cát: một chiếc đo đúng 4 phút, một chiếc đo đúng 7 phút. Bạn có thể đo chính xác khoảng thời gian 9 phút bằng cách nào?",
            "You have a 4-minute hourglass and a 7-minute hourglass. What is the minimum total time to measure an exact 9-minute interval?",
            listOf("Úp cả 2 cùng lúc: phút 4 lật 4p; phút 7 lật 7p; phút 8 (4p hết) lật 7p (còn 1p cát) → phút 9!", "Chỉ cần lật đồng hồ 4 phút hai lần cộng thêm 1 phút ước lượng", "Chạy đồng hồ 7 phút xong rồi ước lượng nửa đồng hồ 4 phút", "Không thể đo chính xác 9 phút"),
            listOf("Start both: flip 4m at t=4; flip 7m at t=7; at t=8 (4m ends) flip 7m (1m sand) → hits 9m!", "Run 4m twice and guess 1 extra minute", "Run 7m then eyeball half of 4m", "Impossible to measure exactly 9m"),
            0,
            "Mốc thời gian chuẩn: t=0 chạy (4,7) → t=4 lật 4p → t=7 lật 7p (lúc này 4p còn 1p) → t=8 khi 4p hết, 7p mới chảy đúng 1p → lật ngược 7p cho 1p cát đó chảy hết = đúng 9 phút!",
            "Timeline: t=0 start both → t=4 flip 4m → t=7 flip 7m (4m has 1m left) → t=8 when 4m empties, 7m has 1m of sand on bottom → flip 7m to run that 1m → exact 9m!"
        ),
        q(
            199, "EXPERT",
            "Một nhóm bạn muốn có xác suất TRÊN 50% rằng ít nhất 2 người trong nhóm có cùng ngày sinh nhật (bỏ qua năm nhuận). Cần ít nhất bao nhiêu người?",
            "How many people must be in a room for the probability that at least two share a birthday (ignoring leap day) to exceed 50%?",
            listOf("23 người", "50 người", "183 người", "366 người"),
            listOf("23 people", "50 people", "183 people", "366 people"),
            0,
            "Nghịch lý Ngày sinh nhật (Birthday Paradox): với 23 người có C(23,2) = 253 cặp so sánh, xác suất trùng sinh nhật đạt ~50,7%!",
            "The Birthday Paradox: with just 23 people there are 253 pairs, pushing the shared-birthday probability to ~50.7%."
        ),
        q(
            200, "EXPERT",
            "Có 9 đồng xu giống hệt nhau, trong đó có 1 đồng xu giả nặng hơn. Dùng cân đĩa hai bên không có quả cân, cần ÍT NHẤT bao nhiêu lần cân để chắc chắn tìm ra đồng xu giả?",
            "Among 9 identical coins, 1 counterfeit coin is heavier. Using a balance scale, what is the MINIMUM number of weighings guaranteed to find it?",
            listOf("1 lần cân", "2 lần cân", "3 lần cân", "4 lần cân"),
            listOf("1 weighing", "2 weighings", "3 weighings", "4 weighings"),
            1,
            "Mỗi lần cân đĩa có 3 kết quả (trái nặng, phải nặng, bằng nhau), nên 2 lần cân phân biệt được tới 3² = 9 đồng xu: Chia 3-3-3, cân (3 vs 3) tìm nhóm nặng, rồi cân (1 vs 1) ra ngay đồng giả!",
            "Each weighing has 3 outcomes, distinguishing up to 3² = 9 coins in 2 weighings: split 3-3-3, weigh 3 vs 3, then 1 vs 1 from the heavy trio."
        )
    )
}
