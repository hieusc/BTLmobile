package com.example.btl.ketqua;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.btl.R;
import com.example.btl.bangxephang.ManHinhBangXepHang;
import com.example.btl.dulieu.BangXepHangTrucTuyen;
import com.example.btl.tienich.KhoaTruyenDuLieu;
import com.example.btl.trochoi.CheDoChoi;
import com.example.btl.trochoi.ManHinhChoiGame;
import com.example.btl.trochoi.ThangDiem;

public class ManHinhKetQua extends AppCompatActivity {

    public static final String LY_DO_DUNG_CUOC_CHOI = "dung_cuoc_choi";
    public static final String LY_DO_TRA_LOI_SAI = "tra_loi_sai";
    public static final String LY_DO_HET_GIO = "het_gio";

    private String tenNguoiChoi;
    private String maNguoiDung;
    private String cheDo;
    private String lyDoKetThuc;
    private int diemSo;
    private int soCauDung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.man_hinh_ket_qua);
        docDuLieuTruyenVao();
        hienThiKetQua();
        ganSuKien();

        if (savedInstanceState == null) {
            dongBoDiemTrucTuyen();
        }
    }

    private void docDuLieuTruyenVao() {
        Intent yDinh = getIntent();
        tenNguoiChoi = yDinh.getStringExtra(KhoaTruyenDuLieu.TEN_NGUOI_CHOI);
        maNguoiDung = yDinh.getStringExtra(KhoaTruyenDuLieu.MA_NGUOI_DUNG);
        cheDo = yDinh.getStringExtra(KhoaTruyenDuLieu.CHE_DO);
        lyDoKetThuc = yDinh.getStringExtra(KhoaTruyenDuLieu.LY_DO_KET_THUC);
        diemSo = yDinh.getIntExtra(KhoaTruyenDuLieu.DIEM_SO, 0);
        soCauDung = yDinh.getIntExtra(KhoaTruyenDuLieu.SO_CAU_DUNG, 0);

        if (tenNguoiChoi == null) {
            tenNguoiChoi = getString(R.string.nguoi_choi_mac_dinh);
        }
        if (cheDo == null) {
            cheDo = CheDoChoi.DO_CHU;
        }
        if (lyDoKetThuc == null) {
            lyDoKetThuc = LY_DO_DUNG_CUOC_CHOI;
        }
    }

    private void hienThiKetQua() {
        ImageView anhKetQua = findViewById(R.id.anhKetQua);
        TextView tvLoiNhan = findViewById(R.id.tvLoiNhan);
        TextView tvCheDo = findViewById(R.id.tvCheDo);
        TextView tvDiemCuoi = findViewById(R.id.tvDiemCuoi);
        TextView tvSoCauDung = findViewById(R.id.tvSoCauDung);

        tvCheDo.setText(CheDoChoi.layTenHienThi(cheDo));
        tvDiemCuoi.setText(getString(R.string.dinh_dang_diem_cuoi, ThangDiem.dinhDangDiem(diemSo)));
        tvSoCauDung.setText(getString(R.string.dinh_dang_so_cau_dung_vo_tan, soCauDung));

        switch (lyDoKetThuc) {
            case LY_DO_TRA_LOI_SAI:
            case LY_DO_HET_GIO:
                anhKetQua.setImageResource(R.drawable.ic_co_gang);
                int mauLoiNhan = LY_DO_HET_GIO.equals(lyDoKetThuc)
                        ? R.string.het_gio_o_cau : R.string.sai_o_cau;
                tvLoiNhan.setText(getString(mauLoiNhan, soCauDung + 1));
                break;
            default:
                anhKetQua.setImageResource(R.drawable.ic_chot_diem);
                tvLoiNhan.setText(R.string.loi_nhan_dung_cuoc_choi);
                break;
        }
    }

    private void ganSuKien() {
        Button btnChoiLai = findViewById(R.id.btnChoiLai);
        Button btnXemBangXepHang = findViewById(R.id.btnXemBangXepHang);
        Button btnVeTrangChu = findViewById(R.id.btnVeTrangChu);

        btnChoiLai.setOnClickListener(khung -> {
            Intent yDinh = new Intent(this, ManHinhChoiGame.class);
            yDinh.putExtra(KhoaTruyenDuLieu.TEN_NGUOI_CHOI, tenNguoiChoi);
            yDinh.putExtra(KhoaTruyenDuLieu.MA_NGUOI_DUNG, maNguoiDung);
            yDinh.putExtra(KhoaTruyenDuLieu.CHE_DO, cheDo);
            startActivity(yDinh);
            finish();
        });

        btnXemBangXepHang.setOnClickListener(khung -> {
            Intent yDinh = new Intent(this, ManHinhBangXepHang.class);
            yDinh.putExtra(KhoaTruyenDuLieu.CHE_DO, cheDo);
            startActivity(yDinh);
        });

        btnVeTrangChu.setOnClickListener(khung -> finish());
    }

    private void dongBoDiemTrucTuyen() {
        if (maNguoiDung == null) {
            return;
        }
        TextView tvDongBo = findViewById(R.id.tvDongBo);
        tvDongBo.setVisibility(View.VISIBLE);
        tvDongBo.setText(R.string.dong_bo_dang_gui);
        tvDongBo.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_dang_gui, 0, 0, 0);

        BangXepHangTrucTuyen.capNhatKyLuc(this, maNguoiDung, tenNguoiChoi, cheDo, diemSo,
                laKyLucMoi -> {
                    tvDongBo.setCompoundDrawablesRelativeWithIntrinsicBounds(
                            laKyLucMoi ? R.drawable.ic_ky_luc : R.drawable.ic_da_luu, 0, 0, 0);
                    tvDongBo.setText(laKyLucMoi ? R.string.dong_bo_ky_luc_moi : R.string.dong_bo_chua_pha_ky_luc);
                    tvDongBo.setTextColor(ContextCompat.getColor(this,
                            laKyLucMoi ? R.color.mau_vang : R.color.mau_chu_phu));
                },
                loi -> {
                    tvDongBo.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_canh_bao, 0, 0, 0);
                    tvDongBo.setText(getString(R.string.dong_bo_that_bai,
                            BangXepHangTrucTuyen.moTaLoi(this, loi)));
                    tvDongBo.setTextColor(ContextCompat.getColor(this, R.color.mau_sai));
                });
    }
}
