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

/**
 * Bảng xếp hạng trực tuyến trên Cloud Firestore (dùng chung cho mọi máy).
 *
 * Mỗi tài khoản có đúng 1 tài liệu bang_xep_hang/{UID} lưu kỷ lục từng chế độ:
 *   tenNguoiChoi,
 *   diemLeoThang, thoiGianLeoThang,
 *   diemDuoiHinh, thoiGianDuoiHinh,
 *   diemCaoNhat, cheDoCaoNhat, thoiGianCaoNhat   (kỷ lục cao nhất của mọi chế độ)
 *
 * Vì mỗi người chỉ có 1 tài liệu nên lấy Top 5 chỉ cần orderBy một trường
 * (Firestore tự tạo chỉ mục đơn), không phải tạo chỉ mục phức hợp trên Console.
 * Luật bảo mật tương ứng nằm trong tệp firestore.rules ở thư mục gốc dự án.
 */
public final class BangXepHangTrucTuyen {

    // =====================================================================
    // 1. TÊN BỘ SƯU TẬP VÀ CÁC TRƯỜNG
    // =====================================================================
    private static final String BO_SUU_TAP = "bang_xep_hang";
    private static final String TRUONG_TEN = "tenNguoiChoi";
    private static final String TRUONG_DIEM_LEO_THANG = "diemLeoThang";
    private static final String TRUONG_THOI_GIAN_LEO_THANG = "thoiGianLeoThang";
    private static final String TRUONG_DIEM_DUOI_HINH = "diemDuoiHinh";
    private static final String TRUONG_THOI_GIAN_DUOI_HINH = "thoiGianDuoiHinh";
    private static final String TRUONG_DIEM_CAO_NHAT = "diemCaoNhat";
    private static final String TRUONG_CHE_DO_CAO_NHAT = "cheDoCaoNhat";
    private static final String TRUONG_THOI_GIAN_CAO_NHAT = "thoiGianCaoNhat";

    private static final int SO_NGUOI_TOP = 5;
    private static final int DO_DAI_TEN_TOI_DA = 20; // Khớp với giới hạn trong firestore.rules

    // =====================================================================
    // 2. GIAO DIỆN GỌI LẠI (CALLBACK)
    // =====================================================================
    public interface KhiDongBoXong {
        void khiXong(boolean laKyLucMoi);
    }

    public interface KhiCoDiemCuaToi {
        /** -1 nghĩa là chưa có điểm trên mạng ở bộ lọc này. */
        void khiCoDiem(int diem);
    }

    public interface KhiCoKyLuc {
        /** -1 nghĩa là chưa có điểm trên mạng ở chế độ đó. */
        void khiCoKyLuc(int kyLucLeoThang, int kyLucDuoiHinh);
    }

    public interface KhiCoDuLieu {
        void khiCoDuLieu(List<BanGhiDiem> danhSach, boolean dangNgoaiTuyen);
    }

    public interface KhiLoi {
        void khiLoi(Exception loi);
    }

    private BangXepHangTrucTuyen() {
    }

    // =====================================================================
    // 3. GHI KỶ LỤC SAU MỖI LƯỢT CHƠI
    // =====================================================================
    /**
     * Dùng giao dịch (transaction) để đọc kỷ lục cũ rồi chỉ ghi khi điểm mới cao hơn,
     * tránh trường hợp hai máy cùng tài khoản ghi đè lên nhau.
     * Callback gắn với Activity nên tự hủy khi màn hình đã đóng.
     */
    public static void capNhatKyLuc(Activity manHinh, String maNguoiDung, String tenNguoiChoi,
                                    String cheDo, int diemSo,
                                    KhiDongBoXong khiXong, KhiLoi khiLoi) {
        FirebaseFirestore csdl = FirebaseFirestore.getInstance();
        DocumentReference taiLieu = csdl.collection(BO_SUU_TAP).document(maNguoiDung);
        String ten = catNganTen(tenNguoiChoi);
        String truongDiem = layTruongDiem(cheDo);
        String truongThoiGian = layTruongThoiGian(cheDo);

        csdl.runTransaction(giaoDich -> {
                    DocumentSnapshot banCu = giaoDich.get(taiLieu);
                    long thoiGian = System.currentTimeMillis();
                    Map<String, Object> capNhat = new HashMap<>();
                    capNhat.put(TRUONG_TEN, ten);

                    // Kỷ lục của chế độ vừa chơi
                    Long kyLucCu = banCu.getLong(truongDiem);
                    boolean phaKyLuc = kyLucCu == null || diemSo > kyLucCu;
                    if (phaKyLuc) {
                        capNhat.put(truongDiem, diemSo);
                        capNhat.put(truongThoiGian, thoiGian);
                    }

                    // Kỷ lục cao nhất của mọi chế độ (dùng cho bộ lọc "Tất cả")
                    Long caoNhatCu = banCu.getLong(TRUONG_DIEM_CAO_NHAT);
                    if (caoNhatCu == null || diemSo > caoNhatCu) {
                        capNhat.put(TRUONG_DIEM_CAO_NHAT, diemSo);
                        capNhat.put(TRUONG_CHE_DO_CAO_NHAT, cheDo);
                        capNhat.put(TRUONG_THOI_GIAN_CAO_NHAT, thoiGian);
                    }

                    giaoDich.set(taiLieu, capNhat, SetOptions.merge());
                    return phaKyLuc && diemSo > 0;
                })
                .addOnSuccessListener(manHinh, laKyLucMoi -> khiXong.khiXong(Boolean.TRUE.equals(laKyLucMoi)))
                .addOnFailureListener(manHinh, khiLoi::khiLoi);
    }

