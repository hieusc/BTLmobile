package com.example.btl.bangxephang;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.btl.R;
import com.example.btl.tienich.TienIchAnhDaiDien;
import com.example.btl.trochoi.CheDoChoi;
import com.example.btl.trochoi.ThangDiem;

import java.util.ArrayList;
import java.util.List;

/**
 * Bộ điều hợp (Adapter) cho RecyclerView của bảng xếp hạng, có hai loại dòng:
 * - Dòng đầu: bục vinh danh Top 3 (hạng 2 | hạng 1 | hạng 3), giống các app game thật.
 * - Các dòng sau: hạng 4 trở đi, dạng danh sách.
 * Người đang đăng nhập được tô vàng để dễ tìm thấy mình.
 */
public class BoDieuHopBangXepHang extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    // =====================================================================
    // 1. HẰNG SỐ VÀ DỮ LIỆU
    // =====================================================================
    private static final int LOAI_BUC_VINH_DANH = 0;
    private static final int LOAI_DONG = 1;
    private static final int SO_HANG_TREN_BUC = 3;

    private final List<BanGhiDiem> danhSachDiem = new ArrayList<>();
    private final String maNguoiDungHienTai;

    public BoDieuHopBangXepHang(String maNguoiDungHienTai) {
        this.maNguoiDungHienTai = maNguoiDungHienTai;
    }

    public void capNhatDanhSach(List<BanGhiDiem> danhSachMoi) {
        danhSachDiem.clear();
        if (danhSachMoi != null) {
            danhSachDiem.addAll(danhSachMoi);
        }
        notifyDataSetChanged();
    }

    private boolean laCuaBan(BanGhiDiem banGhi) {
        return banGhi != null && maNguoiDungHienTai != null
                && maNguoiDungHienTai.equals(banGhi.layMaNguoiDung());
    }

    // =====================================================================
    // 2. CÁC HÀM BẮT BUỘC CỦA ADAPTER
    // =====================================================================
    @Override
    public int getItemCount() {
        if (danhSachDiem.isEmpty()) {
            return 0;
        }
        return 1 + Math.max(0, danhSachDiem.size() - SO_HANG_TREN_BUC);
    }

    @Override
    public int getItemViewType(int viTri) {
        return viTri == 0 ? LOAI_BUC_VINH_DANH : LOAI_DONG;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup nhomCha, int loaiView) {
        LayoutInflater boTaoView = LayoutInflater.from(nhomCha.getContext());
        if (loaiView == LOAI_BUC_VINH_DANH) {
            return new KhungBucVinhDanh(boTaoView.inflate(R.layout.muc_buc_vinh_danh, nhomCha, false));
        }
        return new KhungDong(boTaoView.inflate(R.layout.dong_bang_xep_hang, nhomCha, false));
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder khung, int viTri) {
        if (khung instanceof KhungBucVinhDanh) {
            ((KhungBucVinhDanh) khung).ganDuLieu(
                    layBanGhi(0), laCuaBan(layBanGhi(0)),
                    layBanGhi(1), laCuaBan(layBanGhi(1)),
                    layBanGhi(2), laCuaBan(layBanGhi(2)));
            return;
        }
        // Dòng thứ viTri (từ 1) ứng với hạng viTri + 3
        BanGhiDiem banGhi = danhSachDiem.get(viTri + SO_HANG_TREN_BUC - 1);
        ((KhungDong) khung).ganDuLieu(banGhi, viTri + SO_HANG_TREN_BUC, laCuaBan(banGhi));
    }

    private BanGhiDiem layBanGhi(int chiSo) {
        return chiSo < danhSachDiem.size() ? danhSachDiem.get(chiSo) : null;
    }

    // =====================================================================
    // 3. BỤC VINH DANH TOP 3
    // =====================================================================
    static class KhungBucVinhDanh extends RecyclerView.ViewHolder {

        private final CotBuc cotHang1;
        private final CotBuc cotHang2;
        private final CotBuc cotHang3;

        KhungBucVinhDanh(@NonNull View khung) {
            super(khung);
            // Hạng 1 ở giữa, cao nhất; hạng 2 bên trái; hạng 3 bên phải
            cotHang1 = new CotBuc(khung.findViewById(R.id.cotHang1), 1, 80, 112, R.color.mau_vang);
            cotHang2 = new CotBuc(khung.findViewById(R.id.cotHang2), 2, 64, 84, R.color.mau_bac);
            cotHang3 = new CotBuc(khung.findViewById(R.id.cotHang3), 3, 64, 64, R.color.mau_dong);
        }

        void ganDuLieu(BanGhiDiem hang1, boolean hang1LaBan,
                       BanGhiDiem hang2, boolean hang2LaBan,
                       BanGhiDiem hang3, boolean hang3LaBan) {
            cotHang1.ganDuLieu(hang1, hang1LaBan);
            cotHang2.ganDuLieu(hang2, hang2LaBan);
            cotHang3.ganDuLieu(hang3, hang3LaBan);
        }
    }

    /** Một cột trên bục: kích thước ảnh, chiều cao khối bục và màu huy chương tùy theo hạng. */
    static class CotBuc {

        private final View cot;
        private final ImageView ivVuongMien;
        private final TextView tvAnhDaiDien;
        private final TextView tvTenNguoiChoi;
        private final TextView tvDiemSo;
        private final TextView tvKhoiBuc;
        private final int thuHang;
        private final int mauHuyChuong;

        CotBuc(View cot, int thuHang, int kichThuocAnhDp, int chieuCaoBucDp, @ColorRes int idMauHuyChuong) {
            this.cot = cot;
            this.thuHang = thuHang;
            Context nguCanh = cot.getContext();
            mauHuyChuong = ContextCompat.getColor(nguCanh, idMauHuyChuong);

            ivVuongMien = cot.findViewById(R.id.ivVuongMien);
            tvAnhDaiDien = cot.findViewById(R.id.tvAnhDaiDien);
            tvTenNguoiChoi = cot.findViewById(R.id.tvTenNguoiChoi);
            tvDiemSo = cot.findViewById(R.id.tvDiemSo);
            tvKhoiBuc = cot.findViewById(R.id.tvKhoiBuc);

            ViewGroup.LayoutParams thamSoAnh = tvAnhDaiDien.getLayoutParams();
            thamSoAnh.width = TienIchAnhDaiDien.doiDpSangPx(nguCanh, kichThuocAnhDp);
            thamSoAnh.height = thamSoAnh.width;
            tvAnhDaiDien.setLayoutParams(thamSoAnh);
            tvAnhDaiDien.setTextSize(thuHang == 1 ? 30 : 24);

            ViewGroup.LayoutParams thamSoBuc = tvKhoiBuc.getLayoutParams();
            thamSoBuc.height = TienIchAnhDaiDien.doiDpSangPx(nguCanh, chieuCaoBucDp);
            tvKhoiBuc.setLayoutParams(thamSoBuc);
            tvKhoiBuc.setText(String.valueOf(thuHang));
            tvKhoiBuc.setTextColor(mauHuyChuong);

            ivVuongMien.setVisibility(thuHang == 1 ? View.VISIBLE : View.GONE);
        }

        void ganDuLieu(BanGhiDiem banGhi, boolean laBan) {
            Context nguCanh = cot.getContext();
            if (banGhi == null) {
                TienIchAnhDaiDien.ganAnhTrong(tvAnhDaiDien, mauHuyChuong);
                tvTenNguoiChoi.setText(R.string.cho_trong);
                tvTenNguoiChoi.setTextColor(ContextCompat.getColor(nguCanh, R.color.mau_chu_phu));
                tvDiemSo.setVisibility(View.INVISIBLE); // giữ chỗ để ba cột thẳng hàng
                cot.setContentDescription(null);
                return;
            }

            String ten = banGhi.layTenNguoiChoi();
            String diem = ThangDiem.dinhDangDiem(banGhi.layDiemCaoNhat());
            TienIchAnhDaiDien.ganAnhDaiDien(tvAnhDaiDien, ten, banGhi.layMaNguoiDung(), laBan, mauHuyChuong);
            tvTenNguoiChoi.setText(ten);
            tvTenNguoiChoi.setTextColor(ContextCompat.getColor(nguCanh,
                    laBan ? R.color.mau_vang : R.color.mau_chu_chinh));
            tvDiemSo.setText(nguCanh.getString(R.string.dinh_dang_diem_cuoi, diem));
            tvDiemSo.setVisibility(View.VISIBLE);
            cot.setContentDescription(nguCanh.getString(R.string.nd_hang_tren_buc, thuHang, ten, diem));
        }
    }

    // =====================================================================
    // 4. DÒNG XẾP HẠNG TỪ HẠNG 4 TRỞ ĐI
    // =====================================================================
    static class KhungDong extends RecyclerView.ViewHolder {

        private final TextView tvHang;
        private final TextView tvAnhDaiDien;
        private final TextView tvTenNguoiChoi;
        private final TextView tvTenCheDo;
        private final TextView tvDiemSo;

        KhungDong(@NonNull View khungDong) {
            super(khungDong);
            tvHang = khungDong.findViewById(R.id.tvHang);
            tvAnhDaiDien = khungDong.findViewById(R.id.tvAnhDaiDien);
            tvTenNguoiChoi = khungDong.findViewById(R.id.tvTenNguoiChoi);
            tvTenCheDo = khungDong.findViewById(R.id.tvTenCheDo);
            tvDiemSo = khungDong.findViewById(R.id.tvDiemSo);
        }

        void ganDuLieu(BanGhiDiem banGhi, int thuHang, boolean laBan) {
            Context nguCanh = itemView.getContext();
            String ten = banGhi.layTenNguoiChoi();

            itemView.setBackgroundResource(laBan ? R.drawable.nen_dong_cua_ban : R.drawable.nen_dong_xep_hang);
            tvHang.setText(String.valueOf(thuHang));
            tvHang.setTextColor(ContextCompat.getColor(nguCanh, laBan ? R.color.mau_vang : R.color.mau_chu_phu));
            TienIchAnhDaiDien.ganAnhDaiDien(tvAnhDaiDien, ten, banGhi.layMaNguoiDung(), laBan,
                    TienIchAnhDaiDien.KHONG_VIEN);
            tvTenNguoiChoi.setText(laBan ? nguCanh.getString(R.string.dinh_dang_ten_cua_ban, ten) : ten);
            tvTenNguoiChoi.setTextColor(ContextCompat.getColor(nguCanh,
                    laBan ? R.color.mau_vang : R.color.mau_chu_chinh));
            tvTenCheDo.setText(CheDoChoi.layTenHienThi(banGhi.layCheDo()));
            tvDiemSo.setText(nguCanh.getString(R.string.dinh_dang_diem_cuoi,
                    ThangDiem.dinhDangDiem(banGhi.layDiemCaoNhat())));
        }
    }
}
