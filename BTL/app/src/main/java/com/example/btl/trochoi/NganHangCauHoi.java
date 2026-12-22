package com.example.btl.trochoi;

import java.util.ArrayList;
import java.util.List;

/**
 * Ngân hàng câu hỏi của hai chế độ chơi, chia theo chủ đề để đề thi đa dạng.
 * - Leo thang trí tuệ có ba mức độ khó.
 * - Đuổi hình bắt chữ gồm 30 câu hỏi có hình ảnh thực tế trong thư mục assets/hinh_duoi_hinh/.
 * Muốn thêm câu: gọi them(...) / themHinh(...) trong đúng phần chủ đề.
 * Quy ước: đáp án đúng luôn đứng trước ba đáp án sai (khi hiển thị sẽ được xáo trộn).
 */
final class NganHangCauHoi {

    // =====================================================================
    // 1. NHÃN CHỦ ĐỀ VÀ MỨC ĐỘ
    // =====================================================================
    static final String DIA_LY = "Địa lý";
    static final String LICH_SU = "Lịch sử";
    static final String KHOA_HOC = "Khoa học";
    static final String TOAN_HOC = "Toán học";
    static final String VAN_HOC = "Văn học";
    static final String CONG_NGHE = "Công nghệ";
    static final String THE_THAO = "Thể thao";
    static final String VAN_HOA = "Văn hóa";
    static final String THIEN_NHIEN = "Thiên nhiên";
    static final String DOI_SONG = "Đời sống";

    static final String THIEN_VAN = "Thiên văn";
    static final String AM_NHAC = "Âm nhạc";
    static final String NGON_NGU = "Ngôn ngữ";
    static final String AM_THUC = "Ẩm thực";
    static final String TU_DUY = "Suy luận";
    static final String MOI_TRUONG = "Môi trường";
    static final String KIEN_TRUC = "Kiến trúc";
    static final String HOI_HOA = "Mỹ thuật";
    static final String THE_GIOI = "Lịch sử thế giới";
    static final String SINH_HOC = "Sinh học";
    static final String DO_LUONG = "Đo lường";

    private static final int DE = CauHoi.DE;
    private static final int VUA = CauHoi.TRUNG_BINH;
    private static final int KHO = CauHoi.KHO;

    private NganHangCauHoi() {
    }

    // =====================================================================
    // 2. LEO THANG TRÍ TUỆ
    // =====================================================================
    static List<CauHoi> layCauHoiLeoThang() {
        List<CauHoi> kho = new ArrayList<>();
        themDiaLy(kho);
        themLichSu(kho);
        themKhoaHoc(kho);
        themToanHoc(kho);
        themVanHoc(kho);
        themCongNghe(kho);
        themTheThao(kho);
        themVanHoa(kho);
        themThienNhien(kho);
        themDoiSong(kho);
        themThienVan(kho);
        themAmNhac(kho);
        themNgonNgu(kho);
        themAmThuc(kho);
        themTuDuy(kho);
        themMoiTruong(kho);
        themKienTruc(kho);
        themHoiHoa(kho);
        themTheGioi(kho);
        themSinhHoc(kho);
        themDoLuong(kho);
        return kho;
    }

    private static void themDiaLy(List<CauHoi> kho) {
        them(kho, DE, DIA_LY, "Thủ đô của Việt Nam là?", "Hà Nội", "TP. Hồ Chí Minh", "Đà Nẵng", "Huế");
        them(kho, DE, DIA_LY, "Bản đồ Việt Nam có hình dạng giống chữ cái nào?", "Chữ S", "Chữ C", "Chữ L", "Chữ U");
        them(kho, DE, DIA_LY, "Châu lục nào đông dân nhất thế giới?", "Châu Á", "Châu Phi", "Châu Âu", "Châu Mỹ");
        them(kho, DE, DIA_LY, "Việt Nam nằm ở khu vực nào của châu Á?", "Đông Nam Á", "Đông Á", "Nam Á", "Trung Á");
        them(kho, DE, DIA_LY, "Hồ Hoàn Kiếm nằm ở thành phố nào?", "Hà Nội", "Huế", "Đà Lạt", "Hải Phòng");

        them(kho, VUA, DIA_LY, "Đỉnh núi cao nhất Việt Nam là?", "Fansipan", "Bà Đen", "Tây Côn Lĩnh", "Ngọc Linh");
        them(kho, VUA, DIA_LY, "Vịnh Hạ Long thuộc tỉnh nào?", "Quảng Ninh", "Hải Phòng", "Thanh Hóa", "Nghệ An");
        them(kho, VUA, DIA_LY, "Đại dương lớn nhất thế giới là?", "Thái Bình Dương", "Đại Tây Dương", "Ấn Độ Dương", "Bắc Băng Dương");
        them(kho, VUA, DIA_LY, "Quốc gia nào có diện tích lớn nhất thế giới?", "Nga", "Canada", "Trung Quốc", "Mỹ");
        them(kho, VUA, DIA_LY, "Thủ đô của Nhật Bản là?", "Tokyo", "Osaka", "Kyoto", "Seoul");
        them(kho, VUA, DIA_LY, "Việt Nam có đường biên giới trên đất liền với mấy quốc gia?", "3", "2", "4", "5");
        them(kho, VUA, DIA_LY, "Thành phố nào từng được mệnh danh là \"Hòn ngọc Viễn Đông\"?", "Sài Gòn", "Hà Nội", "Đà Nẵng", "Hải Phòng");

        them(kho, KHO, DIA_LY, "Sông nào bồi đắp nên Đồng bằng sông Cửu Long?", "Sông Mê Kông", "Sông Hồng", "Sông Đà", "Sông Hương");
        them(kho, KHO, DIA_LY, "Thủ đô của Úc là?", "Canberra", "Sydney", "Melbourne", "Perth");
        them(kho, KHO, DIA_LY, "Sa mạc lớn nhất châu Phi là?", "Sahara", "Kalahari", "Namib", "Gobi");
        them(kho, KHO, DIA_LY, "Hòn đảo lớn nhất Việt Nam là?", "Phú Quốc", "Côn Đảo", "Cát Bà", "Lý Sơn");
    }

