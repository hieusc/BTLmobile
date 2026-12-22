package com.example.btl.trochoi;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.btl.R;
import com.example.btl.ketqua.ManHinhKetQua;
import com.example.btl.tienich.HinhGoiY;
import com.example.btl.tienich.KhoaTruyenDuLieu;
import com.example.btl.tienich.QuanLyAmThanh;
import com.example.btl.tienich.TienIchAnhDaiDien;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

/** Hai chế độ dùng chung quy trình chọn đáp án, công bố và lưu điểm. */
public class ManHinhChoiGame extends AppCompatActivity {

    // =====================================================================
    // 1. HẰNG SỐ
    // =====================================================================
    private static final long THOI_GIAN_CAU_LEO_THANG_MS = 30_000L;
    private static final long THOI_GIAN_CAU_DUOI_HINH_MS = 20_000L;
    private static final long CHU_KY_CAP_NHAT_MS = 100L;
    private static final long NGUONG_CANH_BAO_MS = 5_000L;
    private static final long TRE_KHOA_MS = 600L;
    private static final long TRE_CHUYEN_CAU_MS = 1_800L;

    private static final int DIEM_CO_BAN_DUOI_HINH = 10;
    private static final int DIEM_THUONG_CHUOI = 5;
    private static final int CHUOI_BAT_DAU_THUONG = 3;

    private static final int GIAI_DOAN_CHO_TRA_LOI = 0;
    private static final int GIAI_DOAN_DA_KHOA = 1;
    private static final int GIAI_DOAN_DA_CONG_BO = 2;

    private static final int NUT_MAC_DINH = 0;
    private static final int NUT_DANG_KHOA = 1;
    private static final int NUT_DUNG = 2;
    private static final int NUT_SAI = 3;

    private static final String[] NHAN_DAP_AN = {"A", "B", "C", "D"};

    // =====================================================================
    // 2. THÀNH PHẦN GIAO DIỆN
    // =====================================================================
    private TextView tvTienDo;
    private TextView tvDiem;
    private Button btnDungCuocChoi;
    private HorizontalScrollView cuonThangDiem;
    private LinearLayout khungThangDiem;
    private ProgressBar pbThoiGian;
    private TextView tvThoiGian;
    private TextView tvChuDe;
    private TextView tvNhanCauHoi;
    private ImageView ivHinhAnh;
    private TextView tvCauHoi;
    private final MaterialButton[] nutDapAn = new MaterialButton[CauHoi.SO_LUA_CHON];

    // =====================================================================
    // 3. TRẠNG THÁI LƯỢT CHƠI
    // =====================================================================
    private String tenNguoiChoi;
    private String maNguoiDung;
    private String cheDo;
    private boolean laLeoThang;
    private long thoiGianMoiCauMs;

    private List<CauHoi> danhSachCauHoi;
    private LichSuCauHoi lichSuCauHoi;
    private int chiSoHienTai = 0;
    private int diemSo = 0;
    private int soCauDung = 0;
    private int chuoiDungLienTiep = 0;
    private int diemCauVuaRoi = 0;

    private int giaiDoan = GIAI_DOAN_CHO_TRA_LOI;
    private int viTriDaChon = -1; // -1: hết giờ mà chưa chọn
    private boolean traLoiDung = false;
    private long thoiGianConLaiMs;

    private boolean daKetThuc = false;
    private boolean dangMoHopThoai = false;

    private CountDownTimer boDemThoiGian;
    private final Handler boXuLyTre = new Handler(Looper.getMainLooper());
    private QuanLyAmThanh quanLyAmThanh;

