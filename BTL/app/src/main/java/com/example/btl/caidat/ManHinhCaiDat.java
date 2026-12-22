package com.example.btl.caidat;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.btl.R;
import com.example.btl.dulieu.BangXepHangTrucTuyen;
import com.example.btl.tienich.QuanLyAmThanh;
import com.example.btl.xacthuc.TienIchXacThuc;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;

/**
 * Màn hình Cài đặt, chia nhóm giống các ứng dụng phổ biến:
 * - Hồ sơ: ảnh đại diện (chữ cái đầu), tên, email.
 * - Âm thanh: bật/tắt âm thanh hiệu ứng khi chơi.
 * - Tài khoản: đổi tên người chơi, đổi mật khẩu (gửi email), đăng xuất.
 * - Thông tin: luật chơi, phiên bản ứng dụng.
 */
public class ManHinhCaiDat extends AppCompatActivity {

    // ===== 1. THÀNH PHẦN GIAO DIỆN =====
    private TextView tvAnhDaiDien;
    private TextView tvTenNguoiChoi;
    private TextView tvEmail;
    private MaterialSwitch swAmThanh;

    // ===== 2. TÀI KHOẢN ĐANG ĐĂNG NHẬP =====
    private FirebaseUser nguoiDung;

    // ===== 3. VÒNG ĐỜI ACTIVITY =====
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        nguoiDung = FirebaseAuth.getInstance().getCurrentUser();
        if (nguoiDung == null) {
            TienIchXacThuc.moManHinhDangNhap(this);
            return;
        }