    private static void themLichSu(List<CauHoi> kho) {
        them(kho, DE, LICH_SU, "Ai đọc bản Tuyên ngôn Độc lập ngày 2/9/1945?", "Chủ tịch Hồ Chí Minh", "Võ Nguyên Giáp", "Phạm Văn Đồng", "Trường Chinh");
        them(kho, DE, LICH_SU, "Ngày Quốc khánh của nước Việt Nam là ngày nào?", "2/9", "30/4", "1/5", "19/8");
        them(kho, DE, LICH_SU, "Sự tích Hồ Gươm gắn với vị anh hùng nào?", "Lê Lợi", "Lý Thái Tổ", "Quang Trung", "Trần Nhân Tông");

        them(kho, VUA, LICH_SU, "Chiến thắng Điện Biên Phủ diễn ra vào năm nào?", "1954", "1945", "1975", "1968");
        them(kho, VUA, LICH_SU, "Ai lãnh đạo chiến thắng Bạch Đằng năm 938?", "Ngô Quyền", "Trần Hưng Đạo", "Lê Hoàn", "Lý Thường Kiệt");
        them(kho, VUA, LICH_SU, "Hai Bà Trưng khởi nghĩa chống lại ách đô hộ của triều đại nào?", "Nhà Đông Hán", "Nhà Minh", "Nhà Tống", "Nhà Nguyên");
        them(kho, VUA, LICH_SU, "Ngày Giải phóng miền Nam, thống nhất đất nước là?", "30/4/1975", "2/9/1945", "7/5/1954", "19/8/1945");
        them(kho, VUA, LICH_SU, "Vua Quang Trung đại phá quân Thanh vào năm nào?", "1789", "1771", "1802", "1858");
        them(kho, VUA, LICH_SU, "Triều đại phong kiến cuối cùng của Việt Nam là?", "Nhà Nguyễn", "Nhà Lê", "Nhà Trần", "Nhà Tây Sơn");

        them(kho, KHO, LICH_SU, "Vua Lý Thái Tổ dời đô ra Thăng Long vào năm nào?", "1010", "938", "1288", "1802");
        them(kho, KHO, LICH_SU, "\"Hịch tướng sĩ\" là tác phẩm của ai?", "Trần Hưng Đạo", "Lý Thường Kiệt", "Nguyễn Trãi", "Ngô Quyền");
        them(kho, KHO, LICH_SU, "Bài thơ \"Nam quốc sơn hà\" gắn với cuộc kháng chiến chống quân nào?", "Quân Tống", "Quân Nguyên", "Quân Minh", "Quân Thanh");
        them(kho, KHO, LICH_SU, "Kinh đô của nhà Đinh đặt ở đâu?", "Hoa Lư", "Thăng Long", "Phú Xuân", "Cổ Loa");
        them(kho, KHO, LICH_SU, "Ai là người đầu tiên đặt chân lên Mặt Trăng?", "Neil Armstrong", "Yuri Gagarin", "Buzz Aldrin", "Phạm Tuân");
    }

    private static void themKhoaHoc(List<CauHoi> kho) {
        them(kho, DE, KHOA_HOC, "H2O là công thức hóa học của?", "Nước", "Muối ăn", "Đường", "Khí oxi");
        them(kho, DE, KHOA_HOC, "Lá cây có màu xanh là nhờ chất nào?", "Diệp lục", "Tinh bột", "Muối khoáng", "Vitamin C");
        them(kho, DE, KHOA_HOC, "Ở áp suất thường, nước sôi ở bao nhiêu độ C?", "100°C", "90°C", "80°C", "120°C");
        them(kho, DE, KHOA_HOC, "Con người cần khí nào trong không khí để hô hấp?", "Khí oxi", "Khí cacbonic", "Khí nitơ", "Khí heli");
        them(kho, DE, KHOA_HOC, "Mặt Trời mọc ở hướng nào?", "Hướng Đông", "Hướng Tây", "Hướng Nam", "Hướng Bắc");
        them(kho, DE, KHOA_HOC, "Bộ phận nào bơm máu đi khắp cơ thể?", "Tim", "Gan", "Phổi", "Thận");

        them(kho, VUA, KHOA_HOC, "Hành tinh gần Mặt Trời nhất là?", "Sao Thủy", "Sao Kim", "Trái Đất", "Sao Hỏa");
        them(kho, VUA, KHOA_HOC, "Hành tinh lớn nhất trong Hệ Mặt Trời là?", "Sao Mộc", "Sao Thổ", "Sao Thiên Vương", "Trái Đất");
        them(kho, VUA, KHOA_HOC, "Kim loại nào ở thể lỏng ở nhiệt độ phòng?", "Thủy ngân", "Sắt", "Nhôm", "Đồng");
        them(kho, VUA, KHOA_HOC, "Bộ xương người trưởng thành có bao nhiêu chiếc xương?", "206", "106", "306", "186");
        them(kho, VUA, KHOA_HOC, "Âm thanh truyền nhanh nhất trong môi trường nào?", "Chất rắn", "Chất lỏng", "Chất khí", "Chân không");
        them(kho, VUA, KHOA_HOC, "Khí nào chiếm tỉ lệ lớn nhất trong không khí?", "Khí nitơ", "Khí oxi", "Khí cacbonic", "Hơi nước");

        them(kho, KHO, KHOA_HOC, "Nguyên tố hóa học có ký hiệu Fe là?", "Sắt", "Flo", "Chì", "Phốt pho");
        them(kho, KHO, KHOA_HOC, "Tốc độ ánh sáng trong chân không xấp xỉ bao nhiêu?", "300.000 km/s", "30.000 km/s", "3.000 km/s", "3.000.000 km/s");
        them(kho, KHO, KHOA_HOC, "Đơn vị đo cường độ dòng điện là?", "Ampe", "Vôn", "Oát", "Ôm");
        them(kho, KHO, KHOA_HOC, "Nguyên tố nào phổ biến nhất trong vũ trụ?", "Hiđro", "Heli", "Oxi", "Cacbon");
        them(kho, KHO, KHOA_HOC, "Ai là người đề xuất thuyết tương đối?", "Albert Einstein", "Isaac Newton", "Galileo Galilei", "Nikola Tesla");
        them(kho, KHO, KHOA_HOC, "Bào quan nào được ví là \"nhà máy năng lượng\" của tế bào?", "Ti thể", "Ribôxôm", "Nhân tế bào", "Không bào");
    }

