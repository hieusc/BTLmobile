package com.example.btl.trangchu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl.R;
import com.example.btl.bangxephang.ManHinhBangXepHang;
import com.example.btl.caidat.ManHinhCaiDat;
import com.example.btl.dulieu.CoSoDuLieu;
import com.example.btl.tienich.KhoaTruyenDuLieu;
import com.example.btl.trochoi.CheDoChoi;
import com.example.btl.trochoi.ManHinhChoiGame;
import com.example.btl.trochoi.ThangDiem;
import com.example.btl.xacthuc.TienIchXacThuc;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/**
 * Trang chủ sau khi đăng nhập: chào người chơi, chọn chế độ (kèm kỷ lục của bạn),
 * xem bảng xếp hạng và mở Cài đặt (âm thanh, tài khoản, đăng xuất).
 */
public class ManHinhTrangChu extends AppCompatActivity {

    // ===== 1. THÀNH PHẦN GIAO DIỆN =====
    private TextView tvAnhDaiDien;
    private TextView tvTenNguoiChoi;
    private TextView tvKyLucLeoThang;
    private TextView tvKyLucDuoiHinh;

    // ===== 2. TÀI KHOẢN ĐANG ĐĂNG NHẬP =====
    private FirebaseUser nguoiDung;

    // ===== 3. VÒNG ĐỜI ACTIVITY =====
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Chưa đăng nhập (hoặc phiên đã hết hạn) thì quay về màn hình đăng nhập
        nguoiDung = FirebaseAuth.getInstance().getCurrentUser();
        if (nguoiDung == null) {
            TienIchXacThuc.moManHinhDangNhap(this);
            return;
        }

        setContentView(R.layout.man_hinh_trang_chu);
        anhXaGiaoDien();
        ganSuKien();
    }

    /** Làm mới mỗi lần quay lại: tên có thể vừa đổi ở Cài đặt, kỷ lục có thể vừa tăng. */
    @Override
    protected void onResume() {
        super.onResume();
        nguoiDung = FirebaseAuth.getInstance().getCurrentUser();
        if (nguoiDung == null || tvTenNguoiChoi == null) {
            return;
        }
        hienThiThongTinTaiKhoan();
        taiKyLuc();
    }

    // ===== 4. KHỞI TẠO =====
    private void anhXaGiaoDien() {
        tvAnhDaiDien = findViewById(R.id.tvAnhDaiDien);
        tvTenNguoiChoi = findViewById(R.id.tvTenNguoiChoi);
        tvKyLucLeoThang = findViewById(R.id.tvKyLucLeoThang);
        tvKyLucDuoiHinh = findViewById(R.id.tvKyLucDuoiHinh);
    }

    private void ganSuKien() {
        View theLeoThang = findViewById(R.id.theLeoThang);
        View theDuoiHinh = findViewById(R.id.theDuoiHinh);
        View btnBangXepHang = findViewById(R.id.btnBangXepHang);
        View btnCaiDat = findViewById(R.id.btnCaiDat);

        theLeoThang.setOnClickListener(khung -> batDauChoi(CheDoChoi.DO_CHU));
        theDuoiHinh.setOnClickListener(khung -> batDauChoi(CheDoChoi.DUOI_HINH));
        btnBangXepHang.setOnClickListener(khung ->
                startActivity(new Intent(this, ManHinhBangXepHang.class)));
        btnCaiDat.setOnClickListener(khung -> moCaiDat());
        tvAnhDaiDien.setOnClickListener(khung -> moCaiDat());
    }

    // ===== 5. HIỂN THỊ =====
    private void hienThiThongTinTaiKhoan() {
        String ten = TienIchXacThuc.layTenNguoiChoi(this, nguoiDung);
        tvTenNguoiChoi.setText(ten);
        tvAnhDaiDien.setText(TienIchXacThuc.layChuCaiDaiDien(ten));
    }

    private void taiKyLuc() {
        CoSoDuLieu.layThucThe(this).layKyLucBatDongBo(nguoiDung.getUid(), (leoThang, duoiHinh) -> {
            if (isFinishing() || isDestroyed()) {
                return;
            }
            hienThiKyLuc(tvKyLucLeoThang, leoThang);
            hienThiKyLuc(tvKyLucDuoiHinh, duoiHinh);
        });
    }

    private void hienThiKyLuc(TextView oKyLuc, int kyLuc) {
        oKyLuc.setCompoundDrawablesRelativeWithIntrinsicBounds(
                kyLuc < 0 ? R.drawable.ic_bat_dau : R.drawable.ic_ky_luc, 0, 0, 0);
        if (kyLuc < 0) {
            oKyLuc.setText(R.string.chua_co_ky_luc);
        } else {
            oKyLuc.setText(getString(R.string.dinh_dang_ky_luc, ThangDiem.dinhDangDiem(kyLuc)));
        }
    }

    // ===== 6. CHUYỂN MÀN HÌNH =====
    private void batDauChoi(String cheDo) {
        Intent yDinh = new Intent(this, ManHinhChoiGame.class);
        yDinh.putExtra(KhoaTruyenDuLieu.TEN_NGUOI_CHOI, TienIchXacThuc.layTenNguoiChoi(this, nguoiDung));
        yDinh.putExtra(KhoaTruyenDuLieu.MA_NGUOI_DUNG, nguoiDung.getUid());
        yDinh.putExtra(KhoaTruyenDuLieu.CHE_DO, cheDo);
        startActivity(yDinh);
    }

    private void moCaiDat() {
        startActivity(new Intent(this, ManHinhCaiDat.class));
    }
}
