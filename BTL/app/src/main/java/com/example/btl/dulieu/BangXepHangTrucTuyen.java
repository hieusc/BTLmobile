package com.example.btl.dulieu;

import android.app.Activity;
import android.content.Context;

import com.example.btl.R;
import com.example.btl.bangxephang.BanGhiDiem;
import com.example.btl.trochoi.CheDoChoi;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.MetadataChanges;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.SetOptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BangXepHangTrucTuyen {

    private static final String BO_SUU_TAP = "bang_xep_hang";
    private static final String BO_SUU_TAP_TEN = "ten_nguoi_choi";
    private static final String TRUONG_MA_NGUOI_DUNG = "maNguoiDung";
    private static final String TRUONG_TEN_HIEN_THI = "tenHienThi";
    private static final String TRUONG_TEN = "tenNguoiChoi";
    private static final String TRUONG_DIEM_LEO_THANG = "diemLeoThang";
    private static final String TRUONG_THOI_GIAN_LEO_THANG = "thoiGianLeoThang";
    private static final String TRUONG_DIEM_DUOI_HINH = "diemDuoiHinh";
    private static final String TRUONG_THOI_GIAN_DUOI_HINH = "thoiGianDuoiHinh";
    private static final String TRUONG_DIEM_CAO_NHAT = "diemCaoNhat";
    private static final String TRUONG_CHE_DO_CAO_NHAT = "cheDoCaoNhat";
    private static final String TRUONG_THOI_GIAN_CAO_NHAT = "thoiGianCaoNhat";

    private static final int SO_NGUOI_TOP = 5;
    private static final int DO_DAI_TEN_TOI_DA = 20;

    private static final class TenDaTonTaiException extends RuntimeException {
    }

    public interface KhiDongBoXong {
        void khiXong(boolean laKyLucMoi);
    }

    public interface KhiCoDiemCuaToi {
        void khiCoDiem(int diem);
    }

    public interface KhiCoKyLuc {
        void khiCoKyLuc(int kyLucLeoThang, int kyLucDuoiHinh);
    }

    public interface KhiCoDuLieu {
        void khiCoDuLieu(List<BanGhiDiem> danhSach, boolean dangNgoaiTuyen);
    }

    public interface KhiKiemTraTen {
        void khiKetQua(boolean daTonTai);
    }

    public interface KhiThanhCong {
        void khiXong();
    }

    public interface KhiTrungTen {
        void khiTrung();
    }

    public interface KhiLoi {
        void khiLoi(Exception loi);
    }

    private BangXepHangTrucTuyen() {
    }

    public static void kiemTraTenTonTai(Activity manHinh, String ten,
                                        KhiKiemTraTen khiKetQua, KhiLoi khiLoi) {
        String maTen = chuanHoaMaTen(ten);
        FirebaseFirestore.getInstance()
                .collection(BO_SUU_TAP_TEN)
                .document(maTen)
                .get()
                .addOnSuccessListener(manHinh, taiLieu -> khiKetQua.khiKetQua(taiLieu.exists()))
                .addOnFailureListener(manHinh, khiLoi::khiLoi);
    }

    public static void giuTenKhiDangKy(Activity manHinh, String maNguoiDung, String ten,
                                       KhiThanhCong khiXong, KhiTrungTen khiTrung, KhiLoi khiLoi) {
        FirebaseFirestore csdl = FirebaseFirestore.getInstance();
        String tenSach = catNganTen(ten);
        String maTen = chuanHoaMaTen(tenSach);

        csdl.collection(BO_SUU_TAP)
                .get()
                .addOnSuccessListener(manHinh, ketQua -> {
                    for (DocumentSnapshot taiLieu : ketQua.getDocuments()) {
                        if (!maNguoiDung.equals(taiLieu.getId())) {
                            String tenKhac = taiLieu.getString(TRUONG_TEN);
                            if (tenKhac != null && maTen.equals(chuanHoaMaTen(tenKhac))) {
                                khiTrung.khiTrung();
                                return;
                            }
                        }
                    }
                    DocumentReference docTen = csdl.collection(BO_SUU_TAP_TEN).document(maTen);
                    csdl.runTransaction(giaoDich -> {
                                DocumentSnapshot hienCo = giaoDich.get(docTen);
                                if (hienCo.exists() && !maNguoiDung.equals(hienCo.getString(TRUONG_MA_NGUOI_DUNG))) {
                                    throw new TenDaTonTaiException();
                                }
                                Map<String, Object> duLieuTen = new HashMap<>();
                                duLieuTen.put(TRUONG_MA_NGUOI_DUNG, maNguoiDung);
                                duLieuTen.put(TRUONG_TEN_HIEN_THI, tenSach);
                                giaoDich.set(docTen, duLieuTen);
                                return null;
                            })
                            .addOnSuccessListener(manHinh, v -> khiXong.khiXong())
                            .addOnFailureListener(manHinh, loi -> xuLyLoiTen(loi, khiTrung, khiLoi));
                })
                .addOnFailureListener(manHinh, khiLoi::khiLoi);
    }

    public static void doiTenNguoiChoi(Activity manHinh, String maNguoiDung, String tenCu, String tenMoi,
                                       KhiThanhCong khiXong, KhiTrungTen khiTrung, KhiLoi khiLoi) {
        FirebaseFirestore csdl = FirebaseFirestore.getInstance();
        String tenSach = catNganTen(tenMoi);
        String maTenMoi = chuanHoaMaTen(tenSach);
        String maTenCu = chuanHoaMaTen(tenCu);

        csdl.collection(BO_SUU_TAP)
                .get()
                .addOnSuccessListener(manHinh, ketQua -> {
                    for (DocumentSnapshot taiLieu : ketQua.getDocuments()) {
                        if (!maNguoiDung.equals(taiLieu.getId())) {
                            String tenKhac = taiLieu.getString(TRUONG_TEN);
                            if (tenKhac != null && maTenMoi.equals(chuanHoaMaTen(tenKhac))) {
                                khiTrung.khiTrung();
                                return;
                            }
                        }
                    }
                    DocumentReference docTenMoi = csdl.collection(BO_SUU_TAP_TEN).document(maTenMoi);
                    DocumentReference docTenCu = csdl.collection(BO_SUU_TAP_TEN).document(maTenCu);
                    DocumentReference docBangXepHang = csdl.collection(BO_SUU_TAP).document(maNguoiDung);

                    csdl.runTransaction(giaoDich -> {
                                DocumentSnapshot snapTenMoi = giaoDich.get(docTenMoi);
                                DocumentSnapshot snapTenCu = maTenCu.equals(maTenMoi) ? null : giaoDich.get(docTenCu);
                                DocumentSnapshot snapBangXepHang = giaoDich.get(docBangXepHang);

                                if (snapTenMoi.exists()
                                        && !maNguoiDung.equals(snapTenMoi.getString(TRUONG_MA_NGUOI_DUNG))) {
                                    throw new TenDaTonTaiException();
                                }
                                if (snapTenCu != null && snapTenCu.exists()
                                        && maNguoiDung.equals(snapTenCu.getString(TRUONG_MA_NGUOI_DUNG))) {
                                    giaoDich.delete(docTenCu);
                                }
                                Map<String, Object> duLieuTen = new HashMap<>();
                                duLieuTen.put(TRUONG_MA_NGUOI_DUNG, maNguoiDung);
                                duLieuTen.put(TRUONG_TEN_HIEN_THI, tenSach);
                                giaoDich.set(docTenMoi, duLieuTen);

                                if (snapBangXepHang.exists()) {
                                    giaoDich.update(docBangXepHang, TRUONG_TEN, tenSach);
                                }
                                return null;
                            })
                            .addOnSuccessListener(manHinh, v -> khiXong.khiXong())
                            .addOnFailureListener(manHinh, loi -> xuLyLoiTen(loi, khiTrung, khiLoi));
                })
                .addOnFailureListener(manHinh, khiLoi::khiLoi);
    }

    private static void xuLyLoiTen(Exception loi, KhiTrungTen khiTrung, KhiLoi khiLoi) {
        if (loi instanceof TenDaTonTaiException || (loi.getCause() instanceof TenDaTonTaiException)) {
            khiTrung.khiTrung();
            return;
        }
        khiLoi.khiLoi(loi);
    }

    public static void capNhatKyLuc(Activity manHinh, String maNguoiDung, String tenNguoiChoi,
                                    String cheDo, int diemSo,
                                    KhiDongBoXong khiXong, KhiLoi khiLoi) {
        FirebaseFirestore csdl = FirebaseFirestore.getInstance();
        DocumentReference taiLieu = csdl.collection(BO_SUU_TAP).document(maNguoiDung);
        String ten = catNganTen(tenNguoiChoi);
        DocumentReference docTen = csdl.collection(BO_SUU_TAP_TEN).document(chuanHoaMaTen(ten));
        String truongDiem = layTruongDiem(cheDo);
        String truongThoiGian = layTruongThoiGian(cheDo);

        csdl.runTransaction(giaoDich -> {
                    DocumentSnapshot banCu = giaoDich.get(taiLieu);
                    DocumentSnapshot snapTen = giaoDich.get(docTen);
                    long thoiGian = System.currentTimeMillis();
                    Map<String, Object> capNhat = new HashMap<>();
                    capNhat.put(TRUONG_TEN, ten);

                    Long kyLucCu = banCu.getLong(truongDiem);
                    boolean phaKyLuc = kyLucCu == null || diemSo > kyLucCu;
                    if (phaKyLuc) {
                        capNhat.put(truongDiem, diemSo);
                        capNhat.put(truongThoiGian, thoiGian);
                    }

                    Long caoNhatCu = banCu.getLong(TRUONG_DIEM_CAO_NHAT);
                    if (caoNhatCu == null || diemSo > caoNhatCu) {
                        capNhat.put(TRUONG_DIEM_CAO_NHAT, diemSo);
                        capNhat.put(TRUONG_CHE_DO_CAO_NHAT, cheDo);
                        capNhat.put(TRUONG_THOI_GIAN_CAO_NHAT, thoiGian);
                    }

                    giaoDich.set(taiLieu, capNhat, SetOptions.merge());
                    if (!snapTen.exists()) {
                        Map<String, Object> duLieuTen = new HashMap<>();
                        duLieuTen.put(TRUONG_MA_NGUOI_DUNG, maNguoiDung);
                        duLieuTen.put(TRUONG_TEN_HIEN_THI, ten);
                        giaoDich.set(docTen, duLieuTen);
                    }
                    return phaKyLuc && diemSo > 0;
                })
                .addOnSuccessListener(manHinh, laKyLucMoi -> khiXong.khiXong(Boolean.TRUE.equals(laKyLucMoi)))
                .addOnFailureListener(manHinh, khiLoi::khiLoi);
    }

    public static ListenerRegistration langNgheTop5(String cheDoLoc, KhiCoDuLieu khiCoDuLieu, KhiLoi khiLoi) {
        Query truyVan = FirebaseFirestore.getInstance()
                .collection(BO_SUU_TAP)
                .orderBy(layTruongSapXep(cheDoLoc), Query.Direction.DESCENDING)
                .limit(SO_NGUOI_TOP);

        return truyVan.addSnapshotListener(MetadataChanges.INCLUDE, (ketQua, loi) -> {
            if (loi != null) {
                khiLoi.khiLoi(loi);
                return;
            }
            if (ketQua == null) {
                return;
            }
            List<BanGhiDiem> danhSach = new ArrayList<>();
            for (DocumentSnapshot taiLieu : ketQua.getDocuments()) {
                danhSach.add(chuyenThanhBanGhi(taiLieu, cheDoLoc));
            }
            khiCoDuLieu.khiCoDuLieu(danhSach, ketQua.getMetadata().isFromCache());
        });
    }

    public static void layDiemCuaToi(String maNguoiDung, String cheDoLoc, KhiCoDiemCuaToi khiCoDiem) {
        FirebaseFirestore.getInstance()
                .collection(BO_SUU_TAP)
                .document(maNguoiDung)
                .get()
                .addOnSuccessListener(taiLieu -> {
                    Long diem = taiLieu.exists() ? taiLieu.getLong(layTruongSapXep(cheDoLoc)) : null;
                    khiCoDiem.khiCoDiem(diem != null ? diem.intValue() : -1);
                })
                .addOnFailureListener(loi -> khiCoDiem.khiCoDiem(-1));
    }

    public static void layKyLucCuaToi(String maNguoiDung, KhiCoKyLuc khiCoKyLuc) {
        FirebaseFirestore.getInstance()
                .collection(BO_SUU_TAP)
                .document(maNguoiDung)
                .get()
                .addOnSuccessListener(taiLieu -> {
                    Long leoThang = taiLieu.exists() ? taiLieu.getLong(TRUONG_DIEM_LEO_THANG) : null;
                    Long duoiHinh = taiLieu.exists() ? taiLieu.getLong(TRUONG_DIEM_DUOI_HINH) : null;
                    khiCoKyLuc.khiCoKyLuc(
                            leoThang != null ? leoThang.intValue() : -1,
                            duoiHinh != null ? duoiHinh.intValue() : -1);
                })
                .addOnFailureListener(loi -> khiCoKyLuc.khiCoKyLuc(-1, -1));
    }

    private static BanGhiDiem chuyenThanhBanGhi(DocumentSnapshot taiLieu, String cheDoLoc) {
        boolean locTatCa = !laCheDoCuThe(cheDoLoc);
        String cheDo = locTatCa ? taiLieu.getString(TRUONG_CHE_DO_CAO_NHAT) : cheDoLoc;
        Long diem = taiLieu.getLong(layTruongSapXep(cheDoLoc));
        String ten = taiLieu.getString(TRUONG_TEN);

        return new BanGhiDiem(
                taiLieu.getId(),
                ten != null ? ten : "?",
                cheDo != null ? cheDo : CheDoChoi.DO_CHU,
                diem != null ? diem.intValue() : 0);
    }

    public static String moTaLoi(Context nguCanh, Exception loi) {
        if (loi instanceof FirebaseFirestoreException) {
            switch (((FirebaseFirestoreException) loi).getCode()) {
                case PERMISSION_DENIED:
                case UNAUTHENTICATED:
                    return nguCanh.getString(R.string.loi_firestore_quyen);
                case NOT_FOUND:
                case FAILED_PRECONDITION:
                    return nguCanh.getString(R.string.loi_firestore_chua_tao);
                case UNAVAILABLE:
                case DEADLINE_EXCEEDED:
                    return nguCanh.getString(R.string.loi_firestore_mat_mang);
                default:
                    break;
            }
        }
        String chiTiet = loi != null ? loi.getLocalizedMessage() : null;
        return chiTiet != null ? chiTiet : nguCanh.getString(R.string.loi_khong_xac_dinh);
    }

    static String layTruongDiem(String cheDo) {
        return CheDoChoi.DUOI_HINH.equals(cheDo) ? TRUONG_DIEM_DUOI_HINH : TRUONG_DIEM_LEO_THANG;
    }

    static String layTruongThoiGian(String cheDo) {
        return CheDoChoi.DUOI_HINH.equals(cheDo) ? TRUONG_THOI_GIAN_DUOI_HINH : TRUONG_THOI_GIAN_LEO_THANG;
    }

    static String layTruongSapXep(String cheDoLoc) {
        return laCheDoCuThe(cheDoLoc) ? layTruongDiem(cheDoLoc) : TRUONG_DIEM_CAO_NHAT;
    }

    private static boolean laCheDoCuThe(String cheDoLoc) {
        return CheDoChoi.DO_CHU.equals(cheDoLoc) || CheDoChoi.DUOI_HINH.equals(cheDoLoc);
    }

    static String catNganTen(String ten) {
        String daCat = ten == null ? "" : ten.trim();
        if (daCat.isEmpty()) {
            return "Người chơi";
        }
        return daCat.length() > DO_DAI_TEN_TOI_DA ? daCat.substring(0, DO_DAI_TEN_TOI_DA) : daCat;
    }

    static String chuanHoaMaTen(String ten) {
        String chuan = catNganTen(ten).replaceAll("\\s+", " ")
                .replace("%", "%25")
                .replace("/", "%2F");
        if (".".equals(chuan)) {
            return "%2E";
        }
        if ("..".equals(chuan)) {
            return "%2E%2E";
        }
        return chuan;
    }
}