    private static void themToanHoc(List<CauHoi> kho) {
        them(kho, DE, TOAN_HOC, "7 x 8 bằng bao nhiêu?", "56", "48", "54", "64");
        them(kho, DE, TOAN_HOC, "Hình tam giác có bao nhiêu cạnh?", "3", "4", "5", "6");
        them(kho, DE, TOAN_HOC, "15 + 27 bằng bao nhiêu?", "42", "32", "41", "52");
        them(kho, DE, TOAN_HOC, "Một giờ có bao nhiêu phút?", "60", "100", "30", "120");

        them(kho, VUA, TOAN_HOC, "Số Pi xấp xỉ bằng bao nhiêu?", "3,14", "2,71", "1,41", "1,73");
        them(kho, VUA, TOAN_HOC, "Tổng ba góc trong một tam giác bằng bao nhiêu độ?", "180°", "90°", "360°", "270°");
        them(kho, VUA, TOAN_HOC, "12 bình phương bằng bao nhiêu?", "144", "124", "122", "164");
        them(kho, VUA, TOAN_HOC, "Chữ số La Mã \"X\" có giá trị bằng bao nhiêu?", "10", "5", "50", "100");

        them(kho, KHO, TOAN_HOC, "Số nguyên tố nhỏ nhất là?", "2", "1", "0", "3");
        them(kho, KHO, TOAN_HOC, "2 mũ 10 bằng bao nhiêu?", "1024", "1000", "2048", "512");
        them(kho, KHO, TOAN_HOC, "Căn bậc hai số học của 169 là?", "13", "12", "14", "17");
        them(kho, KHO, TOAN_HOC, "Một năm không nhuận có bao nhiêu tuần trọn vẹn?", "52", "48", "50", "53");
    }

    private static void themVanHoc(List<CauHoi> kho) {
        them(kho, DE, VAN_HOC, "Truyền thuyết \"Con Rồng cháu Tiên\" kể về ai?", "Lạc Long Quân và Âu Cơ", "Sơn Tinh và Thủy Tinh", "Thánh Gióng", "An Dương Vương");
        them(kho, DE, VAN_HOC, "Câu \"Công cha như núi Thái Sơn\" thuộc thể loại nào?", "Ca dao", "Truyện ngắn", "Tiểu thuyết", "Kịch");

        them(kho, VUA, VAN_HOC, "Ai là tác giả Truyện Kiều?", "Nguyễn Du", "Hồ Xuân Hương", "Nguyễn Trãi", "Tố Hữu");
        them(kho, VUA, VAN_HOC, "Bài thơ \"Bánh trôi nước\" là của nhà thơ nào?", "Hồ Xuân Hương", "Bà Huyện Thanh Quan", "Nguyễn Du", "Đoàn Thị Điểm");
        them(kho, VUA, VAN_HOC, "\"Dế Mèn phiêu lưu ký\" là tác phẩm của nhà văn nào?", "Tô Hoài", "Nam Cao", "Kim Lân", "Nguyễn Nhật Ánh");
        them(kho, VUA, VAN_HOC, "Từ nào trái nghĩa với \"siêng năng\"?", "Lười biếng", "Chăm chỉ", "Cần cù", "Chịu khó");
        them(kho, VUA, VAN_HOC, "Trong truyện \"Tấm Cám\", lần đầu Tấm hóa thân thành gì?", "Chim vàng anh", "Cây xoan đào", "Khung cửi", "Quả thị");

        them(kho, KHO, VAN_HOC, "\"Bình Ngô đại cáo\" là tác phẩm của ai?", "Nguyễn Trãi", "Nguyễn Du", "Lý Thường Kiệt", "Trần Hưng Đạo");
        them(kho, KHO, VAN_HOC, "Nhân vật Chí Phèo là sáng tác của nhà văn nào?", "Nam Cao", "Ngô Tất Tố", "Vũ Trọng Phụng", "Nguyễn Công Hoan");
        them(kho, KHO, VAN_HOC, "Nhân vật chính của tiểu thuyết \"Tắt đèn\" là ai?", "Chị Dậu", "Thị Nở", "Mị", "Lão Hạc");
        them(kho, KHO, VAN_HOC, "Truyện Kiều được viết theo thể thơ nào?", "Lục bát", "Song thất lục bát", "Thất ngôn bát cú", "Thơ tự do");
    }

    private static void themCongNghe(List<CauHoi> kho) {
        them(kho, DE, CONG_NGHE, "1 byte bằng bao nhiêu bit?", "8", "4", "16", "10");
        them(kho, DE, CONG_NGHE, "Thiết bị nào dùng để gõ chữ vào máy tính?", "Bàn phím", "Loa", "Màn hình", "Máy in");
        them(kho, DE, CONG_NGHE, "Wi-Fi dùng để làm gì?", "Kết nối mạng không dây", "Sạc pin", "In tài liệu", "Quay video");

        them(kho, VUA, CONG_NGHE, "Thiết bị nào biến âm thanh thành tín hiệu điện?", "Micrô", "Loa", "Máy chiếu", "Màn hình");
        them(kho, VUA, CONG_NGHE, "GPS giúp điện thoại xác định điều gì?", "Vị trí", "Dung lượng pin", "Độ sáng", "Âm lượng");
        them(kho, VUA, CONG_NGHE, "Hệ điều hành Android do công ty nào phát triển?", "Google", "Apple", "Microsoft", "Samsung");
        them(kho, VUA, CONG_NGHE, "CPU trong máy tính là gì?", "Bộ xử lý trung tâm", "Bộ nhớ trong", "Ổ cứng", "Card màn hình");
        them(kho, VUA, CONG_NGHE, "Phím tắt Ctrl + C dùng để làm gì?", "Sao chép", "Dán", "Cắt", "Hoàn tác");

        them(kho, KHO, CONG_NGHE, "Cáp quang truyền dữ liệu bằng gì?", "Xung ánh sáng", "Sóng âm", "Dòng điện một chiều", "Sóng địa chấn");
        them(kho, KHO, CONG_NGHE, "Cấu trúc dữ liệu hoạt động theo nguyên tắc LIFO là?", "Ngăn xếp (Stack)", "Hàng đợi (Queue)", "Danh sách liên kết", "Cây nhị phân");
        them(kho, KHO, CONG_NGHE, "Định dạng nào biểu diễn hình ảnh bằng đồ họa vector?", "SVG", "JPEG", "BMP", "PNG");
        them(kho, KHO, CONG_NGHE, "Giao thức nào dùng để truy cập trang web có mã hóa?", "HTTPS", "HTTP", "FTP", "SMTP");
        them(kho, KHO, CONG_NGHE, "Số nhị phân 1010 bằng bao nhiêu trong hệ thập phân?", "10", "8", "12", "5");
    }

