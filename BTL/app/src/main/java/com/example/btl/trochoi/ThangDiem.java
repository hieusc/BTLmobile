package com.example.btl.trochoi;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public final class ThangDiem {

    public static final int DIEM_MOI_CAU = 100;

    private ThangDiem() {
    }

    public static int layDiemCuaBac(int soThuTu) {
        if (soThuTu < 1) {
            return 0;
        }
        return soThuTu * DIEM_MOI_CAU;
    }

    public static int diemThuong(int soThuTu) {
        return soThuTu < 1 ? 0 : DIEM_MOI_CAU;
    }

    public static String dinhDangDiem(int diem) {
        DecimalFormatSymbols kyHieu = new DecimalFormatSymbols(Locale.ROOT);
        kyHieu.setGroupingSeparator('.');
        return new DecimalFormat("#,##0", kyHieu).format(diem);
    }
}
