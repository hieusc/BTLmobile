package com.example.btl.trochoi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class KhoCauHoi {

    public static final int SO_CAU_MOI_MUC_DO = 5;
    public static final int SO_CAU_LEO_THANG = SO_CAU_MOI_MUC_DO * 3;
    public static final int SO_CAU_DUOI_HINH = 10;

    private static final String NGAN_LEO_THANG = "leo_thang_";
    private static final String NGAN_DUOI_HINH = "duoi_hinh";

    private KhoCauHoi() {
    }

    public static List<CauHoi> taoDeThi(String cheDo) {
        return taoDeThi(cheDo, LichSuCauHoi.trongBoNho());
    }

    public static List<CauHoi> taoDeThi(String cheDo, LichSuCauHoi lichSu) {
        return CheDoChoi.laLeoThang(cheDo) ? taoDeLeoThang(lichSu) : taoDeDuoiHinh(lichSu);
    }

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

    public static List<CauHoi> layThemCauDuoiHinh(LichSuCauHoi lichSu) {
        return taoDeDuoiHinh(lichSu);
    }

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

    static List<CauHoi> chonKhongLap(List<CauHoi> kho, int soLuong, List<String> daHoi) {
        return chonKhongLap(kho, soLuong, daHoi, new HashMap<>());
    }

    private static List<CauHoi> chonKhongLap(List<CauHoi> kho, int soLuong, List<String> daHoi,
                                              Map<String, Integer> demChuDe) {
        Map<String, CauHoi> theoMa = new HashMap<>();
        for (CauHoi cauHoi : kho) {
            theoMa.put(cauHoi.layMa(), cauHoi);
        }
        daHoi.retainAll(theoMa.keySet());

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

    static List<CauHoi> layKhoDoChu() {
        return NganHangCauHoi.layCauHoiLeoThang();
    }

    static List<CauHoi> layKhoDuoiHinh() {
        return NganHangCauHoi.layCauHoiDuoiHinh();
    }
}