    private static void themTheThao(List<CauHoi> kho) {
        them(kho, DE, THE_THAO, "Ở World Cup nam, mỗi đội có tối đa bao nhiêu cầu thủ trên sân?", "11", "9", "10", "12");
        them(kho, DE, THE_THAO, "Thế vận hội Olympic mùa hè được tổ chức mấy năm một lần?", "4 năm", "2 năm", "3 năm", "5 năm");

        them(kho, VUA, THE_THAO, "Đội tuyển bóng đá nam Việt Nam vô địch Đông Nam Á lần đầu vào năm nào?", "2008", "2018", "1998", "2014");
        them(kho, VUA, THE_THAO, "Môn võ nào có nguồn gốc từ Việt Nam?", "Vovinam", "Karate", "Taekwondo", "Judo");
        them(kho, VUA, THE_THAO, "Mỗi hiệp chính của một trận bóng đá kéo dài bao nhiêu phút?", "45 phút", "30 phút", "40 phút", "60 phút");
        them(kho, VUA, THE_THAO, "Thành phố nào đăng cai Thế vận hội mùa hè 2024?", "Paris", "London", "Tokyo", "Los Angeles");

        them(kho, KHO, THE_THAO, "World Cup bóng đá lần đầu tiên được tổ chức vào năm nào?", "1930", "1950", "1920", "1938");
        them(kho, KHO, THE_THAO, "Đội nào đã vô địch World Cup nam 5 lần tính đến hết năm 2022?", "Brazil", "Đức", "Ý", "Argentina");
        them(kho, KHO, THE_THAO, "Vận động viên nào giành huy chương vàng Olympic đầu tiên cho Việt Nam?", "Hoàng Xuân Vinh", "Trần Hiếu Ngân", "Nguyễn Thị Ánh Viên", "Hoàng Anh Tuấn");
    }

    private static void themVanHoa(List<CauHoi> kho) {
        them(kho, DE, VAN_HOA, "Theo truyền thuyết, bánh chưng có hình gì?", "Hình vuông", "Hình tròn", "Hình tam giác", "Hình ngôi sao");
        them(kho, DE, VAN_HOA, "Tết Nguyên Đán được tính theo lịch nào?", "Âm lịch", "Dương lịch", "Lịch Phật giáo", "Lịch Hồi giáo");
        them(kho, DE, VAN_HOA, "Trang phục truyền thống của phụ nữ Việt Nam là?", "Áo dài", "Kimono", "Hanbok", "Sari");

        them(kho, VUA, VAN_HOA, "Nhã nhạc cung đình là di sản gắn với cố đô nào?", "Huế", "Hà Nội", "Hoa Lư", "Hội An");
        them(kho, VUA, VAN_HOA, "Múa rối nước là nghệ thuật truyền thống của vùng nào?", "Đồng bằng Bắc Bộ", "Tây Nguyên", "Nam Bộ", "Tây Bắc");
        them(kho, VUA, VAN_HOA, "Bức tranh \"Mona Lisa\" do ai vẽ?", "Leonardo da Vinci", "Pablo Picasso", "Vincent van Gogh", "Michelangelo");
        them(kho, VUA, VAN_HOA, "Ngày Nhà giáo Việt Nam là ngày nào?", "20/11", "8/3", "20/10", "1/6");

        them(kho, KHO, VAN_HOA, "Bức tranh \"Đêm đầy sao\" là của họa sĩ nào?", "Vincent van Gogh", "Claude Monet", "Pablo Picasso", "Salvador Dalí");
        them(kho, KHO, VAN_HOA, "Không gian văn hóa Cồng chiêng được UNESCO công nhận thuộc vùng nào?", "Tây Nguyên", "Tây Bắc", "Đông Nam Bộ", "Đồng bằng sông Hồng");
        them(kho, KHO, VAN_HOA, "\"Đờn ca tài tử\" là loại hình âm nhạc đặc trưng của vùng nào?", "Nam Bộ", "Bắc Bộ", "Trung Bộ", "Tây Nguyên");
        them(kho, KHO, VAN_HOA, "Thành phố nào được mệnh danh là \"thành phố ngàn hoa\"?", "Đà Lạt", "Huế", "Hội An", "Sa Pa");
    }

    private static void themThienNhien(List<CauHoi> kho) {
        them(kho, DE, THIEN_NHIEN, "Con vật nào được gọi là \"chúa sơn lâm\"?", "Con hổ", "Con voi", "Con gấu", "Con khỉ");
        them(kho, DE, THIEN_NHIEN, "Con vật nào có chiếc vòi dài?", "Con voi", "Con hươu", "Con ngựa", "Con trâu");
        them(kho, DE, THIEN_NHIEN, "Loài chim nào là biểu tượng của hòa bình?", "Chim bồ câu", "Chim sẻ", "Đại bàng", "Chim cánh cụt");

        them(kho, VUA, THIEN_NHIEN, "Động vật nào lớn nhất hành tinh?", "Cá voi xanh", "Voi châu Phi", "Cá mập trắng", "Hươu cao cổ");
        them(kho, VUA, THIEN_NHIEN, "Loài vật nào có thể đổi màu da để ngụy trang?", "Tắc kè hoa", "Rùa", "Ngựa vằn", "Thỏ");
        them(kho, VUA, THIEN_NHIEN, "Ong mật xây tổ bằng chất gì?", "Sáp ong", "Bùn đất", "Lá cây", "Rơm khô");
        them(kho, VUA, THIEN_NHIEN, "Con nhện có bao nhiêu chân?", "8", "6", "10", "12");

        them(kho, KHO, THIEN_NHIEN, "Loài động vật trên cạn chạy nhanh nhất là?", "Báo săn", "Sư tử", "Ngựa", "Linh dương");
        them(kho, KHO, THIEN_NHIEN, "Cá heo thuộc lớp động vật nào?", "Lớp Thú", "Lớp Cá", "Lớp Lưỡng cư", "Lớp Bò sát");
    }

    private static void themDoiSong(List<CauHoi> kho) {
        them(kho, DE, DOI_SONG, "Đèn giao thông màu nào báo hiệu phải dừng lại?", "Màu đỏ", "Màu xanh", "Màu trắng", "Màu tím");
        them(kho, DE, DOI_SONG, "Ở Việt Nam, gọi số nào khi có cháy?", "114", "113", "115", "911");
        them(kho, DE, DOI_SONG, "Một tuần có bao nhiêu ngày?", "7", "5", "6", "8");
        them(kho, DE, DOI_SONG, "Năm nhuận có bao nhiêu ngày?", "366", "365", "364", "367");
        them(kho, DE, DOI_SONG, "Đơn vị tiền tệ của Việt Nam là?", "Đồng", "Kíp", "Riel", "Baht");

        them(kho, VUA, DOI_SONG, "Cơ thể tự tạo ra vitamin nào khi được tắm nắng?", "Vitamin D", "Vitamin C", "Vitamin A", "Vitamin B12");
        them(kho, VUA, DOI_SONG, "Ký hiệu nào thường dùng để chỉ hạn sử dụng trên bao bì?", "EXP", "MFG", "LOT", "NET");
        them(kho, VUA, DOI_SONG, "Ở Việt Nam, gọi số nào để cấp cứu y tế?", "115", "113", "114", "116");

        them(kho, KHO, DOI_SONG, "Mã vùng điện thoại quốc tế của Việt Nam là?", "+84", "+86", "+66", "+856");
    }

