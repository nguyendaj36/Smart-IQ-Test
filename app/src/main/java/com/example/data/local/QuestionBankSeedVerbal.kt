package com.example.data.local

object QuestionBankSeedVerbal {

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
        topic = "VERBAL",
        difficulty = difficulty,
        promptVi = promptVi,
        promptEn = promptEn,
        visualSpec = null,
        optionsVi = optionsVi.joinToString("||"),
        optionsEn = optionsEn.joinToString("||"),
        correctIndex = correctIndex,
        explanationVi = explanationVi,
        explanationEn = explanationEn,
        timeTargetSec = 40
    )

    fun questions(): List<QuestionEntity> = listOf(
        q(
            155, "EASY",
            "Hoàn thành cặp tương đồng:  SÁCH : ĐỌC  ::  NHẠC : ?",
            "Complete the analogy:  BOOK : READ  ::  MUSIC : ?",
            listOf("Viết", "Nghe", "Nhìn", "Vẽ"),
            listOf("Write", "Listen", "Look", "Draw"),
            1,
            "Quan hệ \"Đối tượng : Hành động thưởng thức chính\". Sách để đọc, nhạc để nghe.",
            "Relationship: \"Medium : Primary verb\". Books are read; music is listened to."
        ),
        q(
            156, "EASY",
            "Chọn từ KHÁC LOẠI nhất so với ba từ còn lại:",
            "Choose the word that does NOT belong with the others:",
            listOf("Cà rốt", "Khoai tây", "Củ cải", "Quả táo"),
            listOf("Carrot", "Potato", "Radish", "Apple"),
            3,
            "Cà rốt, khoai tây và củ cải đều là các loại củ mọc dưới đất; quả táo là trái cây mọc trên cành.",
            "Carrot, potato, and radish are underground root/tuber vegetables; apple is a tree fruit."
        ),
        q(
            157, "EASY",
            "Hoàn thành cặp tương đồng:  CHIM : TỔ  ::  ONG : ?",
            "Complete the analogy:  BIRD : NEST  ::  BEE : ?",
            listOf("Hoa", "Mật", "Tổ ong", "Cánh"),
            listOf("Flower", "Honey", "Hive", "Wing"),
            2,
            "Quan hệ \"Loài vật : Nơi cư trú do chúng xây dựng\". Chim ở tổ, ong ở tổ ong (hive).",
            "Relationship: \"Animal : Constructed dwelling\". Bird lives in a nest; bee lives in a hive."
        ),
        q(
            158, "EASY",
            "Chọn từ trái nghĩa rõ rệt nhất với \"LẠC QUAN\":",
            "Choose the clearest antonym of \"OPTIMISTIC\":",
            listOf("Bi quan", "Hào hứng", "Bình tĩnh", "Cẩn trọng"),
            listOf("Pessimistic", "Enthusiastic", "Calm", "Cautious"),
            0,
            "\"Lạc quan\" (tin vào điều tốt đẹp) trái nghĩa trực tiếp với \"Bi quan\" (nhìn nhận tiêu cực).",
            "\"Optimistic\" directly contrasts with \"Pessimistic\"."
        ),
        q(
            159, "EASY",
            "Hoàn thành cặp tương đồng:  NGÓN TAY : BÀN TAY  ::  LÁ CÂY : ?",
            "Complete the analogy:  FINGER : HAND  ::  LEAF : ?",
            listOf("Đất", "Cành cây", "Mưa", "Hạt giống"),
            listOf("Soil", "Branch", "Rain", "Seed"),
            1,
            "Quan hệ \"Bộ phận gắn trực tiếp : Cấu trúc chứa nó\". Ngón tay gắn trên bàn tay, lá cây gắn trên cành cây.",
            "Part-to-whole attachment: fingers belong to a hand; leaves grow on a branch."
        ),
        q(
            160, "EASY",
            "Chọn từ KHÁC LOẠI nhất:",
            "Pick the odd one out:",
            listOf("Cá voi", "Cá heo", "Dơi", "Cá mập"),
            listOf("Whale", "Dolphin", "Bat", "Shark"),
            3,
            "Cá voi, cá heo và dơi đều là động vật có vú (thú); cá mập là loài cá mang sụn.",
            "Whale, dolphin, and bat are all mammals; shark is a cartilaginous fish."
        ),
        q(
            161, "MEDIUM",
            "Hoàn thành cặp tương đồng:  KÍNH THIÊN VĂN : NGÔI SAO  ::  KÍNH HIỂN VI : ?",
            "Complete the analogy:  TELESCOPE : STARS  ::  MICROSCOPE : ?",
            listOf("Đám mây", "Vi khuẩn", "Ngọn núi", "Hành tinh"),
            listOf("Clouds", "Microbes", "Mountains", "Planets"),
            1,
            "Kính thiên văn dùng để quan sát vật thể ở rất xa (ngôi sao); kính hiển vi dùng quan sát vật thể siêu nhỏ (vi khuẩn).",
            "Telescopes observe distant stars; microscopes observe tiny microbes."
        ),
        q(
            162, "MEDIUM",
            "Hoàn thành cặp tương đồng:  HẠN HÁN : NƯỚC  ::  NẠN ĐÓI : ?",
            "Complete the analogy:  DROUGHT : WATER  ::  FAMINE : ?",
            listOf("Lương thực", "Mưa bão", "Nhiệt độ", "Ánh sáng"),
            listOf("Food", "Storm", "Temperature", "Light"),
            0,
            "Quan hệ \"Tình trạng khan hiếm nghiêm trọng : Tài nguyên bị thiếu\". Hạn hán thiếu nước, nạn đói thiếu lương thực.",
            "Severe shortage relationship: drought is an acute lack of water; famine is an acute lack of food."
        ),
        q(
            163, "MEDIUM",
            "Chọn từ KHÁC LOẠI nhất trong nhóm khái niệm khoa học:",
            "Choose the scientific term that does NOT belong:",
            listOf("Oxy", "Nitơ", "Hydro", "Nước"),
            listOf("Oxygen", "Nitrogen", "Hydrogen", "Water"),
            3,
            "Oxy, Nitơ và Hydro đều là nguyên tố hóa học đơn chất; Nước (H₂O) là một hợp chất.",
            "Oxygen, nitrogen, and hydrogen are chemical elements; water (H₂O) is a compound."
        ),
        q(
            164, "MEDIUM",
            "Hoàn thành cặp tương đồng:  LA BÀN : PHƯƠNG HƯỚNG  ::  ĐỒNG HỒ : ?",
            "Complete the analogy:  COMPASS : DIRECTION  ::  CLOCK : ?",
            listOf("Tốc độ", "Thời gian", "Khoảng cách", "Khối lượng"),
            listOf("Speed", "Time", "Distance", "Mass"),
            1,
            "La bàn dùng để xác định phương hướng; đồng hồ dùng để xác định thời gian.",
            "A compass indicates direction; a clock indicates time."
        ),
        q(
            165, "MEDIUM",
            "Chọn từ ĐỒNG NGHĨA gần nhất với \"MINH BẠCH\":",
            "Choose the closest synonym of \"TRANSPARENT\" (in governance/process):",
            listOf("Rõ ràng, công khai", "Mơ hồ, khó hiểu", "Bí mật, khép kín", "Phức tạp, rắc rối"),
            listOf("Clear and open", "Vague and obscure", "Secretive", "Convoluted"),
            0,
            "\"Minh bạch\" mang nghĩa rõ ràng, công khai, không che giấu.",
            "\"Transparent\" means open, clear, and easy to verify."
        ),
        q(
            166, "MEDIUM",
            "Hoàn thành cặp tương đồng:  PHẪU THUẬT : DAO MỔ  ::  ĐIÊU KHẮC : ?",
            "Complete the analogy:  SURGERY : SCALPEL  ::  SCULPTING : ?",
            listOf("Cây đục", "Cây chổi", "Tấm bản đồ", "Chiếc kèn"),
            listOf("Chisel", "Broom", "Map", "Trumpet"),
            0,
            "Quan hệ \"Nghề / Kỹ thuật : Dụng cụ đặc trưng\". Phẫu thuật dùng dao mổ, điêu khắc dùng cây đục.",
            "Craft-to-tool analogy: surgery uses a scalpel; sculpting uses a chisel."
        ),
        q(
            167, "MEDIUM",
            "Chọn khái niệm KHÁC LOẠI về cấu trúc hệ Mặt Trời:",
            "Choose the celestial body that does NOT belong:",
            listOf("Sao Hỏa", "Sao Kim", "Sao Mộc", "Mặt Trăng"),
            listOf("Mars", "Venus", "Jupiter", "Moon"),
            3,
            "Sao Hỏa, Sao Kim và Sao Mộc đều là hành tinh quay quanh Mặt Trời; Mặt Trăng là vệ tinh tự nhiên của Trái Đất.",
            "Mars, Venus, and Jupiter are planets orbiting the Sun; the Moon is Earth's natural satellite."
        ),
        q(
            168, "HARD",
            "Hoàn thành cặp tương đồng:  TỪ ĐIỂN : ĐỊNH NGHĨA  ::  TẬP BẢN ĐỒ (ATLAS) : ?",
            "Complete the analogy:  DICTIONARY : DEFINITIONS  ::  ATLAS : ?",
            listOf("Bản đồ địa lý", "Công thức toán", "Bản nhạc", "Lịch sử"),
            listOf("Maps", "Math formulas", "Sheet music", "Biographies"),
            0,
            "Từ điển là cuốn sách tập hợp các định nghĩa từ ngữ; Atlas là cuốn sách tập hợp các bản đồ địa lý.",
            "A dictionary compiles definitions; an atlas compiles geographic maps."
        ),
        q(
            169, "HARD",
            "Hoàn thành cặp tương đồng:  KHÁNG SINH : VI KHUẨN  ::  THUỐC GIẢI ĐỘC : ?",
            "Complete the analogy:  ANTIBIOTIC : BACTERIA  ::  ANTIDOTE : ?",
            listOf("Chất độc", "Vitamin", "Oxy", "Dinh dưỡng"),
            listOf("Poison", "Vitamins", "Oxygen", "Nutrients"),
            0,
            "Quan hệ \"Chất đặc trị : Tác nhân gây hại bị vô hiệu hóa\". Kháng sinh diệt vi khuẩn, thuốc giải độc trung hòa chất độc.",
            "Counteragent relationship: an antibiotic neutralizes bacteria; an antidote neutralizes poison."
        ),
        q(
            170, "HARD",
            "Chọn từ TRÁI NGHĨA chính xác nhất với \"HÀO PHÓNG\":",
            "Choose the sharpest antonym of \"MAGNANIMOUS / GENEROUS\":",
            listOf("Keo kiệt, nhỏ nhen", "Thẳng thắn", "Khiêm tốn", "Cương trực"),
            listOf("Stingy / Petty", "Candid", "Humble", "Steadfast"),
            0,
            "\"Hào phóng\" là rộng lượng, sẵn lòng cho đi; đối lập trực tiếp là \"Keo kiệt, nhỏ nhen\".",
            "\"Generous / Magnanimous\" directly opposes \"Stingy / Petty\"."
        ),
        q(
            171, "HARD",
            "Hoàn thành cặp tương đồng:  PHẦN MỞ ĐẦU : CUỐN SÁCH  ::  KHÚC DẠO ĐẦU : ?",
            "Complete the analogy:  PROLOGUE : NOVEL  ::  OVERTURE : ?",
            listOf("Vở nhạc kịch (Opera)", "Bức tượng", "Tòa nhà", "Bức ảnh"),
            listOf("Opera", "Statue", "Skyscraper", "Photograph"),
            0,
            "Phần mở đầu (prologue) giới thiệu nội dung cuốn sách; khúc dạo đầu (overture) mở màn cho một vở nhạc kịch/giao hưởng.",
            "A prologue introduces a novel just as an overture introduces an opera or symphony."
        ),
        q(
            172, "HARD",
            "Chọn khái niệm KHÁC LOẠI nhất về bản chất đo lường:",
            "Choose the unit that does NOT belong with the other three:",
            listOf("Mét", "Kilômét", "Hải lý", "Kilôgam"),
            listOf("Meter", "Kilometer", "Nautical mile", "Kilogram"),
            3,
            "Mét, kilômét và hải lý đều đo chiều dài / khoảng cách; kilôgam đo khối lượng.",
            "Meter, kilometer, and nautical mile measure length/distance; kilogram measures mass."
        ),
        q(
            173, "HARD",
            "Hoàn thành cặp tương đồng:  HOÀI NGHI : TIN TƯỞNG  ::  DO DỰ : ?",
            "Complete the analogy:  SKEPTICAL : TRUSTING  ::  HESITANT : ?",
            listOf("Quyết đoán", "Lo lắng", "Chậm rãi", "Thận trọng"),
            listOf("Decisive", "Anxious", "Slow", "Cautious"),
            0,
            "Quan hệ cặp tính từ trái nghĩa: Hoài nghi ↔ Tin tưởng; Do dự ↔ Quyết đoán.",
            "Antonym pair: Skeptical ↔ Trusting; Hesitant ↔ Decisive."
        ),
        q(
            174, "EXPERT",
            "Hoàn thành cặp tương đồng nâng cao:  ĐỘC QUYỀN : CẠNH TRANH  ::  ĐỘC ĐOÁN : ?",
            "Complete the advanced analogy:  MONOPOLY : COMPETITION  ::  AUTOCRACY : ?",
            listOf("Dân chủ", "Mệnh lệnh", "Thẩm quyền", "Kỷ luật"),
            listOf("Democracy", "Decree", "Authority", "Discipline"),
            0,
            "Độc quyền loại trừ sự cạnh tranh trong kinh tế, tương tự độc đoán đối lập và loại trừ dân chủ trong quản trị.",
            "A monopoly excludes competition just as autocracy contrasts with and excludes democracy."
        ),
        q(
            175, "EXPERT",
            "Chọn cặp từ có mối quan hệ TƯƠNG ĐỒNG nhất với:  \"ĐỐM LỬA : ĐÁM CHÁY\"",
            "Choose the pair that best matches the relationship:  \"SPARK : BLAZE\"",
            listOf("Giọt nước : Trận lũ", "Cái cây : Khu rừng", "Hạt giống : Đám mây", "Đèn pin : Bóng tối"),
            listOf("Trickle : Flood", "Tree : Forest", "Seed : Cloud", "Flashlight : Darkness"),
            0,
            "Quan hệ \"Khởi nguồn cường độ rất nhỏ → Hiện tượng bùng phát quy mô lớn cùng bản chất\": Đốm lửa → Đám cháy tương đồng nhất với Giọt/dòng nước nhỏ → Trận lũ.",
            "Degree/escalation of the same phenomenon: a tiny spark escalates into a blaze just as a trickle escalates into a flood."
        ),
        q(
            176, "EXPERT",
            "Hoàn thành cặp tương đồng:  MÂU THUẪN : HÀI HÒA  ::  HỖN LOẠN : ?",
            "Complete the analogy:  DISSONANCE : HARMONY  ::  CHAOS : ?",
            listOf("Trật tự", "Năng lượng", "Tốc độ", "Âm vang"),
            listOf("Order", "Energy", "Velocity", "Echo"),
            0,
            "Quan hệ đối lập trực tiếp: Mâu thuẫn / nghịch âm đối lập với Hài hòa; Hỗn loạn đối lập với Trật tự.",
            "Direct conceptual opposites: dissonance ↔ harmony; chaos ↔ order."
        ),
        q(
            177, "EXPERT",
            "Hoàn thành cặp tương đồng:  NGỤY BIỆN : LOGIC  ::  ẢNH ẢO : ?",
            "Complete the analogy:  FALLACY : LOGIC  ::  ILLUSION : ?",
            listOf("Thị giác / Tri giác", "Âm nhạc", "Trọng lực", "Nhiệt độ"),
            listOf("Perception", "Music", "Gravity", "Temperature"),
            0,
            "Ngụy biện là sự đánh lừa/sai lệch trong tư duy logic; ảnh ảo là sự đánh lừa/sai lệch trong tri giác (thị giác).",
            "A fallacy is a deception/error in logic just as an illusion is a deception/error in perception."
        )
    )
}
