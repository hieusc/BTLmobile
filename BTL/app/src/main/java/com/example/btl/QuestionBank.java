package com.example.btl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Kho câu hỏi của game.
 * Muốn thêm câu hỏi: thêm 1 dòng list.add(new Question(...)) vào đúng chế độ.
 * Thứ tự tham số: hình, câu hỏi, ĐÁP ÁN ĐÚNG, sai 1, sai 2, sai 3.
 */
public class QuestionBank {

    public static final String MODE_TEXT = "text";       // Đố chữ: 4 đáp án là chữ
    public static final String MODE_PICTURE = "picture"; // Đuổi hình bắt chữ: nhìn hình rồi chọn

    public static List<Question> getQuestions(String mode) {
        List<Question> list = new ArrayList<>();

        if (MODE_PICTURE.equals(mode)) {
            String ask = "Đây là gì?";
            list.add(new Question("🐉 🍈", ask, "Thanh long", "Sầu riêng", "Mít", "Chôm chôm"));
            list.add(new Question("🌙 🍰", ask, "Bánh trung thu", "Bánh chưng", "Bánh mì", "Bánh xèo"));
            list.add(new Question("🐝 🍯", ask, "Mật ong", "Nước mắm", "Sữa chua", "Nước ngọt"));
            list.add(new Question("⭐ 🐟", ask, "Sao biển", "Cá vàng", "Cá heo", "Sao chổi"));
            list.add(new Question("☀️ 🌻", ask, "Hoa hướng dương", "Hoa hồng", "Hoa sen", "Hoa đào"));
            list.add(new Question("🌧️ 🌈", ask, "Cầu vồng", "Sấm sét", "Mây đen", "Bão tuyết"));
            list.add(new Question("❄️ ⛄", ask, "Người tuyết", "Ông già Noel", "Tủ lạnh", "Kem que"));
            list.add(new Question("🔥 🚒", ask, "Lính cứu hỏa", "Cảnh sát", "Bác sĩ", "Đầu bếp"));
            list.add(new Question("🏠 🐌", ask, "Con ốc sên", "Con rùa", "Con cua", "Con sâu"));
            list.add(new Question("📚 🎒", ask, "Đi học", "Đi chợ", "Đi ngủ", "Đi bơi"));
        } else {
            list.add(new Question("", "Thủ đô của Việt Nam là?", "Hà Nội", "TP. Hồ Chí Minh", "Đà Nẵng", "Huế"));
            list.add(new Question("", "7 x 8 bằng bao nhiêu?", "56", "48", "54", "64"));
            list.add(new Question("", "Hành tinh gần Mặt Trời nhất là?", "Sao Thủy", "Sao Kim", "Trái Đất", "Sao Hỏa"));
            list.add(new Question("", "Năm nhuận có bao nhiêu ngày?", "366", "365", "364", "367"));
            list.add(new Question("", "Ai là tác giả Truyện Kiều?", "Nguyễn Du", "Hồ Xuân Hương", "Nguyễn Trãi", "Tố Hữu"));
            list.add(new Question("", "Đỉnh núi cao nhất Việt Nam là?", "Fansipan", "Bà Đen", "Tây Côn Lĩnh", "Ngọc Linh"));
            list.add(new Question("", "Vịnh Hạ Long thuộc tỉnh nào?", "Quảng Ninh", "Hải Phòng", "Thanh Hóa", "Nghệ An"));
            list.add(new Question("", "H2O là công thức hóa học của?", "Nước", "Muối", "Đường", "Khí oxi"));
            list.add(new Question("", "1 byte bằng bao nhiêu bit?", "8", "4", "16", "10"));
            list.add(new Question("", "Đại dương lớn nhất thế giới là?", "Thái Bình Dương", "Đại Tây Dương", "Ấn Độ Dương", "Bắc Băng Dương"));
        }

        Collections.shuffle(list); // mỗi lượt chơi câu hỏi ra theo thứ tự khác nhau
        return list;
    }
}
