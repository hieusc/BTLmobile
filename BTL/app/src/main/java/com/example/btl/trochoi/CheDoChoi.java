package com.example.btl.trochoi;

/**
 * Các chế độ chơi của ứng dụng.
 * Giá trị chuỗi được lưu trong cơ sở dữ liệu nên không đổi để giữ dữ liệu cũ.
 */
public final class CheDoChoi {

    /** Leo thang trí tuệ: không giới hạn số câu, mỗi câu đúng 100 điểm + số giây còn lại. */
    public static final String DO_CHU = "do_chu";

    /** Đuổi hình bắt chữ: 10 câu hình ảnh thực tế chọn trong 4 đáp án. */
    public static final String DUOI_HINH = "duoi_hinh";

    /** Dùng cho bộ lọc bảng xếp hạng. */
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
