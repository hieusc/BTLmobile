package com.example.btl.xacthuc;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.btl.R;
import com.example.btl.tienich.KhoaTruyenDuLieu;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;

/**
 * Màn hình đăng nhập (mở đầu tiên khi bấm icon app).
 * - Đã đăng nhập từ trước (Firebase tự lưu phiên) thì vào thẳng trang chủ.
 * - Đăng nhập bằng Email/Mật khẩu, chuyển sang Đăng ký, gửi email Quên mật khẩu.
 */
public class ManHinhDangNhap extends AppCompatActivity {

    // ===== 1. THÀNH PHẦN GIAO DIỆN =====
    private TextInputLayout tilEmail;
    private TextInputLayout tilMatKhau;
    private TextInputEditText edtEmail;
    private TextInputEditText edtMatKhau;
    private Button btnDangNhap;
    private TextView tvQuenMatKhau;
    private TextView tvChuyenDangKy;
    private ProgressBar pbDangTai;

    // ===== 2. FIREBASE =====
    private FirebaseAuth xacThuc;

    // ===== 3. VÒNG ĐỜI ACTIVITY =====
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        xacThuc = FirebaseAuth.getInstance();

        // Tự động đăng nhập: Firebase giữ phiên kể cả khi tắt app
        if (xacThuc.getCurrentUser() != null) {
            TienIchXacThuc.moTrangChu(this);
            return;
        }

        setContentView(R.layout.man_hinh_dang_nhap);
        anhXaGiaoDien();
        ganSuKien();

        String emailTruyenVao = getIntent().getStringExtra(KhoaTruyenDuLieu.EMAIL);
        if (emailTruyenVao != null) {
            edtEmail.setText(emailTruyenVao);
        }
    }

    // ===== 4. KHỞI TẠO =====
    private void anhXaGiaoDien() {
        tilEmail = findViewById(R.id.tilEmail);
        tilMatKhau = findViewById(R.id.tilMatKhau);
        edtEmail = findViewById(R.id.edtEmail);
        edtMatKhau = findViewById(R.id.edtMatKhau);
        btnDangNhap = findViewById(R.id.btnDangNhap);
        tvQuenMatKhau = findViewById(R.id.tvQuenMatKhau);
        tvChuyenDangKy = findViewById(R.id.tvChuyenDangKy);
        pbDangTai = findViewById(R.id.pbDangTai);
    }

    private void ganSuKien() {
        btnDangNhap.setOnClickListener(khung -> dangNhap());
        edtMatKhau.setOnEditorActionListener((oNhap, hanhDong, suKien) -> {
            if (hanhDong == EditorInfo.IME_ACTION_DONE) {
                dangNhap();
                return true;
            }
            return false;
        });
        tvQuenMatKhau.setOnClickListener(khung -> hienHopThoaiQuenMatKhau());
        tvChuyenDangKy.setOnClickListener(khung -> {
            Intent yDinh = new Intent(this, ManHinhDangKy.class);
            yDinh.putExtra(KhoaTruyenDuLieu.EMAIL, TienIchXacThuc.layChuoi(edtEmail));
            startActivity(yDinh);
        });
    }

    // ===== 5. ĐĂNG NHẬP =====
    private void dangNhap() {
        String email = TienIchXacThuc.layChuoi(edtEmail);
        String matKhau = edtMatKhau.getText() != null ? edtMatKhau.getText().toString() : "";

        tilEmail.setError(null);
        tilMatKhau.setError(null);
        if (!TienIchXacThuc.laEmailHopLe(email)) {
            tilEmail.setError(getString(R.string.loi_email_khong_hop_le));
            edtEmail.requestFocus();
            return;
        }
        if (matKhau.isEmpty()) {
            tilMatKhau.setError(getString(R.string.loi_mat_khau_trong));
            edtMatKhau.requestFocus();
            return;
        }

        datTrangThaiDangTai(true);
        xacThuc.signInWithEmailAndPassword(email, matKhau)
                .addOnCompleteListener(this, tacVu -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    datTrangThaiDangTai(false);
                    if (tacVu.isSuccessful()) {
                        Toast.makeText(this, R.string.dang_nhap_thanh_cong, Toast.LENGTH_SHORT).show();
                        TienIchXacThuc.moTrangChu(this);
                    } else {
                        Toast.makeText(this,
                                TienIchXacThuc.chuyenLoiSangTiengViet(this, tacVu.getException()),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    // ===== 6. QUÊN MẬT KHẨU =====
    /** Hộp thoại nhập email để Firebase gửi đường link đặt lại mật khẩu. */
    private void hienHopThoaiQuenMatKhau() {
        View khungHopThoai = LayoutInflater.from(this).inflate(R.layout.hop_thoai_quen_mat_khau, null, false);
        TextInputLayout tilEmailKhoiPhuc = khungHopThoai.findViewById(R.id.tilEmailKhoiPhuc);
        TextInputEditText edtEmailKhoiPhuc = khungHopThoai.findViewById(R.id.edtEmailKhoiPhuc);
        edtEmailKhoiPhuc.setText(TienIchXacThuc.layChuoi(edtEmail));

        AlertDialog hopThoai = new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.tieu_de_quen_mat_khau)
                .setMessage(R.string.noi_dung_quen_mat_khau)
                .setView(khungHopThoai)
                .setPositiveButton(R.string.nut_gui, null)
                .setNegativeButton(R.string.nut_huy, null)
                .create();

        // Gắn sự kiện sau khi hiện để hộp thoại không tự đóng khi email sai định dạng
        hopThoai.setOnShowListener(d -> hopThoai.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(nut -> {
            String email = TienIchXacThuc.layChuoi(edtEmailKhoiPhuc);
            if (!TienIchXacThuc.laEmailHopLe(email)) {
                tilEmailKhoiPhuc.setError(getString(R.string.loi_email_khong_hop_le));
                return;
            }
            hopThoai.dismiss();
            guiEmailDatLaiMatKhau(email);
        }));
        hopThoai.show();
    }

    private void guiEmailDatLaiMatKhau(String email) {
        datTrangThaiDangTai(true);
        xacThuc.sendPasswordResetEmail(email)
                .addOnCompleteListener(this, tacVu -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    datTrangThaiDangTai(false);
                    String thongBao = tacVu.isSuccessful()
                            ? getString(R.string.da_gui_email_dat_lai, email)
                            : TienIchXacThuc.chuyenLoiSangTiengViet(this, tacVu.getException());
                    Toast.makeText(this, thongBao, Toast.LENGTH_LONG).show();
                });
    }

    // ===== 7. TIỆN ÍCH GIAO DIỆN =====
    /** Hiện vòng xoay và khóa các ô/nút trong lúc chờ Firebase phản hồi để tránh bấm nhiều lần. */
    private void datTrangThaiDangTai(boolean dangTai) {
        pbDangTai.setVisibility(dangTai ? View.VISIBLE : View.GONE);
        btnDangNhap.setEnabled(!dangTai);
        tvQuenMatKhau.setEnabled(!dangTai);
        tvChuyenDangKy.setEnabled(!dangTai);
        edtEmail.setEnabled(!dangTai);
        edtMatKhau.setEnabled(!dangTai);
    }
}