    private static void themThienVan(List<CauHoi> kho) {
        them(kho, DE, THIEN_VAN, "Thiên thể nào là vệ tinh tự nhiên của Trái Đất?", "Mặt Trăng", "Sao Hỏa", "Mặt Trời", "Sao Kim");
        them(kho, DE, THIEN_VAN, "Hành tinh nào có biệt danh Hành tinh Đỏ?", "Sao Hỏa", "Sao Thủy", "Sao Mộc", "Sao Kim");
        them(kho, DE, THIEN_VAN, "Chúng ta sống trong thiên hà nào?", "Ngân Hà", "Tiên Nữ", "Tam Giác", "Xoáy Nước");
        them(kho, VUA, THIEN_VAN, "Khi có nhật thực, thiên thể nào che khuất Mặt Trời?", "Mặt Trăng", "Trái Đất", "Sao Kim", "Sao Thủy");
        them(kho, VUA, THIEN_VAN, "Năm ánh sáng đo đại lượng nào?", "Khoảng cách", "Thời gian", "Độ sáng", "Vận tốc");
        them(kho, KHO, THIEN_VAN, "Hành tinh nào có bề mặt nóng nhất Hệ Mặt Trời?", "Sao Kim", "Sao Thủy", "Sao Hỏa", "Sao Hải Vương");
        them(kho, KHO, THIEN_VAN, "Vệ tinh Ganymede quay quanh hành tinh nào?", "Sao Mộc", "Sao Thổ", "Sao Hỏa", "Sao Thiên Vương");
        them(kho, KHO, THIEN_VAN, "Vành đai tiểu hành tinh chính nằm giữa hai hành tinh nào?", "Sao Hỏa và Sao Mộc", "Sao Kim và Trái Đất", "Sao Thủy và Sao Kim", "Sao Mộc và Sao Thổ");
    }

    private static void themAmNhac(List<CauHoi> kho) {
        them(kho, DE, AM_NHAC, "Đàn bầu truyền thống có mấy dây?", "Một", "Hai", "Ba", "Bốn");
        them(kho, DE, AM_NHAC, "Nhạc cụ nào thường có 6 dây và được chơi bằng cách gảy?", "Ghi-ta", "Sáo trúc", "Trống cơm", "Kèn đồng");
        them(kho, DE, AM_NHAC, "Nốt nào đứng sau nốt Mi khi đọc thang âm Đô trưởng đi lên?", "Fa", "Rê", "Sol", "La");
        them(kho, VUA, AM_NHAC, "Ai sáng tác bài Tiến quân ca?", "Văn Cao", "Phạm Tuyên", "Đỗ Nhuận", "Hoàng Việt");
        them(kho, VUA, AM_NHAC, "Bộ phận nào trên đàn piano được ngón tay nhấn trực tiếp?", "Phím đàn", "Búa đàn", "Dây đàn", "Bàn đạp");
        them(kho, KHO, AM_NHAC, "Trong nhịp 3/4, một ô nhịp đầy đủ có mấy phách đen?", "3", "4", "6", "2");
        them(kho, KHO, AM_NHAC, "Bản sonata piano Ánh trăng là tác phẩm của ai?", "Beethoven", "Bach", "Chopin", "Mozart");
        them(kho, KHO, AM_NHAC, "Ký hiệu thăng làm nốt nhạc tăng bao nhiêu?", "Nửa cung", "Một cung", "Hai cung", "Một quãng tám");
    }

    private static void themNgonNgu(List<CauHoi> kho) {
        them(kho, DE, NGON_NGU, "Từ nào sau đây là từ láy?", "Lấp lánh", "Nhà cửa", "Xe đạp", "Sách vở");
        them(kho, DE, NGON_NGU, "Trong tiếng Anh, từ nào có nghĩa là thư viện?", "Library", "Hospital", "Station", "Market");
        them(kho, DE, NGON_NGU, "Từ nào viết đúng chính tả?", "Xuất sắc", "Suất sắc", "Xuất xắc", "Suất xắc");
        them(kho, VUA, NGON_NGU, "Ngôn ngữ chính thức của Brazil là gì?", "Tiếng Bồ Đào Nha", "Tiếng Tây Ban Nha", "Tiếng Pháp", "Tiếng Ý");
        them(kho, VUA, NGON_NGU, "Trong câu “Mặt hồ như gương”, tác giả dùng phép tu từ nào?", "So sánh", "Nhân hóa", "Liệt kê", "Nói giảm");
        them(kho, KHO, NGON_NGU, "Từ nào là từ Hán Việt?", "Sơn hà", "Sông núi", "Đất đai", "Cây cỏ");
        them(kho, KHO, NGON_NGU, "Trong tiếng Anh, dạng số nhiều của “mouse” khi chỉ con vật là gì?", "Mice", "Mouses", "Mousees", "Mices");
        them(kho, KHO, NGON_NGU, "Chữ cái nào đứng ngay sau gamma trong bảng chữ cái Hy Lạp?", "Delta", "Beta", "Alpha", "Omega");
    }

    private static void themAmThuc(List<CauHoi> kho) {
        them(kho, DE, AM_THUC, "Đậu phụ truyền thống được làm từ hạt gì?", "Đậu nành", "Đậu xanh", "Đậu đỏ", "Đậu đen");
        them(kho, DE, AM_THUC, "Món nào thường được cuốn bằng lá rong biển trong ẩm thực Hàn Quốc?", "Kimbap", "Kim chi", "Bánh gạo cay", "Mì lạnh");
        them(kho, DE, AM_THUC, "Cao lầu là đặc sản gắn với phố cổ nào?", "Hội An", "Hà Nội", "Đồng Văn", "Bao Vinh");
        them(kho, VUA, AM_THUC, "Khí nào giúp bột bánh mì nở khi ủ men?", "Carbon dioxide", "Oxy", "Nitơ", "Hiđrô");
        them(kho, VUA, AM_THUC, "Chất nào tạo vị chua chủ yếu của sữa chua?", "Axit lactic", "Axit axetic", "Axit citric", "Axit malic");
        them(kho, KHO, AM_THUC, "Gia vị saffron được lấy từ bộ phận nào của hoa nghệ tây?", "Đầu nhụy", "Cánh hoa", "Đài hoa", "Cuống hoa");
        them(kho, KHO, AM_THUC, "Món risotto của Ý có nguyên liệu chính là gì?", "Gạo", "Khoai tây", "Bột mì", "Đậu xanh");
        them(kho, KHO, AM_THUC, "Món sốt guacamole của Mexico thường được làm từ quả gì?", "Bơ", "Lê", "Dứa", "Ổi");
    }

