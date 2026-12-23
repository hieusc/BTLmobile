package com.example.btl.dulieu;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import com.example.btl.trochoi.CheDoChoi;

import org.junit.Test;

public class KiemThuBangXepHangTrucTuyen {

    @Test
    public void moiCheDoGhiVaoTruongDiemRieng() {
        assertEquals("diemLeoThang", BangXepHangTrucTuyen.layTruongDiem(CheDoChoi.DO_CHU));
        assertEquals("diemDuoiHinh", BangXepHangTrucTuyen.layTruongDiem(CheDoChoi.DUOI_HINH));
        assertEquals("thoiGianLeoThang", BangXepHangTrucTuyen.layTruongThoiGian(CheDoChoi.DO_CHU));
        assertEquals("thoiGianDuoiHinh", BangXepHangTrucTuyen.layTruongThoiGian(CheDoChoi.DUOI_HINH));
    }

    @Test
    public void boLocTatCaSapTheoKyLucCaoNhat() {
        assertEquals("diemCaoNhat", BangXepHangTrucTuyen.layTruongSapXep(CheDoChoi.TAT_CA));
        assertEquals("diemLeoThang", BangXepHangTrucTuyen.layTruongSapXep(CheDoChoi.DO_CHU));
        assertEquals("diemDuoiHinh", BangXepHangTrucTuyen.layTruongSapXep(CheDoChoi.DUOI_HINH));
    }

    @Test
    public void tenDaiBiCatCon20KyTu() {
        assertEquals("Nguyễn Văn An", BangXepHangTrucTuyen.catNganTen("  Nguyễn Văn An  "));
        assertEquals(20, BangXepHangTrucTuyen.catNganTen("abcdefghijklmnopqrstuvwxyz").length());
        assertEquals("Người chơi", BangXepHangTrucTuyen.catNganTen("   "));
        assertEquals("Người chơi", BangXepHangTrucTuyen.catNganTen(null));
    }

    @Test
    public void chuanHoaMaTenPhanBietHoaThuongVaKyTuDacBiet() {
        assertEquals("Nguyễn Văn A", BangXepHangTrucTuyen.chuanHoaMaTen("  Nguyễn   Văn   A  "));
        assertEquals("Minh Huy", BangXepHangTrucTuyen.chuanHoaMaTen("Minh Huy"));
        assertEquals("MINH HUY", BangXepHangTrucTuyen.chuanHoaMaTen("MINH HUY"));
        assertNotEquals(
                BangXepHangTrucTuyen.chuanHoaMaTen("Minh Huy"),
                BangXepHangTrucTuyen.chuanHoaMaTen("MINH HUY"));
        assertEquals("A%2FB", BangXepHangTrucTuyen.chuanHoaMaTen("A/B"));
        assertEquals("100%25", BangXepHangTrucTuyen.chuanHoaMaTen("100%"));
        assertEquals("%2E", BangXepHangTrucTuyen.chuanHoaMaTen("."));
        assertEquals("%2E%2E", BangXepHangTrucTuyen.chuanHoaMaTen(".."));
    }
}
