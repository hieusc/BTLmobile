package com.example.btl.dulieu;

import static org.junit.Assert.assertEquals;

import com.example.btl.trochoi.CheDoChoi;

import org.junit.Test;

/**
 * Kiểm thử phần thuần Java của bảng xếp hạng trực tuyến:
 * ánh xạ chế độ chơi sang tên trường Firestore và cắt ngắn tên người chơi.
 * Tên trường phải khớp với tệp firestore.rules.
 */
public class KiemThuBangXepHangTrucTuyen {

    // ===== 1. TÊN TRƯỜNG THEO CHẾ ĐỘ =====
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

    // ===== 2. TÊN NGƯỜI CHƠI TỐI ĐA 20 KÝ TỰ (THEO LUẬT BẢO MẬT) =====
    @Test
    public void tenDaiBiCatCon20KyTu() {
        assertEquals("Nguyễn Văn An", BangXepHangTrucTuyen.catNganTen("  Nguyễn Văn An  "));
        assertEquals(20, BangXepHangTrucTuyen.catNganTen("abcdefghijklmnopqrstuvwxyz").length());
        assertEquals("Người chơi", BangXepHangTrucTuyen.catNganTen("   "));
        assertEquals("Người chơi", BangXepHangTrucTuyen.catNganTen(null));
    }
}