    // =====================================================================
    // 4. VÒNG ĐỜI ACTIVITY
    // =====================================================================
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.man_hinh_choi_game);

        docDuLieuTruyenVao();
        anhXaGiaoDien();
        quanLyAmThanh = new QuanLyAmThanh(this);
        // Mỗi lượt bốc đề ngẫu nhiên, ưu tiên câu chưa gặp ở các lượt trước
        lichSuCauHoi = new LichSuCauHoiTrenMay(this);
        danhSachCauHoi = KhoCauHoi.taoDeThi(cheDo, lichSuCauHoi);

        caiDatTheoCheDo();
        ganSuKien();
        dangKyNutQuayLai();
        hienThiCauHoi();
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Tạm dừng đồng hồ khi rời màn hình hoặc có cuộc gọi đến
        tamDungTatCa();
    }

    @Override
    protected void onResume() {
        super.onResume();
        tiepTucSauTamDung();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        tamDungTatCa();
        if (quanLyAmThanh != null) {
            quanLyAmThanh.giaiPhong();
        }
    }

    // =====================================================================
    // 5. KHỞI TẠO
    // =====================================================================
    private void docDuLieuTruyenVao() {
        Intent yDinh = getIntent();
        tenNguoiChoi = yDinh.getStringExtra(KhoaTruyenDuLieu.TEN_NGUOI_CHOI);
        maNguoiDung = yDinh.getStringExtra(KhoaTruyenDuLieu.MA_NGUOI_DUNG);
        cheDo = yDinh.getStringExtra(KhoaTruyenDuLieu.CHE_DO);
        if (tenNguoiChoi == null || tenNguoiChoi.trim().isEmpty()) {
            tenNguoiChoi = getString(R.string.nguoi_choi_mac_dinh);
        }
        if (cheDo == null) {
            cheDo = CheDoChoi.DO_CHU;
        }
        laLeoThang = CheDoChoi.laLeoThang(cheDo);
        thoiGianMoiCauMs = laLeoThang ? THOI_GIAN_CAU_LEO_THANG_MS : THOI_GIAN_CAU_DUOI_HINH_MS;
    }

    private void anhXaGiaoDien() {
        tvTienDo = findViewById(R.id.tvTienDo);
        tvDiem = findViewById(R.id.tvDiem);
        btnDungCuocChoi = findViewById(R.id.btnDungCuocChoi);
        cuonThangDiem = findViewById(R.id.cuonThangDiem);
        khungThangDiem = findViewById(R.id.khungThangDiem);
        pbThoiGian = findViewById(R.id.pbThoiGian);
        tvThoiGian = findViewById(R.id.tvThoiGian);
        tvChuDe = findViewById(R.id.tvChuDe);
        tvNhanCauHoi = findViewById(R.id.tvNhanCauHoi);
        ivHinhAnh = findViewById(R.id.ivHinhAnh);
        tvCauHoi = findViewById(R.id.tvCauHoi);
        nutDapAn[0] = findViewById(R.id.btnDapAnA);
        nutDapAn[1] = findViewById(R.id.btnDapAnB);
        nutDapAn[2] = findViewById(R.id.btnDapAnC);
        nutDapAn[3] = findViewById(R.id.btnDapAnD);
    }

    /** Leo thang: hiện thang điểm và câu hỏi chữ. Đuổi hình: chỉ hiện khung hình ảnh. */
    private void caiDatTheoCheDo() {
        pbThoiGian.setMax((int) thoiGianMoiCauMs);
        if (laLeoThang) {
            cuonThangDiem.setVisibility(View.VISIBLE);
            ivHinhAnh.setVisibility(View.GONE);
            tvCauHoi.setVisibility(View.VISIBLE);
            taoThangDiem();
        } else {
            cuonThangDiem.setVisibility(View.GONE);
            ivHinhAnh.setVisibility(View.VISIBLE);
            tvCauHoi.setVisibility(View.GONE);
        }
    }

    private void ganSuKien() {
        for (int viTri = 0; viTri < nutDapAn.length; viTri++) {
            final int viTriNut = viTri;
            nutDapAn[viTri].setOnClickListener(khung -> chonDapAn(viTriNut));
        }
        btnDungCuocChoi.setOnClickListener(khung -> hienHopThoaiDungCuocChoi());
    }

    private void dangKyNutQuayLai() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (!daKetThuc) {
                    hienHopThoaiThoat();
                }
            }
        });
    }

    // =====================================================================
    // 6. HIỂN THỊ CÂU HỎI VÀ THANG ĐIỂM
    // =====================================================================
    private void hienThiCauHoi() {
        giaiDoan = GIAI_DOAN_CHO_TRA_LOI;
        viTriDaChon = -1;
        traLoiDung = false;
        thoiGianConLaiMs = thoiGianMoiCauMs;

        CauHoi cauHoi = layCauHienTai();
        if (laLeoThang) {
            tvTienDo.setText(getString(R.string.dinh_dang_cau_hien_tai, chiSoHienTai + 1));
        } else {
            tvTienDo.setText(getString(R.string.dinh_dang_tien_do, chiSoHienTai + 1, danhSachCauHoi.size()));
        }
        capNhatDiemHienThi();
        tvChuDe.setText(cauHoi.layChuDe());
        if (laLeoThang) {
            tvCauHoi.setText(cauHoi.layNoiDung());
            tvNhanCauHoi.setVisibility(View.VISIBLE);
            tvNhanCauHoi.setText(getString(R.string.dinh_dang_gia_tri_cau,
                    ThangDiem.dinhDangDiem(ThangDiem.diemThuong(chiSoHienTai + 1))));
        } else {
            HinhGoiY.ganHinh(ivHinhAnh, cauHoi.layHinhAnh());
            tvNhanCauHoi.setVisibility(View.GONE);
        }
        tvNhanCauHoi.setTextColor(ContextCompat.getColor(this, R.color.mau_vang));

        for (int viTri = 0; viTri < nutDapAn.length; viTri++) {
            nutDapAn[viTri].setClickable(true);
            datTrangThaiNut(viTri, NUT_MAC_DINH);
        }
        btnDungCuocChoi.setEnabled(true);

        if (laLeoThang) {
            capNhatThangDiem();
        }
        capNhatGiaoDienThoiGian(thoiGianConLaiMs);
        batDauDemNguoc(thoiGianConLaiMs);
    }

    private void capNhatDiemHienThi() {
        tvDiem.setText(getString(R.string.dinh_dang_diem_cuoi, ThangDiem.dinhDangDiem(diemSo)));
    }

    /** Tạo các ô bậc thang khởi đầu (chỉ chạy một lần khi vào chế độ Leo thang). */
    private void taoThangDiem() {
        khungThangDiem.removeAllViews();
        themCacBacThangDiem(1, danhSachCauHoi.size());
    }

    /** Nối thêm ô bậc thang khi nạp thêm câu vô tận. */
    private void themCacBacThangDiem(int bacBatDau, int bacKetThuc) {
        for (int bac = bacBatDau; bac <= bacKetThuc; bac++) {
            TextView oBac = new TextView(this);
            oBac.setText(getString(R.string.dinh_dang_bac_thang, bac,
                    ThangDiem.dinhDangDiem(ThangDiem.layDiemCuaBac(bac))));
            oBac.setGravity(Gravity.CENTER);
            oBac.setTextSize(12);
            oBac.setPadding(
                    TienIchAnhDaiDien.doiDpSangPx(this, 12),
                    TienIchAnhDaiDien.doiDpSangPx(this, 6),
                    TienIchAnhDaiDien.doiDpSangPx(this, 12),
                    TienIchAnhDaiDien.doiDpSangPx(this, 6));

            LinearLayout.LayoutParams thamSoBoCuc = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            thamSoBoCuc.setMarginEnd(TienIchAnhDaiDien.doiDpSangPx(this, 6));
            khungThangDiem.addView(oBac, thamSoBoCuc);
        }
    }

    /** Tô màu thang điểm: đã vượt qua (xanh), đang chơi (vàng), chưa tới (tối). */
    private void capNhatThangDiem() {
        int mauVang = ContextCompat.getColor(this, R.color.mau_vang);
        for (int chiSo = 0; chiSo < khungThangDiem.getChildCount(); chiSo++) {
            TextView oBac = (TextView) khungThangDiem.getChildAt(chiSo);

            int mauNen;
            int mauChu;
            if (chiSo < chiSoHienTai) {
                mauNen = ContextCompat.getColor(this, R.color.mau_dung_nhat);
                mauChu = ContextCompat.getColor(this, R.color.mau_trang);
            } else if (chiSo == chiSoHienTai) {
                mauNen = mauVang;
                mauChu = ContextCompat.getColor(this, R.color.mau_nen_dam);
            } else {
                mauNen = ContextCompat.getColor(this, R.color.mau_the);
                mauChu = ContextCompat.getColor(this, R.color.mau_chu_phu);
            }
            int mauVien = ContextCompat.getColor(this, R.color.mau_vien_mo);

            oBac.setBackground(taoNenBoGoc(mauNen, mauVien));
            oBac.setTextColor(mauChu);
            oBac.setTypeface(null, chiSo == chiSoHienTai ? Typeface.BOLD : Typeface.NORMAL);
        }

        // Cuộn để bậc hiện tại nằm giữa màn hình
        cuonThangDiem.post(() -> {
            View oHienTai = khungThangDiem.getChildAt(chiSoHienTai);
            if (oHienTai != null) {
                int viTriCuon = oHienTai.getLeft() - (cuonThangDiem.getWidth() - oHienTai.getWidth()) / 2;
                cuonThangDiem.smoothScrollTo(Math.max(0, viTriCuon), 0);
            }
        });
    }

    // =====================================================================
    // 7. ĐỒNG HỒ ĐẾM NGƯỢC
    // =====================================================================
    private void batDauDemNguoc(long thoiLuongMs) {
        dungDemNguoc();
        boDemThoiGian = new CountDownTimer(thoiLuongMs, CHU_KY_CAP_NHAT_MS) {
            @Override
            public void onTick(long conLaiMs) {
                thoiGianConLaiMs = conLaiMs;
                capNhatGiaoDienThoiGian(conLaiMs);
            }

            @Override
            public void onFinish() {
                boDemThoiGian = null;
                thoiGianConLaiMs = 0L;
                pbThoiGian.setProgress(0);
                tvThoiGian.setText(R.string.het_gio);
                tvThoiGian.setTextColor(ContextCompat.getColor(ManHinhChoiGame.this, R.color.mau_sai));
                xuLyHetGio();
            }
        }.start();
    }

    private void dungDemNguoc() {
        if (boDemThoiGian != null) {
            boDemThoiGian.cancel();
            boDemThoiGian = null;
        }
    }

    private void capNhatGiaoDienThoiGian(long conLaiMs) {
        long soGiayConLai = (conLaiMs + 999L) / 1000L;
        tvThoiGian.setText(getString(R.string.dinh_dang_thoi_gian, soGiayConLai));
        pbThoiGian.setProgress((int) conLaiMs);

        int maMau = conLaiMs <= NGUONG_CANH_BAO_MS ? R.color.mau_sai : R.color.mau_vang;
        int mau = ContextCompat.getColor(this, maMau);
        tvThoiGian.setTextColor(mau);
        pbThoiGian.setProgressTintList(ColorStateList.valueOf(mau));
    }

    // =====================================================================
    // 8. XỬ LÝ TRẢ LỜI: CHỌN → KHÓA → CÔNG BỐ → CÂU TIẾP
    // =====================================================================
    private void chonDapAn(int viTri) {
        if (giaiDoan != GIAI_DOAN_CHO_TRA_LOI || daKetThuc || dangMoHopThoai) {
            return;
        }
        dungDemNguoc();
        viTriDaChon = viTri;
        giaiDoan = GIAI_DOAN_DA_KHOA;

        khoaTatCaNutDapAn();
        datTrangThaiNut(viTri, NUT_DANG_KHOA);
        btnDungCuocChoi.setEnabled(false);
        quanLyAmThanh.khiKhoaDapAn();

        boXuLyTre.postDelayed(this::congBoKetQua, TRE_KHOA_MS);
    }

    private void xuLyHetGio() {
        if (giaiDoan != GIAI_DOAN_CHO_TRA_LOI || daKetThuc) {
            return;
        }
        viTriDaChon = -1;
        giaiDoan = GIAI_DOAN_DA_KHOA;
        khoaTatCaNutDapAn();
        btnDungCuocChoi.setEnabled(false);
        congBoKetQua();
    }

    private void congBoKetQua() {
        if (giaiDoan != GIAI_DOAN_DA_KHOA || daKetThuc) {
            return;
        }
        giaiDoan = GIAI_DOAN_DA_CONG_BO;

        int viTriDung = layCauHienTai().layViTriDapAnDung();
        datTrangThaiNut(viTriDung, NUT_DUNG);
        traLoiDung = viTriDaChon == viTriDung;

        tvNhanCauHoi.setVisibility(View.VISIBLE);
        if (traLoiDung) {
            soCauDung++;
            chuoiDungLienTiep++;
            congDiemKhiDung();
            quanLyAmThanh.khiTraLoiDung();
            tvNhanCauHoi.setText(getString(R.string.dinh_dang_chinh_xac,
                    ThangDiem.dinhDangDiem(diemCauVuaRoi)));
            tvNhanCauHoi.setTextColor(ContextCompat.getColor(this, R.color.mau_truc_tiep));
        } else {
            chuoiDungLienTiep = 0;
            if (viTriDaChon >= 0) {
                datTrangThaiNut(viTriDaChon, NUT_SAI);
                quanLyAmThanh.khiTraLoiSai();
                tvNhanCauHoi.setText(R.string.nhan_tra_loi_sai);
            } else {
                quanLyAmThanh.khiHetGio();
                tvNhanCauHoi.setText(R.string.het_gio);
            }
            tvNhanCauHoi.setTextColor(ContextCompat.getColor(this, R.color.mau_sai));
        }

        capNhatDiemHienThi();
        boXuLyTre.postDelayed(this::buocTiepTheo, TRE_CHUYEN_CAU_MS);
    }

    private void congDiemKhiDung() {
        int giayConLai = (int) ((thoiGianConLaiMs + 999L) / 1000L);
        if (laLeoThang) {
            diemCauVuaRoi = ThangDiem.diemThuong(chiSoHienTai + 1) + giayConLai;
        } else {
            int thuong = chuoiDungLienTiep >= CHUOI_BAT_DAU_THUONG ? DIEM_THUONG_CHUOI : 0;
            diemCauVuaRoi = DIEM_CO_BAN_DUOI_HINH + giayConLai + thuong;
        }
        diemSo += diemCauVuaRoi;
    }

    private void buocTiepTheo() {
        if (daKetThuc) {
            return;
        }
        if (!traLoiDung) {
            // Sai hoặc hết giờ là dừng cuộc chơi ở cả hai chế độ.
            String lyDo = viTriDaChon < 0 ? ManHinhKetQua.LY_DO_HET_GIO : ManHinhKetQua.LY_DO_TRA_LOI_SAI;
            ketThucLuot(lyDo);
            return;
        }
        chiSoHienTai++;
        if (chiSoHienTai < danhSachCauHoi.size()) {
            hienThiCauHoi();
        } else if (laLeoThang) {
            // Chế độ Leo thang vô tận: nạp thêm đợt câu khó mới và nối thêm bậc thang
            int bacBatDau = danhSachCauHoi.size() + 1;
            danhSachCauHoi.addAll(KhoCauHoi.layThemCauLeoThang(lichSuCauHoi));
            themCacBacThangDiem(bacBatDau, danhSachCauHoi.size());
            hienThiCauHoi();
        } else {
            ketThucLuot(ManHinhKetQua.LY_DO_HET_CAU_HOI);
        }
    }

    // =====================================================================
    // 9. HỘP THOẠI: DỪNG CUỘC CHƠI, THOÁT
    // =====================================================================
    private void hienHopThoaiDungCuocChoi() {
        if (giaiDoan != GIAI_DOAN_CHO_TRA_LOI || daKetThuc || dangMoHopThoai) {
            return;
        }
        moHopThoai(new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.tieu_de_dung_cuoc_choi)
                .setMessage(getString(R.string.noi_dung_dung_cuoc_choi, ThangDiem.dinhDangDiem(diemSo)))
                .setPositiveButton(R.string.nut_dung, (hopThoai, nut) ->
                        ketThucLuot(ManHinhKetQua.LY_DO_DUNG_CUOC_CHOI))
                .setNegativeButton(R.string.nut_choi_tiep, null));
    }

    private void hienHopThoaiThoat() {
        if (dangMoHopThoai || daKetThuc) {
            return;
        }
        moHopThoai(new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.tieu_de_thoat_game)
                .setMessage(R.string.noi_dung_thoat_game)
                .setPositiveButton(R.string.nut_thoat, (hopThoai, nut) -> {
                    daKetThuc = true;
                    finish();
                })
                .setNegativeButton(R.string.nut_tiep_tuc, null));
    }

    /** Mọi hộp thoại đều tạm dừng đồng hồ khi mở và chơi tiếp khi đóng. */
    private void moHopThoai(MaterialAlertDialogBuilder boTaoHopThoai) {
        dangMoHopThoai = true;
        tamDungTatCa();
        AlertDialog hopThoai = boTaoHopThoai.create();
        hopThoai.setOnDismissListener(d -> {
            dangMoHopThoai = false;
            tiepTucSauTamDung();
        });
        hopThoai.show();
    }

    // =====================================================================
    // 10. TẠM DỪNG / TIẾP TỤC / KẾT THÚC LƯỢT
    // =====================================================================
    private void tamDungTatCa() {
        dungDemNguoc();
        boXuLyTre.removeCallbacksAndMessages(null);
    }

    /** Chơi tiếp đúng giai đoạn đang dở sau khi quay lại app hoặc đóng hộp thoại. */
    private void tiepTucSauTamDung() {
        if (daKetThuc || dangMoHopThoai) {
            return;
        }
        if (giaiDoan == GIAI_DOAN_CHO_TRA_LOI) {
            if (boDemThoiGian == null) {
                batDauDemNguoc(thoiGianConLaiMs);
            }
        } else if (giaiDoan == GIAI_DOAN_DA_KHOA) {
            congBoKetQua();
        } else {
            buocTiepTheo();
        }
    }

    /** Chuyển sang màn hình kết quả (nơi đồng bộ kỷ lục trực tuyến lên Firestore). */
    private void ketThucLuot(String lyDo) {
        if (daKetThuc) {
            return;
        }
        daKetThuc = true;
        final int diemCuoi = diemSo;
        tamDungTatCa();
        khoaTatCaNutDapAn();

        Intent yDinh = new Intent(this, ManHinhKetQua.class);
        yDinh.putExtra(KhoaTruyenDuLieu.TEN_NGUOI_CHOI, tenNguoiChoi);
        yDinh.putExtra(KhoaTruyenDuLieu.MA_NGUOI_DUNG, maNguoiDung);
        yDinh.putExtra(KhoaTruyenDuLieu.CHE_DO, cheDo);
        yDinh.putExtra(KhoaTruyenDuLieu.DIEM_SO, diemCuoi);
        yDinh.putExtra(KhoaTruyenDuLieu.SO_CAU_DUNG, soCauDung);
        yDinh.putExtra(KhoaTruyenDuLieu.TONG_SO_CAU, laLeoThang ? 0 : danhSachCauHoi.size());
        yDinh.putExtra(KhoaTruyenDuLieu.LY_DO_KET_THUC, lyDo);
        startActivity(yDinh);
        finish();
    }

    // =====================================================================
    // 11. TIỆN ÍCH GIAO DIỆN
    // =====================================================================
    private CauHoi layCauHienTai() {
        return danhSachCauHoi.get(chiSoHienTai);
    }

    // Dùng setClickable(false) thay vì setEnabled(false) để giữ nguyên độ sắc nét của màu nút
    private void khoaTatCaNutDapAn() {
        for (MaterialButton nut : nutDapAn) {
            nut.setClickable(false);
        }
    }

    /** Đổi màu nút đáp án: mặc định (xanh đậm), đang khóa (cam), đúng (xanh lá), sai (đỏ). */
    private void datTrangThaiNut(int viTri, int trangThai) {
        int maMauNen;
        switch (trangThai) {
            case NUT_DANG_KHOA:
                maMauNen = R.color.mau_cam;
                break;
            case NUT_DUNG:
                maMauNen = R.color.mau_dung;
                break;
            case NUT_SAI:
                maMauNen = R.color.mau_sai;
                break;
            default:
                maMauNen = R.color.mau_nut_dap_an;
                break;
        }
        MaterialButton nut = nutDapAn[viTri];
        nut.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, maMauNen)));
        nut.setText(taoNoiDungNut(viTri, layCauHienTai().layLuaChon(viTri), trangThai == NUT_MAC_DINH));
    }

    /** "A:  Hà Nội" — chữ cái đầu được tô vàng khi nút ở trạng thái mặc định. */
    private CharSequence taoNoiDungNut(int viTri, String luaChon, boolean toVangNhan) {
        String nhan = NHAN_DAP_AN[viTri] + ":  ";
        SpannableStringBuilder noiDung = new SpannableStringBuilder(nhan + luaChon);
        noiDung.setSpan(new StyleSpan(Typeface.BOLD), 0, nhan.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        if (toVangNhan) {
            int mauVang = ContextCompat.getColor(this, R.color.mau_vang);
            noiDung.setSpan(new ForegroundColorSpan(mauVang), 0, nhan.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        return noiDung;
    }

    private GradientDrawable taoNenBoGoc(int mauNen, int mauVien) {
        GradientDrawable nen = new GradientDrawable();
        nen.setCornerRadius(TienIchAnhDaiDien.doiDpSangPx(this, 14));
        nen.setColor(mauNen);
        nen.setStroke(TienIchAnhDaiDien.doiDpSangPx(this, 1), mauVien);
        return nen;
    }
}
