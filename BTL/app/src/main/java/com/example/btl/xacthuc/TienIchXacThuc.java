package com.example.btl.xacthuc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Patterns;

import com.example.btl.R;
import com.example.btl.trangchu.ManHinhTrangChu;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.FirebaseTooManyRequestsException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseUser;

/**
 * Các hàm dùng chung cho luồng đăng nhập Firebase.
 */
public final class TienIchXacThuc {

    // ===== 1. HẰNG SỐ =====
    public static final int DO_DAI_MAT_KHAU_TOI_THIEU = 6;
    public static final int DO_DAI_TEN_TOI_DA = 20;

    private TienIchXacThuc() {
    }

    // ===== 2. KIỂM TRA DỮ LIỆU NHẬP =====
    public static boolean laEmailHopLe(String email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public static String layChuoi(TextInputEditText oNhap) {
        return oNhap.getText() != null ? oNhap.getText().toString().trim() : "";
    }

    // ===== 3. THÔNG TIN NGƯỜI DÙNG =====
    /** Tên người chơi = tên hiển thị của tài khoản; chưa có thì lấy phần trước @ của email. */
    public static String layTenNguoiChoi(Context nguCanh, FirebaseUser nguoiDung) {
        if (nguoiDung != null) {
            String tenHienThi = nguoiDung.getDisplayName();
            if (tenHienThi != null && !tenHienThi.trim().isEmpty()) {
                return tenHienThi.trim();
            }
            String email = nguoiDung.getEmail();
            if (email != null && email.contains("@")) {
                return email.substring(0, email.indexOf('@'));
            }
        }
        return nguCanh.getString(R.string.nguoi_choi_mac_dinh);
    }

    // ===== 4. ĐỔI LỖI FIREBASE SANG TIẾNG VIỆT =====
    public static String chuyenLoiSangTiengViet(Context nguCanh, Exception loi) {
        if (loi instanceof FirebaseNetworkException) {
            return nguCanh.getString(R.string.loi_mang);
        }
        if (loi instanceof FirebaseTooManyRequestsException) {
            return nguCanh.getString(R.string.loi_qua_nhieu_lan);
        }
        if (loi instanceof FirebaseAuthException) {
            String maLoi = ((FirebaseAuthException) loi).getErrorCode();
            switch (maLoi) {
                case "ERROR_INVALID_EMAIL":
                    return nguCanh.getString(R.string.loi_email_khong_hop_le);
                case "ERROR_INVALID_CREDENTIAL":
                case "ERROR_WRONG_PASSWORD":
                case "ERROR_USER_NOT_FOUND":
                    return nguCanh.getString(R.string.loi_sai_thong_tin);
                case "ERROR_EMAIL_ALREADY_IN_USE":
                    return nguCanh.getString(R.string.loi_email_da_ton_tai);
                case "ERROR_WEAK_PASSWORD":
                    return nguCanh.getString(R.string.loi_mat_khau_ngan, DO_DAI_MAT_KHAU_TOI_THIEU);
                case "ERROR_USER_DISABLED":
                    return nguCanh.getString(R.string.loi_tai_khoan_bi_khoa);
                case "ERROR_TOO_MANY_REQUESTS":
                    return nguCanh.getString(R.string.loi_qua_nhieu_lan);
                case "ERROR_OPERATION_NOT_ALLOWED":
                    return nguCanh.getString(R.string.loi_chua_bat_email_mat_khau);
                default:
                    break;
            }
        }
        String chiTiet = loi != null ? loi.getLocalizedMessage() : null;
        // Project Firebase chưa bấm "Get started" ở Authentication: SDK chỉ báo lỗi nội bộ kèm mã này
        if (chiTiet != null && chiTiet.contains("CONFIGURATION_NOT_FOUND")) {
            return nguCanh.getString(R.string.loi_chua_bat_email_mat_khau);
        }
        return chiTiet != null ? chiTiet : nguCanh.getString(R.string.loi_khong_xac_dinh);
    }

    /** Chữ cái đầu của tên (viết hoa) để hiện trong ảnh đại diện tròn; tên rỗng thì dùng "?". */
    public static String layChuCaiDaiDien(String ten) {
        String daCat = ten == null ? "" : ten.trim();
        if (daCat.isEmpty()) {
            return "?";
        }
        int kyTuDau = daCat.codePointAt(0); // Dùng code point để không cắt đôi emoji
        return new String(Character.toChars(kyTuDau)).toUpperCase(java.util.Locale.ROOT);
    }

    // ===== 5. CHUYỂN MÀN HÌNH =====
    /** Mở trang chủ và xóa các màn hình đăng nhập/đăng ký khỏi ngăn xếp (bấm Back không quay lại được). */
    public static void moTrangChu(Activity manHinh) {
        moManHinhMoi(manHinh, ManHinhTrangChu.class);
    }

    public static void moManHinhDangNhap(Activity manHinh) {
        moManHinhMoi(manHinh, ManHinhDangNhap.class);
    }

    private static void moManHinhMoi(Activity manHinh, Class<?> lopDich) {
        Intent yDinh = new Intent(manHinh, lopDich);
        yDinh.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        manHinh.startActivity(yDinh);
        manHinh.finish();
    }

    /** Đăng xuất Firebase rồi quay về màn hình đăng nhập. */
    public static void dangXuat(Activity manHinh) {
        FirebaseAuth.getInstance().signOut();
        moManHinhDangNhap(manHinh);
    }
}
