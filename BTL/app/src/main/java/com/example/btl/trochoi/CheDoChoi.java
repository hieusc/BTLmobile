package com.example.btl.trochoi;

public final class CheDoChoi {

    public static final String DO_CHU = "do_chu";

    public static final String DUOI_HINH = "duoi_hinh";

    public static final String TAT_CA = "tat_ca";

    private CheDoChoi() {
    }

    public static boolean laLeoThang(String cheDo) {
        return !DUOI_HINH.equals(cheDo);
    }

    public static String layTenHienThi(String cheDo) {
        if (DUOI_HINH.equals(cheDo)) {
            return "Đuổi hình bắt chữ";
        }
        if (TAT_CA.equals(cheDo)) {
            return "Tất cả chế độ";
        }
        return "Leo thang trí tuệ";
    }
}
