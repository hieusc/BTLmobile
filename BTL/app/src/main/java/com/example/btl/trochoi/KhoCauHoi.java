package com.example.btl.trochoi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Tạo đề cho mỗi lượt chơi từ ngân hàng câu hỏi (NganHangCauHoi).
 * - Leo thang trí tuệ: 5 câu dễ → 5 câu trung bình → 5 câu khó (15 bậc).
 * - Đuổi hình bắt chữ: 10 bức hình.
 * Mỗi lượt bốc ngẫu nhiên và ưu tiên câu CHƯA hỏi ở các lượt trước (nhờ LichSuCauHoi);
 * chỉ khi đã hỏi hết kho mới quay vòng, và khi đó lấy lại những câu đã hỏi lâu nhất.
 */
public final class KhoCauHoi {

    // =====================================================================
    // 1. HẰNG SỐ
    // =====================================================================
    public static final int SO_CAU_MOI_MUC_DO = 5;
    public static final int SO_CAU_LEO_THANG = SO_CAU_MOI_MUC_DO * 3;
    public static final int SO_CAU_DUOI_HINH = 10;

    private static final String NGAN_LEO_THANG = "leo_thang_";
    private static final String NGAN_DUOI_HINH = "duoi_hinh";

    private KhoCauHoi() {
    }

    // =====================================================================
    // 2. TẠO ĐỀ CHO MỘT LƯỢT CHƠI
    // =====================================================================
    /** Tạo đề không ghi nhớ lịch sử (mỗi lần gọi là một lịch sử trống). */
    public static List<CauHoi> taoDeThi(String cheDo) {
        return taoDeThi(cheDo, LichSuCauHoi.trongBoNho());
    }

    /** Tạo đề và ghi lại các câu vừa chọn vào lịch sử để lượt sau không lặp. */
    public static List<CauHoi> taoDeThi(String cheDo, LichSuCauHoi lichSu) {
        return CheDoChoi.laLeoThang(cheDo) ? taoDeLeoThang(lichSu) : taoDeDuoiHinh(lichSu);
    }

    /** Mỗi mức độ lấy 5 câu, xếp theo thứ tự dễ → trung bình → khó. */
    private static List<CauHoi> taoDeLeoThang(LichSuCauHoi lichSu) {
        List<CauHoi> tatCa = layKhoDoChu();
        List<CauHoi> deThi = new ArrayList<>();

        Map<String, Integer> demChuDe = new HashMap<>();
        int[] thuTuMucDo = {CauHoi.DE, CauHoi.TRUNG_BINH, CauHoi.KHO};
        for (int mucDo : thuTuMucDo) {
            deThi.addAll(chonTheoNgan(locTheoDoKho(tatCa, mucDo), SO_CAU_MOI_MUC_DO,
                    lichSu, NGAN_LEO_THANG + mucDo, demChuDe));
        }
        return deThi;
    }

    private static List<CauHoi> taoDeDuoiHinh(LichSuCauHoi lichSu) {
        return chonTheoNgan(layKhoDuoiHinh(), SO_CAU_DUOI_HINH, lichSu, NGAN_DUOI_HINH, new HashMap<>());
    }

    /** Nạp thêm một đợt câu khó khi người chơi vượt qua 15 bậc đầu của Leo thang. */
    public static List<CauHoi> layThemCauLeoThang(LichSuCauHoi lichSu) {
        List<CauHoi> cauKho = locTheoDoKho(layKhoDoChu(), CauHoi.KHO);
        return chonTheoNgan(cauKho, SO_CAU_MOI_MUC_DO, lichSu, NGAN_LEO_THANG + CauHoi.KHO, new HashMap<>());
    }

    private static List<CauHoi> chonTheoNgan(List<CauHoi> kho, int soLuong,
                                              LichSuCauHoi lichSu, String ngan,
                                              Map<String, Integer> demChuDe) {
        List<String> daHoi = lichSu.layDaHoi(ngan);
        List<CauHoi> daChon = chonKhongLap(kho, soLuong, daHoi, demChuDe);
        lichSu.luuDaHoi(ngan, daHoi);
        return daChon;
    }