    private static void themTuDuy(List<CauHoi> kho) {
        them(kho, DE, TU_DUY, "Điền số còn thiếu vào dãy 3, 6, 9, …, 15 tăng đều.", "12", "10", "11", "13");
        them(kho, DE, TU_DUY, "Hôm qua là thứ Hai. Ngày mai là thứ mấy?", "Thứ Tư", "Thứ Ba", "Thứ Năm", "Chủ nhật");
        them(kho, DE, TU_DUY, "Lan cao hơn An, An cao hơn Hà. Ai thấp nhất?", "Hà", "An", "Lan", "Cả ba bằng nhau");
        them(kho, VUA, TU_DUY, "Đồng hồ chỉ đúng 3 giờ. Góc nhỏ giữa hai kim là bao nhiêu?", "90°", "60°", "120°", "180°");
        them(kho, VUA, TU_DUY, "Xếp 5 cột thẳng hàng, hai cột liền nhau cách 3 m. Hai cột đầu cuối cách nhau bao xa?", "12 m", "15 m", "18 m", "9 m");
        them(kho, KHO, TU_DUY, "Có 6 người, mỗi cặp bắt tay đúng một lần. Có tất cả mấy cái bắt tay?", "15", "12", "30", "36");
        them(kho, KHO, TU_DUY, "Đàn gà và thỏ có 10 con, tổng cộng 28 chân. Có mấy con thỏ?", "4", "3", "5", "6");
        them(kho, KHO, TU_DUY, "Gấp đôi một tờ giấy 4 lần, mỗi lần gấp toàn bộ các lớp. Có bao nhiêu lớp?", "16", "8", "12", "32");
    }

    private static void themMoiTruong(List<CauHoi> kho) {
        them(kho, DE, MOI_TRUONG, "Nguồn năng lượng nào có thể tái tạo?", "Gió", "Than đá", "Dầu mỏ", "Khí đốt tự nhiên");
        them(kho, DE, MOI_TRUONG, "Hành động nào giúp giảm rác nhựa dùng một lần?", "Mang bình nước cá nhân", "Mua thêm ống hút nhựa", "Dùng túi mới mỗi lần", "Bỏ cốc sau mỗi lần uống");
        them(kho, DE, MOI_TRUONG, "Loại rác nào thích hợp để ủ thành phân hữu cơ?", "Vỏ chuối", "Chai thủy tinh", "Túi ni lông", "Vỏ lon nhôm");
        them(kho, VUA, MOI_TRUONG, "Lớp ôzôn giúp hấp thụ phần lớn loại tia nào từ Mặt Trời?", "Tia cực tím", "Sóng vô tuyến", "Tia hồng ngoại", "Ánh sáng xanh lục");
        them(kho, VUA, MOI_TRUONG, "Hệ sinh thái nào thường phát triển ở vùng cửa sông ven biển nước lợ?", "Rừng ngập mặn", "Rừng lá kim", "Thảo nguyên", "Hoang mạc");
        them(kho, KHO, MOI_TRUONG, "Khí nào sinh ra nhiều khi chất hữu cơ phân hủy trong điều kiện thiếu oxy ở bãi rác?", "Metan", "Heli", "Oxy", "Neon");
        them(kho, KHO, MOI_TRUONG, "Quan hệ giữa nấm và tảo cùng có lợi trong địa y thường được gọi là gì?", "Cộng sinh", "Ký sinh", "Cạnh tranh", "Ăn thịt");
        them(kho, KHO, MOI_TRUONG, "Quá trình nào đưa nước từ lá cây trở lại khí quyển dưới dạng hơi?", "Thoát hơi nước", "Ngưng tụ", "Kết tinh", "Quang phân");
    }

    private static void themKienTruc(List<CauHoi> kho) {
        them(kho, DE, KIEN_TRUC, "Tháp Eiffel nằm ở thành phố nào?", "Paris", "Rome", "Berlin", "Madrid");
        them(kho, DE, KIEN_TRUC, "Kim tự tháp Giza thuộc quốc gia nào?", "Ai Cập", "Mexico", "Hy Lạp", "Ấn Độ");
        them(kho, DE, KIEN_TRUC, "Cầu Rồng bắc qua sông nào tại Đà Nẵng?", "Sông Hàn", "Sông Hương", "Sông Đà", "Sông Hồng");
        them(kho, VUA, KIEN_TRUC, "Công trình nào nổi tiếng với độ nghiêng tại Ý?", "Tháp Pisa", "Tháp Eiffel", "Tháp Tokyo", "Tháp đôi Petronas");
        them(kho, VUA, KIEN_TRUC, "Angkor Wat thuộc quốc gia nào?", "Campuchia", "Lào", "Thái Lan", "Myanmar");
        them(kho, KHO, KIEN_TRUC, "Thành cổ Petra được tạc vào đá ở nước nào?", "Jordan", "Liban", "Iran", "Thổ Nhĩ Kỳ");
        them(kho, KHO, KIEN_TRUC, "Đấu trường Colosseum gắn với nền văn minh cổ đại nào?", "La Mã", "Maya", "Inca", "Ba Tư");
        them(kho, KHO, KIEN_TRUC, "Mái vòm nhọn và cửa sổ hoa hồng thường gắn với phong cách kiến trúc nào?", "Gothic", "Bauhaus", "Tối giản", "Tân cổ điển");
    }

