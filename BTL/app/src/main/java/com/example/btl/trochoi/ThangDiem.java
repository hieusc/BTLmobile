package com.example.btl.trochoi;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Tính điểm cơ bản bằng nhau cho mọi câu ở chế độ Leo thang trí tuệ. */
public final class ThangDiem {

    // ===== 1. ĐIỂM CƠ BẢN =====
    public static final int DIEM_MOI_CAU = 100;

    private ThangDiem() {
    }

    // ===== 2. TRA CỨU =====
    /** Tổng điểm cơ bản sau khi vượt qua soThuTu câu (tính từ 1). */
    public static int layDiemCuaBac(int soThuTu) {
        if (soThuTu < 1) {
            return 0;
        }
        return soThuTu * DIEM_MOI_CAU;
    }

    /** Điểm cơ bản cộng cho mỗi câu đúng (mọi câu đều bằng nhau). */
    public static int diemThuong(int soThuTu) {
        return soThuTu < 1 ? 0 : DIEM_MOI_CAU;
    }

    // ===== 3. ĐỊNH DẠNG HIỂN THỊ =====
    /** 10000 → "10.000" (dấu chấm ngăn cách hàng nghìn kiểu Việt Nam). */
    public static String dinhDangDiem(int diem) {
        DecimalFormatSymbols kyHieu = new DecimalFormatSymbols(Locale.ROOT);
        kyHieu.setGroupingSeparator('.');
        return new DecimalFormat("#,##0", kyHieu).format(diem);
    }
}