    // =====================================================================
    // 3. CHỌN CÂU KHÔNG LẶP GIỮA CÁC LƯỢT
    // =====================================================================
    /**
     * Chọn ngẫu nhiên soLuong câu, ưu tiên câu chưa có trong daHoi.
     * Nếu số câu mới không đủ thì bắt đầu vòng mới: bù bằng các câu đã hỏi lâu nhất
     * (nửa đầu lịch sử), để câu của lượt ngay trước không xuất hiện lại.
     *
     * @param daHoi mã các câu đã hỏi theo thứ tự; được cập nhật ngay trong hàm này
     */
    static List<CauHoi> chonKhongLap(List<CauHoi> kho, int soLuong, List<String> daHoi) {
        return chonKhongLap(kho, soLuong, daHoi, new HashMap<>());
    }

    private static List<CauHoi> chonKhongLap(List<CauHoi> kho, int soLuong, List<String> daHoi,
                                              Map<String, Integer> demChuDe) {
        Map<String, CauHoi> theoMa = new HashMap<>();
        for (CauHoi cauHoi : kho) {
            theoMa.put(cauHoi.layMa(), cauHoi);
        }
        daHoi.retainAll(theoMa.keySet()); // bỏ mã của câu đã bị xóa khỏi kho

        Set<String> tapDaHoi = new HashSet<>(daHoi);
        List<CauHoi> chuaHoi = new ArrayList<>();
        for (CauHoi cauHoi : kho) {
            if (!tapDaHoi.contains(cauHoi.layMa())) {
                chuaHoi.add(cauHoi);
            }
        }
        List<CauHoi> ketQua = new ArrayList<>();
        themCauDaDang(chuaHoi, ketQua, soLuong, demChuDe);

        int conThieu = soLuong - ketQua.size();
        if (conThieu > 0) {
            // Đã hỏi hết kho: quay vòng, lấy từ những câu đã hỏi lâu nhất
            int soCauCuNhat = Math.max(conThieu, daHoi.size() / 2);
            List<CauHoi> cuNhat = new ArrayList<>();
            for (int i = 0; i < daHoi.size() && cuNhat.size() < soCauCuNhat; i++) {
                cuNhat.add(theoMa.get(daHoi.get(i)));
            }
            themCauDaDang(cuNhat, ketQua, soLuong, demChuDe);
            daHoi.clear();
        }

        Collections.shuffle(ketQua);
        for (CauHoi cauHoi : ketQua) {
            daHoi.add(cauHoi.layMa());
        }
        return ketQua;
    }

    /** Ưu tiên chủ đề ít gặp trong lượt này. Xáo trước để phá hòa ngẫu nhiên. */
    private static void themCauDaDang(List<CauHoi> nguon, List<CauHoi> de, int soLuong,
                                      Map<String, Integer> demChuDe) {
        Collections.shuffle(nguon);
        while (!nguon.isEmpty() && de.size() < soLuong) {
            int viTri = 0;
            int itNhat = Integer.MAX_VALUE;
            for (int i = 0; i < nguon.size(); i++) {
                int soLan = demChuDe.getOrDefault(nguon.get(i).layChuDe(), 0);
                if (soLan < itNhat) {
                    viTri = i;
                    itNhat = soLan;
                    if (itNhat == 0) break;
                }
            }
            CauHoi cau = nguon.remove(viTri);
            demChuDe.put(cau.layChuDe(), itNhat + 1);
            de.add(cau);
        }
    }

    private static List<CauHoi> locTheoDoKho(List<CauHoi> danhSach, int doKho) {
        List<CauHoi> ketQua = new ArrayList<>();
        for (CauHoi cauHoi : danhSach) {
            if (cauHoi.layDoKho() == doKho) {
                ketQua.add(cauHoi);
            }
        }
        return ketQua;
    }

    // =====================================================================
    // 4. TRUY CẬP NGÂN HÀNG CÂU HỎI
    // =====================================================================
    static List<CauHoi> layKhoDoChu() {
        return NganHangCauHoi.layCauHoiLeoThang();
    }

    static List<CauHoi> layKhoDuoiHinh() {
        return NganHangCauHoi.layCauHoiDuoiHinh();
    }
}