    private static void themHoiHoa(List<CauHoi> kho) {
        them(kho, DE, HOI_HOA, "Trong hội họa truyền thống, pha màu vàng với xanh lam thường được màu gì?", "Xanh lá", "Đỏ", "Tím", "Cam");
        them(kho, DE, HOI_HOA, "Bức tranh vẽ chính người họa sĩ được gọi là gì?", "Tranh tự họa", "Tranh phong cảnh", "Tranh tĩnh vật", "Tranh cổ động");
        them(kho, DE, HOI_HOA, "Bộ dụng cụ nào thường dùng để vẽ màu nước?", "Cọ và giấy", "Kim và chỉ", "Đục và búa", "Cưa và bào");
        them(kho, VUA, HOI_HOA, "Loại tranh nào thường vẽ hoa quả, bình lọ được sắp đặt?", "Tĩnh vật", "Chân dung", "Lịch sử", "Phong cảnh");
        them(kho, VUA, HOI_HOA, "Tranh dân gian Đông Hồ thường được in từ loại bản khắc nào?", "Bản gỗ", "Bản đồng", "Bản đá", "Bản nhựa");
        them(kho, KHO, HOI_HOA, "Họa sĩ Monet gắn với trường phái hội họa nào?", "Ấn tượng", "Lập thể", "Siêu thực", "Vị lai");
        them(kho, KHO, HOI_HOA, "Ai vẽ tác phẩm Guernica?", "Pablo Picasso", "Salvador Dalí", "Edvard Munch", "Henri Matisse");
        them(kho, KHO, HOI_HOA, "Kỹ thuật tạo hình bằng cách ghép các mảnh đá hoặc kính nhỏ gọi là gì?", "Khảm mosaic", "Đúc đồng", "In lụa", "Khắc gỗ");
    }

    private static void themTheGioi(List<CauHoi> kho) {
        them(kho, DE, THE_GIOI, "Vạn Lý Trường Thành được xây dựng ở quốc gia nào?", "Trung Quốc", "Nhật Bản", "Hàn Quốc", "Mông Cổ");
        them(kho, DE, THE_GIOI, "Các pharaon từng trị vì nền văn minh cổ đại nào?", "Ai Cập", "Hy Lạp", "Ấn Độ", "Trung Hoa");
        them(kho, DE, THE_GIOI, "Thế chiến thứ hai kết thúc vào năm nào?", "1945", "1939", "1918", "1954");
        them(kho, VUA, THE_GIOI, "Bức tường nào ở châu Âu sụp đổ năm 1989?", "Bức tường Berlin", "Tường thành Rome", "Tường Hadrian", "Tường thành Paris");
        them(kho, VUA, THE_GIOI, "Cuộc Cách mạng công nghiệp lần thứ nhất khởi đầu ở nước nào?", "Anh", "Mỹ", "Đức", "Nga");
        them(kho, KHO, THE_GIOI, "Vua John chấp thuận Magna Carta ở Anh vào năm nào?", "1215", "1066", "1492", "1789");
        them(kho, KHO, THE_GIOI, "Ai gắn với kỹ thuật in bằng chữ kim loại rời ở châu Âu thế kỷ XV?", "Johannes Gutenberg", "Galileo Galilei", "James Watt", "Isaac Newton");
        them(kho, KHO, THE_GIOI, "Thành phố Pompeii bị chôn vùi khi núi lửa nào phun trào?", "Vesuvius", "Etna", "Fuji", "Krakatoa");
    }

    private static void themSinhHoc(List<CauHoi> kho) {
        them(kho, DE, SINH_HOC, "Cơ quan nào giúp cá chép lấy oxy trong nước?", "Mang", "Vây", "Đuôi", "Vảy");
        them(kho, DE, SINH_HOC, "Từ nòng nọc, con vật nào lớn lên qua biến thái?", "Ếch", "Rắn", "Rùa", "Cá chép");
        them(kho, DE, SINH_HOC, "Phần nào của cây thường hút nước và muối khoáng từ đất?", "Rễ", "Hoa", "Quả", "Hạt");
        them(kho, VUA, SINH_HOC, "Trong máu, tế bào nào vận chuyển phần lớn oxy?", "Hồng cầu", "Bạch cầu", "Tiểu cầu", "Tế bào thần kinh");
        them(kho, VUA, SINH_HOC, "Phân tử nào mang thông tin di truyền trong nhân tế bào người?", "ADN", "Nước", "Tinh bột", "Glucose");
        them(kho, KHO, SINH_HOC, "Ở thực vật, mô nào vận chuyển nước từ rễ lên lá?", "Mạch gỗ", "Mạch rây", "Biểu bì", "Mô giậu");
        them(kho, KHO, SINH_HOC, "Trong tế bào, cấu trúc nào trực tiếp tổng hợp protein?", "Ribosome", "Không bào", "Trung tử", "Bộ máy Golgi");
        them(kho, KHO, SINH_HOC, "Đơn vị cấu tạo và chức năng cơ bản của thận là gì?", "Nephron", "Neuron", "Phế nang", "Tiểu cầu");
    }

    private static void themDoLuong(List<CauHoi> kho) {
        them(kho, DE, DO_LUONG, "Một kilômét bằng bao nhiêu mét?", "1.000", "100", "10", "10.000");
        them(kho, DE, DO_LUONG, "Một lít bằng bao nhiêu mililít?", "1.000 ml", "100 ml", "10 ml", "10.000 ml");
        them(kho, DE, DO_LUONG, "Đơn vị nào dùng để đo diện tích?", "Mét vuông", "Mét khối", "Kilôgam", "Lít");
        them(kho, DE, DO_LUONG, "Một phần tư giờ bằng mấy phút?", "15 phút", "12 phút", "20 phút", "25 phút");
        them(kho, VUA, DO_LUONG, "Một hecta bằng bao nhiêu mét vuông?", "10.000", "1.000", "100.000", "100");
        them(kho, VUA, DO_LUONG, "Dụng cụ nào thường được dùng để đo áp suất khí quyển?", "Khí áp kế", "Ẩm kế", "Nhiệt kế", "Tốc kế");
        them(kho, KHO, DO_LUONG, "Vận tốc 72 km/h tương đương bao nhiêu m/s?", "20 m/s", "18 m/s", "24 m/s", "36 m/s");
        them(kho, KHO, DO_LUONG, "Trong hệ SI, đơn vị nào dùng để đo cường độ sáng?", "Candela", "Lumen", "Lux", "Watt");
    }

