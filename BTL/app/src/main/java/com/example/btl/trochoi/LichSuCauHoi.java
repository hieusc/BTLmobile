package com.example.btl.trochoi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Nơi ghi nhớ các câu đã hỏi trong "vòng" hiện tại, chia theo ngăn
 * (mỗi chế độ + mức độ là một ngăn), theo đúng thứ tự đã hỏi.
 * Nhờ đó lượt sau ưu tiên câu mới, chỉ lặp lại khi đã hỏi hết kho.
 */
public interface LichSuCauHoi {

    /** Danh sách mã câu đã hỏi của ngăn, câu hỏi sớm nhất đứng đầu. */
    List<String> layDaHoi(String ngan);

    void luuDaHoi(String ngan, List<String> danhSachMa);

    /** Bản lưu tạm trong bộ nhớ, mất khi tắt ứng dụng (dùng cho kiểm thử). */
    static LichSuCauHoi trongBoNho() {
        Map<String, List<String>> boNho = new HashMap<>();
        return new LichSuCauHoi() {
            @Override
            public List<String> layDaHoi(String ngan) {
                List<String> daHoi = boNho.get(ngan);
                return daHoi == null ? new ArrayList<>() : new ArrayList<>(daHoi);
            }

            @Override
            public void luuDaHoi(String ngan, List<String> danhSachMa) {
                boNho.put(ngan, new ArrayList<>(danhSachMa));
            }
        };
    }
}
