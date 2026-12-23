package com.example.btl.trochoi;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class KiemThuLuatChoi {

    @Test
    public void moiCauDeuCoDiemBangNhau() {
        for (int bac = 1; bac <= 30; bac++) {
            assertEquals("Câu " + bac + " phải có điểm bằng nhau",
                    ThangDiem.DIEM_MOI_CAU, ThangDiem.diemThuong(bac));
        }
    }

    @Test
    public void tongDiemCuaBacTangDeuVaKhongLech() {
        int tong = 0;
        for (int bac = 1; bac <= 30; bac++) {
            tong += ThangDiem.diemThuong(bac);
            assertEquals(bac * ThangDiem.DIEM_MOI_CAU, ThangDiem.layDiemCuaBac(bac));
            assertEquals(ThangDiem.layDiemCuaBac(bac), tong);
        }
    }

    @Test
    public void soThuTuKhongHopLeTraVeKhong() {
        assertEquals(0, ThangDiem.diemThuong(0));
        assertEquals(0, ThangDiem.layDiemCuaBac(0));
    }

    @Test
    public void dinhDangDiemDungKieuVietNam() {
        assertEquals("0", ThangDiem.dinhDangDiem(0));
        assertEquals("950", ThangDiem.dinhDangDiem(950));
        assertEquals("1.000", ThangDiem.dinhDangDiem(1_000));
        assertEquals("10.000", ThangDiem.dinhDangDiem(10_000));
    }

    @Test
    public void phanBietCheDoLeoThangVaDuoiHinh() {
        assertTrue(CheDoChoi.laLeoThang(CheDoChoi.DO_CHU));
        assertFalse(CheDoChoi.laLeoThang(CheDoChoi.DUOI_HINH));
    }

    @Test
    public void moiCauHoiCo4LuaChonKhongTrungVaChuaDapAnDung() {
        kiemTraKho(KhoCauHoi.layKhoDoChu());
        kiemTraKho(KhoCauHoi.layKhoDuoiHinh());
    }

    @Test
    public void khoDoChuDuCauChoMoiMucDo() {
        int[] demTheoMucDo = new int[4];
        for (CauHoi cauHoi : KhoCauHoi.layKhoDoChu()) {
            demTheoMucDo[cauHoi.layDoKho()]++;
        }
        assertTrue(demTheoMucDo[CauHoi.DE] >= KhoCauHoi.SO_CAU_MOI_MUC_DO);
        assertTrue(demTheoMucDo[CauHoi.TRUNG_BINH] >= KhoCauHoi.SO_CAU_MOI_MUC_DO);
        assertTrue(demTheoMucDo[CauHoi.KHO] >= KhoCauHoi.SO_CAU_MOI_MUC_DO);
    }

    @Test
    public void deLeoThangCo15CauXepTuDeDenKho() {
        List<CauHoi> deThi = KhoCauHoi.taoDeThi(CheDoChoi.DO_CHU);
        assertEquals(KhoCauHoi.SO_CAU_LEO_THANG, deThi.size());
        for (int chiSo = 0; chiSo < deThi.size(); chiSo++) {
            int mucDoMongDoi = chiSo / KhoCauHoi.SO_CAU_MOI_MUC_DO + 1;
            assertEquals("Câu " + (chiSo + 1) + " sai mức độ", mucDoMongDoi, deThi.get(chiSo).layDoKho());
        }
        assertEquals("Đề không được trùng câu", deThi.size(), demNoiDungKhacNhau(deThi));
    }

    @Test
    public void deDuoiHinhCo10CauDeuCoHinh() {
        List<CauHoi> deThi = KhoCauHoi.taoDeThi(CheDoChoi.DUOI_HINH);
        assertEquals(KhoCauHoi.SO_CAU_DUOI_HINH, deThi.size());
        for (CauHoi cauHoi : deThi) {
            assertTrue(cauHoi.coHinhAnh());
        }
        Set<String> dapAn = new HashSet<>();
        for (CauHoi cauHoi : deThi) {
            dapAn.add(cauHoi.layDapAnDung());
        }
        assertEquals(deThi.size(), dapAn.size());
    }

    @Test
    public void leoThangTraiDeuChuDeKhiKhoConDay() {
        for (int lan = 0; lan < 30; lan++) {
            Set<String> chuDe = new HashSet<>();
            for (CauHoi cau : KhoCauHoi.taoDeThi(CheDoChoi.DO_CHU)) {
                assertTrue(cau.layChuDe(), chuDe.add(cau.layChuDe()));
            }
        }
    }

    @Test
    public void duoiHinhCo30CauDuThongTinVaTepAnhTonTai() {
        List<CauHoi> kho = KhoCauHoi.layKhoDuoiHinh();
        assertEquals(30, kho.size());

        Set<String> maCau = new HashSet<>();
        Set<String> duongDanAnh = new HashSet<>();
        for (CauHoi cau : kho) {
            assertTrue("Thiếu mã câu hỏi", !cau.layMaCauHoi().isEmpty());
            assertTrue("Trùng mã câu hỏi: " + cau.layMaCauHoi(), maCau.add(cau.layMaCauHoi()));
            assertTrue("Thiếu hình ảnh: " + cau.layMaCauHoi(), cau.coHinhAnh());
            assertTrue("Đường dẫn ảnh sai: " + cau.layHinhAnh(),
                    cau.layHinhAnh().startsWith("hinh_duoi_hinh/"));
            assertTrue("Trùng đường dẫn ảnh: " + cau.layHinhAnh(), duongDanAnh.add(cau.layHinhAnh()));
            assertTrue("Không được để gợi ý chữ: " + cau.layMaCauHoi(), cau.layNoiDung().isEmpty());

            int doKho = cau.layDoKho();
            assertTrue("Độ khó không hợp lệ: " + cau.layMaCauHoi(),
                    doKho == CauHoi.DE || doKho == CauHoi.TRUNG_BINH || doKho == CauHoi.KHO);

            File tepAnh = new File("src/main/assets/" + cau.layHinhAnh());
            if (!tepAnh.exists()) {
                tepAnh = new File("app/src/main/assets/" + cau.layHinhAnh());
            }
            assertTrue("Không tìm thấy tệp ảnh: " + cau.layHinhAnh(),
                    tepAnh.isFile() && tepAnh.length() > 0);
        }
    }

    @Test
    public void nganHangKhongCoCauTrungVaCauNaoCungCoChuDe() {
        kiemTraKhongTrungVaCoChuDe(KhoCauHoi.layKhoDoChu());
        kiemTraKhongTrungVaCoChuDe(KhoCauHoi.layKhoDuoiHinh());

        Set<String> dapAn = new HashSet<>();
        for (CauHoi cauHoi : KhoCauHoi.layKhoDuoiHinh()) {
            assertTrue("Trùng đáp án: " + cauHoi.layDapAnDung(), dapAn.add(cauHoi.layDapAnDung()));
        }
    }

    @Test
    public void cacLuotDauTienKhongLapCauNaoChoDenKhiHetKho() {
        int[] demTheoMucDo = new int[4];
        for (CauHoi cauHoi : KhoCauHoi.layKhoDoChu()) {
            demTheoMucDo[cauHoi.layDoKho()]++;
        }
        int itNhat = Math.min(demTheoMucDo[CauHoi.DE],
                Math.min(demTheoMucDo[CauHoi.TRUNG_BINH], demTheoMucDo[CauHoi.KHO]));
        kiemTraKhongLapTrongNhieuLuot(CheDoChoi.DO_CHU, itNhat / KhoCauHoi.SO_CAU_MOI_MUC_DO);
        kiemTraKhongLapTrongNhieuLuot(CheDoChoi.DUOI_HINH,
                KhoCauHoi.layKhoDuoiHinh().size() / KhoCauHoi.SO_CAU_DUOI_HINH);
    }

    @Test
    public void quayVongKhiHetKhoThiHaiLuotLienNhauVanKhongTrung() {
        kiemTraHaiLuotLienNhauKhongTrung(CheDoChoi.DO_CHU);
        kiemTraHaiLuotLienNhauKhongTrung(CheDoChoi.DUOI_HINH);

        List<CauHoi> khoNho = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            khoNho.add(new CauHoi(CauHoi.DE, "Thử", "", "Câu " + i, "Đúng " + i, "Sai 1", "Sai 2", "Sai 3"));
        }
        List<String> daHoi = new ArrayList<>();
        Set<String> luotTruoc = new HashSet<>();
        for (int luot = 0; luot < 40; luot++) {
            Set<String> luotNay = layTapMa(KhoCauHoi.chonKhongLap(khoNho, 5, daHoi));
            assertEquals("Lượt " + luot + " thiếu câu hoặc trùng câu", 5, luotNay.size());
            assertTrue("Lượt " + luot + " lặp câu của lượt ngay trước", Collections.disjoint(luotTruoc, luotNay));
            luotTruoc = luotNay;
        }
    }

    @Test
    public void deThiVanGiuDungThuTuMucDoKhiDungLichSu() {
        LichSuCauHoi lichSu = LichSuCauHoi.trongBoNho();
        for (int luot = 0; luot < 20; luot++) {
            List<CauHoi> deThi = KhoCauHoi.taoDeThi(CheDoChoi.DO_CHU, lichSu);
            assertEquals(KhoCauHoi.SO_CAU_LEO_THANG, deThi.size());
            for (int chiSo = 0; chiSo < deThi.size(); chiSo++) {
                assertEquals(chiSo / KhoCauHoi.SO_CAU_MOI_MUC_DO + 1, deThi.get(chiSo).layDoKho());
            }
        }
    }

    @Test
    public void layThemCauLeoThangVoTanKhongLapLienTiep() {
        LichSuCauHoi lichSu = LichSuCauHoi.trongBoNho();
        Set<String> dotTruoc = new HashSet<>();
        for (int dot = 0; dot < 30; dot++) {
            List<CauHoi> cauThem = KhoCauHoi.layThemCauLeoThang(lichSu);
            assertEquals(KhoCauHoi.SO_CAU_MOI_MUC_DO, cauThem.size());
            for (CauHoi cau : cauThem) {
                assertEquals(CauHoi.KHO, cau.layDoKho());
            }
            Set<String> dotNay = layTapMa(cauThem);
            assertTrue("Đợt " + dot + " lặp câu của đợt ngay trước", Collections.disjoint(dotTruoc, dotNay));
            dotTruoc = dotNay;
        }
    }

    @Test
    public void layThemCauDuoiHinhVoTanKhongLapLienTiep() {
        LichSuCauHoi lichSu = LichSuCauHoi.trongBoNho();
        Set<String> dotTruoc = new HashSet<>();
        for (int dot = 0; dot < 15; dot++) {
            List<CauHoi> cauThem = KhoCauHoi.layThemCauDuoiHinh(lichSu);
            assertEquals(KhoCauHoi.SO_CAU_DUOI_HINH, cauThem.size());
            for (CauHoi cau : cauThem) {
                assertTrue(cau.coHinhAnh());
            }
            Set<String> dotNay = layTapMa(cauThem);
            assertTrue("Đợt " + dot + " lặp câu của đợt ngay trước", Collections.disjoint(dotTruoc, dotNay));
            dotTruoc = dotNay;
        }
    }

    private static void kiemTraKhongTrungVaCoChuDe(List<CauHoi> kho) {
        Set<String> daCo = new HashSet<>();
        for (CauHoi cauHoi : kho) {
            assertTrue("Câu bị trùng: " + cauHoi.layMa(), daCo.add(cauHoi.layMa()));
            assertTrue("Thiếu chủ đề: " + cauHoi.layMa(),
                    cauHoi.layChuDe() != null && !cauHoi.layChuDe().isEmpty());
        }
    }

    private static void kiemTraKhongLapTrongNhieuLuot(String cheDo, int soLuot) {
        assertTrue("Kho quá ít câu cho chế độ " + cheDo, soLuot >= 2);
        LichSuCauHoi lichSu = LichSuCauHoi.trongBoNho();
        Set<String> daGap = new HashSet<>();
        for (int luot = 0; luot < soLuot; luot++) {
            for (CauHoi cauHoi : KhoCauHoi.taoDeThi(cheDo, lichSu)) {
                assertTrue("Lượt " + (luot + 1) + " lặp lại câu cũ: " + cauHoi.layMa(), daGap.add(cauHoi.layMa()));
            }
        }
    }

    private static void kiemTraHaiLuotLienNhauKhongTrung(String cheDo) {
        LichSuCauHoi lichSu = LichSuCauHoi.trongBoNho();
        Set<String> luotTruoc = new HashSet<>();
        for (int luot = 0; luot < 50; luot++) {
            Set<String> luotNay = layTapMa(KhoCauHoi.taoDeThi(cheDo, lichSu));
            assertTrue("Lượt " + luot + " lặp câu của lượt ngay trước", Collections.disjoint(luotTruoc, luotNay));
            luotTruoc = luotNay;
        }
    }

    private static Set<String> layTapMa(List<CauHoi> danhSach) {
        Set<String> tapMa = new HashSet<>();
        for (CauHoi cauHoi : danhSach) {
            tapMa.add(cauHoi.layMa());
        }
        return tapMa;
    }

    private static void kiemTraKho(List<CauHoi> kho) {
        for (CauHoi cauHoi : kho) {
            List<String> luaChon = cauHoi.layDanhSachLuaChon();
            assertEquals(CauHoi.SO_LUA_CHON, luaChon.size());
            assertEquals("Lựa chọn bị trùng: " + cauHoi.layNoiDung(),
                    CauHoi.SO_LUA_CHON, new HashSet<>(luaChon).size());
            int viTriDung = cauHoi.layViTriDapAnDung();
            assertTrue(viTriDung >= 0);
            assertTrue(cauHoi.laDapAnDung(viTriDung));
        }
    }

    private static int demNoiDungKhacNhau(List<CauHoi> danhSach) {
        Set<String> noiDung = new HashSet<>();
        for (CauHoi cauHoi : danhSach) {
            noiDung.add(cauHoi.layNoiDung());
        }
        return noiDung.size();
    }
}
