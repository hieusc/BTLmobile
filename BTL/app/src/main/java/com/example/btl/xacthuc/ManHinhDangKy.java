package com.example.btl.xacthuc;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl.R;
import com.example.btl.dulieu.BangXepHangTrucTuyen;
import com.example.btl.tienich.KhoaTruyenDuLieu;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;

public class ManHinhDangKy extends AppCompatActivity {

    private TextInputLayout tilTenNguoiChoi;
    private TextInputLayout tilEmail;
    private TextInputLayout tilMatKhau;
    private TextInputLayout tilNhapLaiMatKhau;
    private TextInputEditText edtTenNguoiChoi;
    private TextInputEditText edtEmail;
    private TextInputEditText edtMatKhau;
    private TextInputEditText edtNhapLaiMatKhau;
    private Button btnDangKy;
    private TextView tvChuyenDangNhap;
    private ProgressBar pbDangTai;

    private FirebaseAuth xacThuc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.man_hinh_dang_ky);
        xacThuc = FirebaseAuth.getInstance();
        anhXaGiaoDien();
        ganSuKien();

        String emailTruyenVao = getIntent().getStringExtra(KhoaTruyenDuLieu.EMAIL);
        if (emailTruyenVao != null) {
            edtEmail.setText(emailTruyenVao);
        }
    }

    private void anhXaGiaoDien() {
        tilTenNguoiChoi = findViewById(R.id.tilTenNguoiChoi);
        tilEmail = findViewById(R.id.tilEmail);
        tilMatKhau = findViewById(R.id.tilMatKhau);
        tilNhapLaiMatKhau = findViewById(R.id.tilNhapLaiMatKhau);
        edtTenNguoiChoi = findViewById(R.id.edtTenNguoiChoi);
        edtEmail = findViewById(R.id.edtEmail);
        edtMatKhau = findViewById(R.id.edtMatKhau);
        edtNhapLaiMatKhau = findViewById(R.id.edtNhapLaiMatKhau);
        btnDangKy = findViewById(R.id.btnDangKy);
        tvChuyenDangNhap = findViewById(R.id.tvChuyenDangNhap);
        pbDangTai = findViewById(R.id.pbDangTai);
    }

    private void ganSuKien() {
        btnDangKy.setOnClickListener(khung -> dangKy());
        edtNhapLaiMatKhau.setOnEditorActionListener((oNhap, hanhDong, suKien) -> {
            if (hanhDong == EditorInfo.IME_ACTION_DONE) {
                dangKy();
                return true;
            }
            return false;
        });
        tvChuyenDangNhap.setOnClickListener(khung -> finish());
    }

    private boolean kiemTraDuLieu(String ten, String email, String matKhau, String nhapLai) {
        tilTenNguoiChoi.setError(null);
        tilEmail.setError(null);
        tilMatKhau.setError(null);
        tilNhapLaiMatKhau.setError(null);

        if (ten.isEmpty()) {
            tilTenNguoiChoi.setError(getString(R.string.loi_ten_trong));
            edtTenNguoiChoi.requestFocus();
            return false;
        }
        if (ten.length() > TienIchXacThuc.DO_DAI_TEN_TOI_DA) {
            tilTenNguoiChoi.setError(getString(R.string.loi_ten_qua_dai, TienIchXacThuc.DO_DAI_TEN_TOI_DA));
            edtTenNguoiChoi.requestFocus();
            return false;
        }
        if (!TienIchXacThuc.laEmailHopLe(email)) {
            tilEmail.setError(getString(R.string.loi_email_khong_hop_le));
            edtEmail.requestFocus();
            return false;
        }
        if (matKhau.length() < TienIchXacThuc.DO_DAI_MAT_KHAU_TOI_THIEU) {
            tilMatKhau.setError(getString(R.string.loi_mat_khau_ngan, TienIchXacThuc.DO_DAI_MAT_KHAU_TOI_THIEU));
            edtMatKhau.requestFocus();
            return false;
        }
        if (!matKhau.equals(nhapLai)) {
            tilNhapLaiMatKhau.setError(getString(R.string.loi_mat_khau_khong_khop));
            edtNhapLaiMatKhau.requestFocus();
            return false;
        }
        return true;
    }

    private void dangKy() {
        String ten = TienIchXacThuc.layChuoi(edtTenNguoiChoi);
        String email = TienIchXacThuc.layChuoi(edtEmail);
        String matKhau = edtMatKhau.getText() != null ? edtMatKhau.getText().toString() : "";
        String nhapLai = edtNhapLaiMatKhau.getText() != null ? edtNhapLaiMatKhau.getText().toString() : "";

        if (!kiemTraDuLieu(ten, email, matKhau, nhapLai)) {
            return;
        }

        datTrangThaiDangTai(true);
        BangXepHangTrucTuyen.kiemTraTenTonTai(this, ten,
                daTonTai -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    if (daTonTai) {
                        datTrangThaiDangTai(false);
                        tilTenNguoiChoi.setError(getString(R.string.loi_ten_da_ton_tai));
                        edtTenNguoiChoi.requestFocus();
                        return;
                    }
                    xacThuc.createUserWithEmailAndPassword(email, matKhau)
                            .addOnCompleteListener(this, tacVu -> {
                                if (isFinishing() || isDestroyed()) {
                                    return;
                                }
                                if (tacVu.isSuccessful()) {
                                    luuTenNguoiChoi(ten);
                                } else {
                                    datTrangThaiDangTai(false);
                                    Toast.makeText(this,
                                            TienIchXacThuc.chuyenLoiSangTiengViet(this, tacVu.getException()),
                                            Toast.LENGTH_LONG).show();
                                }
                            });
                },
                loi -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    datTrangThaiDangTai(false);
                    Toast.makeText(this, BangXepHangTrucTuyen.moTaLoi(this, loi), Toast.LENGTH_LONG).show();
                });
    }

    private void luuTenNguoiChoi(String ten) {
        FirebaseUser nguoiDung = xacThuc.getCurrentUser();
        if (nguoiDung == null) {
            datTrangThaiDangTai(false);
            return;
        }
        BangXepHangTrucTuyen.giuTenKhiDangKy(this, nguoiDung.getUid(), ten,
                () -> {
                    UserProfileChangeRequest hoSoMoi = new UserProfileChangeRequest.Builder()
                            .setDisplayName(ten)
                            .build();
                    nguoiDung.updateProfile(hoSoMoi)
                            .addOnCompleteListener(this, tacVu -> {
                                if (isFinishing() || isDestroyed()) {
                                    return;
                                }
                                datTrangThaiDangTai(false);
                                Toast.makeText(this, getString(R.string.dang_ky_thanh_cong, ten), Toast.LENGTH_SHORT).show();
                                TienIchXacThuc.moTrangChu(this);
                            });
                },
                () -> nguoiDung.delete().addOnCompleteListener(this, t -> {
                    xacThuc.signOut();
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    datTrangThaiDangTai(false);
                    tilTenNguoiChoi.setError(getString(R.string.loi_ten_da_ton_tai));
                    edtTenNguoiChoi.requestFocus();
                }),
                loi -> nguoiDung.delete().addOnCompleteListener(this, t -> {
                    xacThuc.signOut();
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    datTrangThaiDangTai(false);
                    Toast.makeText(this, BangXepHangTrucTuyen.moTaLoi(this, loi), Toast.LENGTH_LONG).show();
                }));
    }

    private void datTrangThaiDangTai(boolean dangTai) {
        pbDangTai.setVisibility(dangTai ? View.VISIBLE : View.GONE);
        btnDangKy.setEnabled(!dangTai);
        tvChuyenDangNhap.setEnabled(!dangTai);
        edtTenNguoiChoi.setEnabled(!dangTai);
        edtEmail.setEnabled(!dangTai);
        edtMatKhau.setEnabled(!dangTai);
        edtNhapLaiMatKhau.setEnabled(!dangTai);
    }
}