    // =====================================================================
    // 3. ĐUỔI HÌNH BẮT CHỮ (30 câu có hình ảnh thực tế)
    // =====================================================================
    static List<CauHoi> layCauHoiDuoiHinh() {
        List<CauHoi> kho = new ArrayList<>();
        themHinh(kho, "dh_01", DE, VAN_HOC, "hinh_duoi_hinh/dh_01.jpg", "Tô Hoài", "Tố Hữu", "Nam Cao", "Xuân Diệu");
        themHinh(kho, "dh_02", DE, NGON_NGU, "hinh_duoi_hinh/dh_02.jpg", "Cát tường", "Cát bụi", "Bức tường", "Vĩnh tường");
        themHinh(kho, "dh_03", DE, DOI_SONG, "hinh_duoi_hinh/dh_03.jpg", "Ô tô", "Xe hơi", "Ô dù", "Bát tô");
        themHinh(kho, "dh_04", VUA, DIA_LY, "hinh_duoi_hinh/dh_04.jpg", "Nam bán cầu", "Bắc bán cầu", "Địa cầu", "Cầu nam");
        themHinh(kho, "dh_05", KHO, SINH_HOC, "hinh_duoi_hinh/dh_05.jpg", "Lang ben", "Khoai lang", "Lang thang", "Viêm da");
        themHinh(kho, "dh_06", VUA, KHOA_HOC, "hinh_duoi_hinh/dh_06.jpg", "Ma sát", "Áp suất", "Từ trường", "Ma quái");
        themHinh(kho, "dh_07", VUA, DOI_SONG, "hinh_duoi_hinh/dh_07.jpg", "Hội đồng", "Hợp đồng", "Đồng hội", "Hội nghị");
        themHinh(kho, "dh_08", VUA, NGON_NGU, "hinh_duoi_hinh/dh_08.jpg", "Quy hàng", "Đầu hàng", "Hàng quy", "Quy phục");
        themHinh(kho, "dh_09", DE, KIEN_TRUC, "hinh_duoi_hinh/dh_09.jpg", "Lan can", "Cầu thang", "Hoa lan", "Hành lang");
        themHinh(kho, "dh_10", DE, DOI_SONG, "hinh_duoi_hinh/dh_10.jpg", "Báo cáo", "Cáo phó", "Thông báo", "Báo động");
        themHinh(kho, "dh_11", DE, DOI_SONG, "hinh_duoi_hinh/dh_11.jpg", "Chiếu tre", "Mành tre", "Đũa tre", "Giường tre");
        themHinh(kho, "dh_12", VUA, VAN_HOA, "hinh_duoi_hinh/dh_12.jpg", "Tổ tiên", "Ông bà", "Tổ quốc", "Tiên tổ");
        themHinh(kho, "dh_13", VUA, THE_THAO, "hinh_duoi_hinh/dh_13.jpg", "Hồng tâm", "Trọng tâm", "Trung tâm", "Tâm điểm");
        themHinh(kho, "dh_14", DE, THE_THAO, "hinh_duoi_hinh/dh_14.jpg", "Vua phá lưới", "Quả bóng vàng", "Vua sân cỏ", "Chiếc giày vàng");
        themHinh(kho, "dh_15", KHO, NGON_NGU, "hinh_duoi_hinh/dh_15.jpg", "Can thiệp", "Hòa giải", "Thiệp mời", "Can ngăn");
        themHinh(kho, "dh_16", KHO, SINH_HOC, "hinh_duoi_hinh/dh_16.jpg", "Giang mai", "Hoa mai", "Cảm cúm", "Thủy đậu");
        themHinh(kho, "dh_17", VUA, THE_THAO, "hinh_duoi_hinh/dh_17.jpg", "Xà kép", "Xà đơn", "Tạ tay", "Cầu thăng bằng");
        themHinh(kho, "dh_18", DE, NGON_NGU, "hinh_duoi_hinh/dh_18.jpg", "Đánh lừa", "Đánh lạc", "Lừa đảo", "Đánh đố");
        themHinh(kho, "dh_19", DE, DOI_SONG, "hinh_duoi_hinh/dh_19.jpg", "Đàn ông", "Thanh niên", "Con trai", "Đàn bà");
        themHinh(kho, "dh_20", DE, DOI_SONG, "hinh_duoi_hinh/dh_20.jpg", "Xe đạp điện", "Xe máy điện", "Xe đạp đôi", "Xe điện ngầm");
        themHinh(kho, "dh_21", VUA, DOI_SONG, "hinh_duoi_hinh/dh_21.jpg", "Thất tình", "Chung tình", "Tâm tình", "Thất vọng");
        themHinh(kho, "dh_22", KHO, LICH_SU, "hinh_duoi_hinh/dh_22.jpg", "Gián điệp", "Điệp viên", "Tình báo", "Mật thám");
        themHinh(kho, "dh_23", KHO, NGON_NGU, "hinh_duoi_hinh/dh_23.jpg", "Tranh thủ", "Tranh chấp", "Tranh tài", "Chủ động");
        themHinh(kho, "dh_24", KHO, NGON_NGU, "hinh_duoi_hinh/dh_24.jpg", "Thỏ thẻ", "Thì thầm", "Nhỏ nhẹ", "Thủ thỉ");
        themHinh(kho, "dh_25", KHO, TOAN_HOC, "hinh_duoi_hinh/dh_25.jpg", "Tích phân", "Đạo hàm", "Vi phân", "Phân số");
        themHinh(kho, "dh_26", VUA, TOAN_HOC, "hinh_duoi_hinh/dh_26.jpg", "Song song", "Vuông góc", "Đối xứng", "Cắt nhau");
        themHinh(kho, "dh_27", DE, DOI_SONG, "hinh_duoi_hinh/dh_27.jpg", "Áo mưa", "Áo gió", "Áo khoác", "Ô che mưa");
        themHinh(kho, "dh_28", VUA, THIEN_NHIEN, "hinh_duoi_hinh/dh_28.jpg", "Vườn bách thú", "Vườn bách thảo", "Vườn quốc gia", "Công viên nước");
        themHinh(kho, "dh_29", KHO, DOI_SONG, "hinh_duoi_hinh/dh_29.jpg", "Xà phòng", "Bột giặt", "Nước rửa", "Dầu gội");
        themHinh(kho, "dh_30", KHO, NGON_NGU, "hinh_duoi_hinh/dh_30.jpg", "Kiếm chuyện", "Gây sự", "Kể chuyện", "Cãi vã");
        return kho;
    }

    // =====================================================================
    // 4. HÀM THÊM CÂU
    // =====================================================================
    private static void them(List<CauHoi> kho, int doKho, String chuDe, String noiDung,
                             String dapAnDung, String sai1, String sai2, String sai3) {
        kho.add(new CauHoi(doKho, chuDe, "", noiDung, dapAnDung, sai1, sai2, sai3));
    }

    private static void themHinh(List<CauHoi> kho, String maCauHoi, int doKho, String chuDe,
                                 String duongDanHinh, String dapAnDung,
                                 String sai1, String sai2, String sai3) {
        kho.add(new CauHoi(maCauHoi, doKho, chuDe, duongDanHinh, "", dapAnDung, sai1, sai2, sai3));
    }
}