    /**
     * Đổi tên hiển thị trên bảng xếp hạng ngay khi người chơi đổi tên ở Cài đặt.
     * Dùng update() nên chỉ đổi khi đã có tài liệu; chưa chơi lượt nào thì bỏ qua,
     * tên mới sẽ được ghi ở lượt chơi đầu tiên.
     */
    public static void capNhatTen(String maNguoiDung, String tenMoi) {
        FirebaseFirestore.getInstance()
                .collection(BO_SUU_TAP)
                .document(maNguoiDung)
                .update(TRUONG_TEN, catNganTen(tenMoi));
    }

    // =====================================================================
    // 4. LẮNG NGHE TOP 5 THEO THỜI GIAN THỰC
    // =====================================================================
    /**
     * Đăng ký lắng nghe Top 5: mỗi khi có người phá kỷ lục, danh sách tự cập nhật.
     * Nhớ gọi remove() trên kết quả trả về khi rời màn hình.
     */
    public static ListenerRegistration langNgheTop5(String cheDoLoc, KhiCoDuLieu khiCoDuLieu, KhiLoi khiLoi) {
        Query truyVan = FirebaseFirestore.getInstance()
                .collection(BO_SUU_TAP)
                .orderBy(layTruongSapXep(cheDoLoc), Query.Direction.DESCENDING)
                .limit(SO_NGUOI_TOP);

        // INCLUDE: vẫn báo lại khi chỉ đổi từ "bản lưu tạm" sang "đã xác nhận với máy chủ",
        // nếu không nhãn "ngoại tuyến" sẽ kẹt khi dữ liệu trên mạng giống hệt bản lưu tạm.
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

    /**
     * Đọc kỷ lục của chính người chơi theo bộ lọc (1 lượt đọc), dùng cho thẻ "Bạn"
     * khi người chơi chưa lọt Top 5. Lỗi hoặc chưa có tài liệu đều trả về -1.
     */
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

    /** Đọc kỷ lục cả hai chế độ của người chơi trên Firestore (dùng cho trang chủ). */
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

    // =====================================================================
    // 5. ĐỔI LỖI FIRESTORE SANG TIẾNG VIỆT
    // =====================================================================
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

    // =====================================================================
    // 6. ÁNH XẠ CHẾ ĐỘ CHƠI → TÊN TRƯỜNG
    // =====================================================================
    static String layTruongDiem(String cheDo) {
        return CheDoChoi.DUOI_HINH.equals(cheDo) ? TRUONG_DIEM_DUOI_HINH : TRUONG_DIEM_LEO_THANG;
    }

    static String layTruongThoiGian(String cheDo) {
        return CheDoChoi.DUOI_HINH.equals(cheDo) ? TRUONG_THOI_GIAN_DUOI_HINH : TRUONG_THOI_GIAN_LEO_THANG;
    }

    /** Bộ lọc "Tất cả" sắp theo kỷ lục cao nhất, còn lại sắp theo kỷ lục của chế độ đó. */
    static String layTruongSapXep(String cheDoLoc) {
        return laCheDoCuThe(cheDoLoc) ? layTruongDiem(cheDoLoc) : TRUONG_DIEM_CAO_NHAT;
    }

    private static boolean laCheDoCuThe(String cheDoLoc) {
        return CheDoChoi.DO_CHU.equals(cheDoLoc) || CheDoChoi.DUOI_HINH.equals(cheDoLoc);
    }

    /** Tên lưu lên mạng tối đa 20 ký tự (luật bảo mật từ chối tên dài hơn). */
    static String catNganTen(String ten) {
        String daCat = ten == null ? "" : ten.trim();
        if (daCat.isEmpty()) {
            return "Người chơi";
        }
        return daCat.length() > DO_DAI_TEN_TOI_DA ? daCat.substring(0, DO_DAI_TEN_TOI_DA) : daCat;
    }
}