        setContentView(R.layout.man_hinh_cai_dat);
        anhXaGiaoDien();
        hienThiHoSo();
        hienThiPhienBan();
        ganSuKien();
    }

    // ===== 4. KHỞI TẠO =====
    private void anhXaGiaoDien() {
        tvAnhDaiDien = findViewById(R.id.tvAnhDaiDien);
        tvTenNguoiChoi = findViewById(R.id.tvTenNguoiChoi);
        tvEmail = findViewById(R.id.tvEmail);
        swAmThanh = findViewById(R.id.swAmThanh);
    }

    private void hienThiHoSo() {
        String ten = TienIchXacThuc.layTenNguoiChoi(this, nguoiDung);
        tvAnhDaiDien.setText(TienIchXacThuc.layChuCaiDaiDien(ten));
        tvTenNguoiChoi.setText(ten);
        tvEmail.setText(nguoiDung.getEmail());
    }

    private void hienThiPhienBan() {
        TextView tvPhienBan = findViewById(R.id.tvPhienBan);
        try {
            tvPhienBan.setText(getPackageManager().getPackageInfo(getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException boQua) {
            tvPhienBan.setText("?");
        }
    }

    private void ganSuKien() {
        MaterialToolbar thanhTieuDe = findViewById(R.id.thanhTieuDe);
        thanhTieuDe.setNavigationOnClickListener(khung -> finish());

        // Âm thanh: đặt trạng thái trước rồi mới gắn sự kiện để không ghi đè cấu hình
        swAmThanh.setChecked(QuanLyAmThanh.dangBatAmThanh(this));
        ImageView anhAmThanh = findViewById(R.id.anhAmThanh);
        anhAmThanh.setImageResource(swAmThanh.isChecked() ? R.drawable.ic_am_thanh : R.drawable.ic_tat_am_thanh);
        swAmThanh.setOnCheckedChangeListener((nut, dangBat) -> {
            QuanLyAmThanh.datBatAmThanh(this, dangBat);
            anhAmThanh.setImageResource(dangBat ? R.drawable.ic_am_thanh : R.drawable.ic_tat_am_thanh);
        });
        findViewById(R.id.dongAmThanh).setOnClickListener(khung -> swAmThanh.toggle());

        findViewById(R.id.dongDoiTen).setOnClickListener(khung -> hienHopThoaiDoiTen());
        findViewById(R.id.dongDoiMatKhau).setOnClickListener(khung -> hienHopThoaiDoiMatKhau());
        findViewById(R.id.dongDangXuat).setOnClickListener(khung -> hienHopThoaiDangXuat());
        findViewById(R.id.dongLuatChoi).setOnClickListener(khung -> hienLuatChoi());
    }

    // ===== 5. TÀI KHOẢN: ĐỔI TÊN =====
    private void hienHopThoaiDoiTen() {
        View noiDung = getLayoutInflater().inflate(R.layout.hop_thoai_doi_ten, null);
        TextInputLayout tilTenMoi = noiDung.findViewById(R.id.tilTenMoi);
        TextInputEditText edtTenMoi = noiDung.findViewById(R.id.edtTenMoi);
        String tenHienTai = TienIchXacThuc.layTenNguoiChoi(this, nguoiDung);
        edtTenMoi.setText(tenHienTai);
        edtTenMoi.setSelection(tenHienTai.length());

        AlertDialog hopThoai = new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.cai_dat_doi_ten)
                .setView(noiDung)
                .setPositiveButton(R.string.nut_luu, null) // Gán lại bên dưới để hộp thoại không tự đóng khi tên sai
                .setNegativeButton(R.string.nut_huy, null)
                .create();

        hopThoai.setOnShowListener(hien -> {
            Button nutLuu = hopThoai.getButton(AlertDialog.BUTTON_POSITIVE);
            nutLuu.setOnClickListener(khung -> {
                String tenMoi = TienIchXacThuc.layChuoi(edtTenMoi);
                if (tenMoi.isEmpty()) {
                    tilTenMoi.setError(getString(R.string.loi_ten_trong));
                    return;
                }
                if (tenMoi.length() > TienIchXacThuc.DO_DAI_TEN_TOI_DA) {
                    tilTenMoi.setError(getString(R.string.loi_ten_qua_dai, TienIchXacThuc.DO_DAI_TEN_TOI_DA));
                    return;
                }
                if (tenMoi.equals(tenHienTai)) {
                    hopThoai.dismiss();
                    return;
                }
                nutLuu.setEnabled(false);
                luuTenMoi(tenMoi, hopThoai, tilTenMoi, nutLuu);
            });
        });
        hopThoai.show();
    }

    private void luuTenMoi(String tenMoi, AlertDialog hopThoai, TextInputLayout tilTenMoi, Button nutLuu) {
        UserProfileChangeRequest yeuCau = new UserProfileChangeRequest.Builder()
                .setDisplayName(tenMoi)
                .build();
        nguoiDung.updateProfile(yeuCau).addOnCompleteListener(this, ketQua -> {
            if (ketQua.isSuccessful()) {
                BangXepHangTrucTuyen.capNhatTen(nguoiDung.getUid(), tenMoi);
                hienThiHoSo();
                hopThoai.dismiss();
                hienThongBao(getString(R.string.da_doi_ten));
            } else {
                nutLuu.setEnabled(true);
                tilTenMoi.setError(TienIchXacThuc.chuyenLoiSangTiengViet(this, ketQua.getException()));
            }
        });
    }

    // ===== 6. TÀI KHOẢN: ĐỔI MẬT KHẨU VÀ ĐĂNG XUẤT =====
    private void hienHopThoaiDoiMatKhau() {
        String email = nguoiDung.getEmail();
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.cai_dat_doi_mat_khau)
                .setMessage(getString(R.string.noi_dung_doi_mat_khau, email))
                .setPositiveButton(R.string.nut_gui, (hopThoai, nut) ->
                        FirebaseAuth.getInstance().sendPasswordResetEmail(email)
                                .addOnCompleteListener(this, ketQua -> hienThongBao(
                                        ketQua.isSuccessful()
                                                ? getString(R.string.da_gui_email_dat_lai, email)
                                                : TienIchXacThuc.chuyenLoiSangTiengViet(this, ketQua.getException()))))
                .setNegativeButton(R.string.nut_huy, null)
                .show();
    }

    private void hienHopThoaiDangXuat() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.tieu_de_dang_xuat)
                .setMessage(R.string.noi_dung_dang_xuat)
                .setPositiveButton(R.string.nut_dang_xuat, (hopThoai, nut) -> TienIchXacThuc.dangXuat(this))
                .setNegativeButton(R.string.nut_huy, null)
                .show();
    }

    // ===== 7. THÔNG TIN: LUẬT CHƠI =====
    private void hienLuatChoi() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.cai_dat_luat_choi)
                .setMessage(R.string.noi_dung_luat_choi)
                .setPositiveButton(R.string.nut_da_hieu, null)
                .show();
    }

    // ===== 8. THÔNG BÁO NGẮN (SNACKBAR THEO MATERIAL 3) =====
    private void hienThongBao(String noiDung) {
        Snackbar.make(findViewById(android.R.id.content), noiDung, Snackbar.LENGTH_LONG).show();
    }
}
