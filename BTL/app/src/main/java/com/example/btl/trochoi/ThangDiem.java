package com.example.btl.trochoi;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Tổng điểm tích lũy sau mỗi câu đúng của Leo thang. */
public final class ThangDiem {

    // ===== 1. BẢNG ĐIỂM =====
    private static final int[] DIEM_MOI_BAC = {
            10, 20, 30, 50, 100,          // Câu 1–5: dễ
            150, 250, 400, 600, 1000,     // Câu 6–10: trung bình
            1500, 2500, 4000, 6000, 10000 // Câu 11–15: khó
    };

    private ThangDiem() {
    }

    // ===== 2. TRA CỨU =====
    public static int laySoBac() {
        return DIEM_MOI_BAC.length;
    }

    /** Tổng điểm sau khi vượt qua bậc soThuTu (tính từ 1). */
    public static int layDiemCuaBac(int soThuTu) {
        if (soThuTu < 1) {
            return 0;
        }
        int chiSo = Math.min(soThuTu, DIEM_MOI_BAC.length) - 1;
        return DIEM_MOI_BAC[chiSo];
    }

    /** Chỉ cộng phần tăng giữa hai bậc để tổng sau câu 15 là 10.000. */
    public static int diemThuong(int soThuTu) {
        return layDiemCuaBac(soThuTu) - layDiemCuaBac(soThuTu - 1);
    }

    // ===== 3. ĐỊNH DẠNG HIỂN THỊ =====
    /** 10000 → "10.000" (dấu chấm ngăn cách hàng nghìn kiểu Việt Nam). */
    public static String dinhDangDiem(int diem) {
        DecimalFormatSymbols kyHieu = new DecimalFormatSymbols(Locale.ROOT);
        kyHieu.setGroupingSeparator('.');
        return new DecimalFormat("#,##0", kyHieu).format(diem);
    }
}
