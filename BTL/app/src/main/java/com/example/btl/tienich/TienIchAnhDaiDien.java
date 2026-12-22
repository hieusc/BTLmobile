package com.example.btl.tienich;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.widget.TextView;

import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;

import com.example.btl.R;
import com.example.btl.xacthuc.TienIchXacThuc;

/**
 * Ảnh đại diện dạng chữ cái đầu trong vòng tròn màu (kiểu Gmail, Google Meet).
 * Người đang đăng nhập luôn có nền vàng giống trang chủ; người khác lấy một màu
 * cố định theo mã người dùng, nên mỗi người giữ đúng một màu ở mọi lần mở.
 */
public final class TienIchAnhDaiDien {

    // =====================================================================
    // 1. BẢNG MÀU CHO NGƯỜI CHƠI KHÁC
    // =====================================================================
    private static final int[] BANG_MAU = {
            R.color.mau_anh_tim,
            R.color.mau_anh_ngoc,
            R.color.mau_anh_hong,
            R.color.mau_anh_lam,
            R.color.mau_anh_cam,
            R.color.mau_anh_la,
    };

    /** Giá trị cho tham số mauVien khi không cần viền. */
    public static final int KHONG_VIEN = 0;

    private TienIchAnhDaiDien() {
    }

    // =====================================================================
    // 2. GẮN ẢNH ĐẠI DIỆN VÀO TEXTVIEW
    // =====================================================================
    /**
     * @param ten       tên hiển thị, lấy chữ cái đầu
     * @param khoaMau   chuỗi quyết định màu nền (nên là UID; null thì dùng tên)
     * @param laBan     true nếu là người đang đăng nhập
     * @param mauVien   màu viền (ví dụ màu huy chương), hoặc KHONG_VIEN
     */
    public static void ganAnhDaiDien(TextView tvAnh, String ten, String khoaMau, boolean laBan,
                                     @ColorInt int mauVien) {
        Context nguCanh = tvAnh.getContext();
        int mauNen = laBan
                ? ContextCompat.getColor(nguCanh, R.color.mau_vang)
                : ContextCompat.getColor(nguCanh, layMauTheoKhoa(khoaMau != null ? khoaMau : ten));

        GradientDrawable nen = new GradientDrawable();
        nen.setShape(GradientDrawable.OVAL);
        nen.setColor(mauNen);
        if (mauVien != KHONG_VIEN) {
            nen.setStroke(doiDpSangPx(nguCanh, 3), mauVien);
        }

        tvAnh.setBackground(nen);
        tvAnh.setText(TienIchXacThuc.layChuCaiDaiDien(ten));
        tvAnh.setTextColor(ContextCompat.getColor(nguCanh, laBan ? R.color.mau_nen_dam : R.color.mau_trang));
    }

    /** Ô còn trống trên bục vinh danh: vòng tròn mờ có dấu "?". */
    public static void ganAnhTrong(TextView tvAnh, @ColorInt int mauVien) {
        Context nguCanh = tvAnh.getContext();
        GradientDrawable nen = new GradientDrawable();
        nen.setShape(GradientDrawable.OVAL);
        nen.setColor(ContextCompat.getColor(nguCanh, R.color.mau_the));
        nen.setStroke(doiDpSangPx(nguCanh, 2), mauVien);
        tvAnh.setBackground(nen);
        tvAnh.setText("?");
        tvAnh.setTextColor(ContextCompat.getColor(nguCanh, R.color.mau_chu_phu));
    }

    // =====================================================================
    // 3. HÀM PHỤ
    // =====================================================================
    static int layMauTheoKhoa(String khoa) {
        int bam = khoa == null ? 0 : khoa.hashCode();
        return BANG_MAU[Math.floorMod(bam, BANG_MAU.length)];
    }

    public static int doiDpSangPx(Context nguCanh, float dp) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp,
                nguCanh.getResources().getDisplayMetrics()));
    }
}
