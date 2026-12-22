package com.example.btl.bangxephang;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.btl.R;
import com.example.btl.dulieu.BangXepHangTrucTuyen;
import com.example.btl.dulieu.CoSoDuLieu;
import com.example.btl.tienich.KhoaTruyenDuLieu;
import com.example.btl.tienich.TienIchAnhDaiDien;
import com.example.btl.trochoi.CheDoChoi;
import com.example.btl.trochoi.ThangDiem;
import com.example.btl.xacthuc.TienIchXacThuc;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.List;

/**
 * Màn hình bảng xếp hạng Top 5, bố cục theo các app game thật:
 * - Tab nguồn dữ liệu: Trực tuyến (Cloud Firestore, cập nhật tức thì) / Trên máy (SQLite).
 * - Chip lọc chế độ: Tất cả / Leo thang / Đuổi hình.
 * - Bục vinh danh Top 3, các hạng sau dạng danh sách.
 * - Thẻ "Bạn" ghim cuối màn hình: hạng và kỷ lục của chính người chơi, kể cả khi chưa vào Top 5.
 * - Dòng phụ dưới tiêu đề cho biết đang xem dữ liệu trực tiếp, lưu tạm hay trên máy.
 */
public class ManHinhBangXepHang extends AppCompatActivity {

    // =====================================================================
    // 1. THÀNH PHẦN GIAO DIỆN
    // =====================================================================
    private MaterialToolbar thanhTieuDe;
    private TabLayout tabNguon;
    private ChipGroup nhomLocCheDo;
    private RecyclerView rvBangXepHang;
    private CircularProgressIndicator pbDangTai;
    private BoDieuHopBangXepHang boDieuHop;

    // Trạng thái trống / lỗi
    private View khungTrangThai;
    private ImageView ivTrangThai;
    private TextView tvTieuDeTrangThai;
    private TextView tvMoTaTrangThai;
    private MaterialButton btnThuLai;

    // Thẻ "Bạn"
    private View theCuaBan;
    private TextView tvHangCuaBan;
    private TextView tvAnhCuaBan;
    private TextView tvTenCuaBan;
    private TextView tvMoTaCuaBan;
    private TextView tvDiemCuaBan;

    // =====================================================================
    // 2. TRẠNG THÁI
    // =====================================================================
    private static final int CHUA_TAI_DIEM = Integer.MIN_VALUE;

    private FirebaseUser nguoiDung;
    private boolean dangXemTrucTuyen = true;
    private String cheDoDangLoc = CheDoChoi.TAT_CA;
    private ListenerRegistration langNgheTrucTuyen;
    private int maLanTai = 0;          // Bỏ qua kết quả của lần tải cũ khi đổi bộ lọc liên tục
    private boolean daChayHieuUng;     // Hiệu ứng trượt lên chỉ chạy một lần mỗi lần tải
    private int diemNgoaiTopDaTai = CHUA_TAI_DIEM; // Kỷ lục của bạn khi chưa vào Top 5 (đọc 1 lần)

