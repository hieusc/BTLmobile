package com.example.btl.tienich;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.ToneGenerator;

/**
 * Âm thanh phản hồi khi chơi bằng ToneGenerator có sẵn của Android (không cần tệp MP3).
 * Tùy chọn bật/tắt được lưu bằng SharedPreferences và chỉnh ở màn hình Cài đặt.
 */
public class QuanLyAmThanh {

    // ===== 1. HẰNG SỐ =====
    private static final String TEP_CAU_HINH = "cau_hinh_game";
    private static final String KHOA_BAT_AM_THANH = "bat_am_thanh";
    private static final int AM_LUONG = 80;

    // ===== 2. THUỘC TÍNH =====
    private final Context nguCanh;
    private ToneGenerator boPhatAm;

    // ===== 3. KHỞI TẠO VÀ GIẢI PHÓNG =====
    public QuanLyAmThanh(Context nguCanh) {
        this.nguCanh = nguCanh.getApplicationContext();
        try {
            boPhatAm = new ToneGenerator(AudioManager.STREAM_MUSIC, AM_LUONG);
        } catch (RuntimeException boQua) {
            boPhatAm = null;
        }
    }

    public void giaiPhong() {
        if (boPhatAm != null) {
            try {
                boPhatAm.release();
            } catch (RuntimeException boQua) {
                // Thiết bị đã tự giải phóng bộ phát âm
            }
            boPhatAm = null;
        }
    }

    // ===== 4. CẤU HÌNH BẬT/TẮT (DÙNG Ở MÀN HÌNH CÀI ĐẶT) =====
    public static boolean dangBatAmThanh(Context nguCanh) {
        return layTuyChon(nguCanh).getBoolean(KHOA_BAT_AM_THANH, true);
    }

    public static void datBatAmThanh(Context nguCanh, boolean bat) {
        layTuyChon(nguCanh).edit().putBoolean(KHOA_BAT_AM_THANH, bat).apply();
    }

    private static SharedPreferences layTuyChon(Context nguCanh) {
        return nguCanh.getSharedPreferences(TEP_CAU_HINH, Context.MODE_PRIVATE);
    }

    // ===== 5. CÁC TÌNH HUỐNG TRONG TRÒ CHƠI =====
    public void khiKhoaDapAn() {
        phatAm(ToneGenerator.TONE_PROP_BEEP, 120);
    }

    public void khiTraLoiDung() {
        phatAm(ToneGenerator.TONE_PROP_ACK, 150);
    }

    public void khiTraLoiSai() {
        phatAm(ToneGenerator.TONE_PROP_NACK, 200);
    }

    public void khiHetGio() {
        phatAm(ToneGenerator.TONE_CDMA_SOFT_ERROR_LITE, 250);
    }

    // ===== 6. PHÁT ÂM =====
    private void phatAm(int maAm, int thoiLuongMs) {
        if (boPhatAm == null || !dangBatAmThanh(nguCanh)) {
            return;
        }
        try {
            boPhatAm.startTone(maAm, thoiLuongMs);
        } catch (RuntimeException boQua) {
            // Bỏ qua nếu thiết bị hoặc máy ảo không hỗ trợ kênh âm thanh
        }
    }
}