    // =====================================================================
    // 3. VÒNG ĐỜI ACTIVITY
    // =====================================================================
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.man_hinh_bang_xep_hang);

        nguoiDung = FirebaseAuth.getInstance().getCurrentUser();
        anhXaGiaoDien();
        caiDatDanhSach();
        chonBoLocBanDau();
        ganSuKien();
    }

    @Override
    protected void onStart() {
        super.onStart();
        taiBangXepHang();
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Ngừng lắng nghe Firestore khi rời màn hình để tiết kiệm pin và lượt đọc
        huyLangNgheTrucTuyen();
    }

    // =====================================================================
    // 4. KHỞI TẠO
    // =====================================================================
    private void anhXaGiaoDien() {
        thanhTieuDe = findViewById(R.id.thanhTieuDe);
        tabNguon = findViewById(R.id.tabNguon);
        nhomLocCheDo = findViewById(R.id.nhomLocCheDo);
        rvBangXepHang = findViewById(R.id.rvBangXepHang);
        pbDangTai = findViewById(R.id.pbDangTai);

        khungTrangThai = findViewById(R.id.khungTrangThai);
        ivTrangThai = findViewById(R.id.ivTrangThai);
        tvTieuDeTrangThai = findViewById(R.id.tvTieuDeTrangThai);
        tvMoTaTrangThai = findViewById(R.id.tvMoTaTrangThai);
        btnThuLai = findViewById(R.id.btnThuLai);

        theCuaBan = findViewById(R.id.theCuaBan);
        tvHangCuaBan = findViewById(R.id.tvHangCuaBan);
        tvAnhCuaBan = findViewById(R.id.tvAnhCuaBan);
        tvTenCuaBan = findViewById(R.id.tvTenCuaBan);
        tvMoTaCuaBan = findViewById(R.id.tvMoTaCuaBan);
        tvDiemCuaBan = findViewById(R.id.tvDiemCuaBan);
    }

    private void caiDatDanhSach() {
        boDieuHop = new BoDieuHopBangXepHang(nguoiDung != null ? nguoiDung.getUid() : null);
        rvBangXepHang.setLayoutManager(new LinearLayoutManager(this));
        rvBangXepHang.setAdapter(boDieuHop);
    }

    /** Nếu mở từ màn hình kết quả thì chọn sẵn bộ lọc theo chế độ vừa chơi. */
    private void chonBoLocBanDau() {
        String cheDoBanDau = getIntent().getStringExtra(KhoaTruyenDuLieu.CHE_DO);
        if (CheDoChoi.DO_CHU.equals(cheDoBanDau)) {
            cheDoDangLoc = CheDoChoi.DO_CHU;
            nhomLocCheDo.check(R.id.chipLeoThang);
        } else if (CheDoChoi.DUOI_HINH.equals(cheDoBanDau)) {
            cheDoDangLoc = CheDoChoi.DUOI_HINH;
            nhomLocCheDo.check(R.id.chipDuoiHinh);
        } else {
            cheDoDangLoc = CheDoChoi.TAT_CA;
            nhomLocCheDo.check(R.id.chipTatCa);
        }
    }

    private void ganSuKien() {
        thanhTieuDe.setNavigationOnClickListener(khung -> finish());

        tabNguon.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                dangXemTrucTuyen = tab.getPosition() == 0;
                taiBangXepHang();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                rvBangXepHang.smoothScrollToPosition(0);
            }
        });

        nhomLocCheDo.setOnCheckedStateChangeListener((nhom, danhSachId) -> {
            if (danhSachId.isEmpty()) {
                return;
            }
            int idChip = danhSachId.get(0);
            if (idChip == R.id.chipLeoThang) {
                cheDoDangLoc = CheDoChoi.DO_CHU;
            } else if (idChip == R.id.chipDuoiHinh) {
                cheDoDangLoc = CheDoChoi.DUOI_HINH;
            } else {
                cheDoDangLoc = CheDoChoi.TAT_CA;
            }
            taiBangXepHang();
        });

        btnThuLai.setOnClickListener(nut -> taiBangXepHang());
    }

    // =====================================================================
    // 5. TẢI DỮ LIỆU TỪ HAI NGUỒN
    // =====================================================================
    private void taiBangXepHang() {
        huyLangNgheTrucTuyen();
        final int lanTai = ++maLanTai;
        daChayHieuUng = false;
        diemNgoaiTopDaTai = CHUA_TAI_DIEM;
        hienDangTai();

        if (dangXemTrucTuyen) {
            langNgheTrucTuyen = BangXepHangTrucTuyen.langNgheTop5(cheDoDangLoc,
                    (danhSach, dangNgoaiTuyen) -> {
                        if (lanTai != maLanTai) {
                            return;
                        }
                        if (dangNgoaiTuyen) {
                            datDongPhu(R.string.phu_de_ngoai_tuyen, R.color.mau_cam);
                        } else {
                            datDongPhu(R.string.phu_de_truc_tiep, R.color.mau_truc_tiep);
                        }
                        hienThiDanhSach(danhSach, lanTai);
                    },
                    loi -> {
                        if (lanTai == maLanTai) {
                            hienThiLoi(BangXepHangTrucTuyen.moTaLoi(this, loi));
                        }
                    });
        } else {
            CoSoDuLieu.layThucThe(this).layTop5BatDongBo(cheDoDangLoc, danhSach -> {
                if (lanTai != maLanTai || isFinishing() || isDestroyed()) {
                    return;
                }
                datDongPhu(R.string.nguon_tren_may, 0);
                hienThiDanhSach(danhSach, lanTai);
            });
        }
    }

    private void huyLangNgheTrucTuyen() {
        if (langNgheTrucTuyen != null) {
            langNgheTrucTuyen.remove();
            langNgheTrucTuyen = null;
        }
    }

    // =====================================================================
    // 6. HIỂN THỊ CÁC TRẠNG THÁI: ĐANG TẢI / CÓ DỮ LIỆU / TRỐNG / LỖI
    // =====================================================================
    private void hienDangTai() {
        pbDangTai.setVisibility(View.VISIBLE);
        rvBangXepHang.setVisibility(View.GONE);
        khungTrangThai.setVisibility(View.GONE);
    }

    private void hienThiDanhSach(List<BanGhiDiem> danhSach, int lanTai) {
        pbDangTai.setVisibility(View.GONE);
        boDieuHop.capNhatDanhSach(danhSach);

        if (danhSach.isEmpty()) {
            rvBangXepHang.setVisibility(View.GONE);
            hienKhungTrangThai(R.drawable.ic_cup, R.string.tieu_de_bang_trong,
                    getString(R.string.thong_bao_chua_co_diem), false);
        } else {
            khungTrangThai.setVisibility(View.GONE);
            rvBangXepHang.setVisibility(View.VISIBLE);
            if (!daChayHieuUng) {
                rvBangXepHang.scheduleLayoutAnimation();
                daChayHieuUng = true;
            }
        }
        capNhatTheCuaBan(danhSach, lanTai);
    }

    private void hienThiLoi(String moTaLoi) {
        pbDangTai.setVisibility(View.GONE);
        boDieuHop.capNhatDanhSach(null);
        rvBangXepHang.setVisibility(View.GONE);
        theCuaBan.setVisibility(View.GONE);
        thanhTieuDe.setSubtitle(null);
        hienKhungTrangThai(R.drawable.ic_mat_ket_noi, R.string.tieu_de_loi_bang, moTaLoi, true);
    }

    private void hienKhungTrangThai(@DrawableRes int idBieuTuong, @StringRes int idTieuDe,
                                    String moTa, boolean coNutThuLai) {
        ivTrangThai.setImageResource(idBieuTuong);
        tvTieuDeTrangThai.setText(idTieuDe);
        tvMoTaTrangThai.setText(moTa);
        btnThuLai.setVisibility(coNutThuLai ? View.VISIBLE : View.GONE);
        khungTrangThai.setVisibility(View.VISIBLE);
    }

    /** Dòng phụ dưới tiêu đề, có chấm màu phía trước (0 = không có chấm). */
    private void datDongPhu(@StringRes int idNoiDung, @ColorRes int idMauCham) {
        SpannableStringBuilder dongPhu = new SpannableStringBuilder();
        if (idMauCham != 0) {
            dongPhu.append("● ");
            dongPhu.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, idMauCham)),
                    0, 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        dongPhu.append(getString(idNoiDung));
        thanhTieuDe.setSubtitle(dongPhu);
    }

    // =====================================================================
    // 7. THẺ "BẠN": HẠNG VÀ KỶ LỤC CỦA CHÍNH NGƯỜI CHƠI
    // =====================================================================
    private void capNhatTheCuaBan(List<BanGhiDiem> danhSach, int lanTai) {
        if (nguoiDung == null || danhSach.isEmpty()) {
            theCuaBan.setVisibility(View.GONE);
            return;
        }
        String maCuaBan = nguoiDung.getUid();
        String tenCuaBan = TienIchXacThuc.layTenNguoiChoi(this, nguoiDung);
        TienIchAnhDaiDien.ganAnhDaiDien(tvAnhCuaBan, tenCuaBan, maCuaBan, true, TienIchAnhDaiDien.KHONG_VIEN);
        tvTenCuaBan.setText(getString(R.string.dinh_dang_ten_cua_ban, tenCuaBan));
        theCuaBan.setVisibility(View.VISIBLE);

        // Đã có trong Top 5: lấy luôn hạng và điểm từ danh sách
        for (int i = 0; i < danhSach.size(); i++) {
            BanGhiDiem banGhi = danhSach.get(i);
            if (maCuaBan.equals(banGhi.layMaNguoiDung())) {
                tvHangCuaBan.setText(String.valueOf(i + 1));
                tvMoTaCuaBan.setText(getString(R.string.mo_ta_hang_cua_ban, i + 1,
                        CheDoChoi.layTenHienThi(banGhi.layCheDo())));
                tvDiemCuaBan.setText(getString(R.string.dinh_dang_diem_cuoi,
                        ThangDiem.dinhDangDiem(banGhi.layDiemCaoNhat())));
                return;
            }
        }

        // Chưa vào Top 5: đọc kỷ lục riêng của bạn (chỉ một lần cho mỗi lần tải)
        tvHangCuaBan.setText("–");
        if (diemNgoaiTopDaTai != CHUA_TAI_DIEM) {
            ganDiemNgoaiTop(diemNgoaiTopDaTai);
            return;
        }
        tvMoTaCuaBan.setText(R.string.mo_ta_ngoai_top);
        tvDiemCuaBan.setText("");
        if (dangXemTrucTuyen) {
            BangXepHangTrucTuyen.layDiemCuaToi(maCuaBan, cheDoDangLoc, diem -> {
                if (lanTai == maLanTai && !isFinishing()) {
                    ganDiemNgoaiTop(diem);
                }
            });
        } else {
            CoSoDuLieu.layThucThe(this).layKyLucBatDongBo(maCuaBan, (kyLucLeoThang, kyLucDuoiHinh) -> {
                if (lanTai != maLanTai || isFinishing()) {
                    return;
                }
                if (CheDoChoi.DO_CHU.equals(cheDoDangLoc)) {
                    ganDiemNgoaiTop(kyLucLeoThang);
                } else if (CheDoChoi.DUOI_HINH.equals(cheDoDangLoc)) {
                    ganDiemNgoaiTop(kyLucDuoiHinh);
                } else {
                    ganDiemNgoaiTop(Math.max(kyLucLeoThang, kyLucDuoiHinh));
                }
            });
        }
    }

    /** @param diem kỷ lục của bạn ở bộ lọc đang xem; -1 nếu chưa chơi. */
    private void ganDiemNgoaiTop(int diem) {
        diemNgoaiTopDaTai = diem;
        if (diem < 0) {
            tvMoTaCuaBan.setText(R.string.thong_bao_chua_co_diem);
            tvDiemCuaBan.setText("–");
        } else {
            tvMoTaCuaBan.setText(R.string.mo_ta_ngoai_top);
            tvDiemCuaBan.setText(getString(R.string.dinh_dang_diem_cuoi, ThangDiem.dinhDangDiem(diem)));
        }
    }
}
