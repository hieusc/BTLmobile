package com.example.btl.tienich;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.ToneGenerator;

public class QuanLyAmThanh {

    private static final String TEP_CAU_HINH = "cau_hinh_game";
    private static final String KHOA_BAT_AM_THANH = "bat_am_thanh";
    private static final int AM_LUONG = 80;

    private final Context nguCanh;
    private ToneGenerator boPhatAm;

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
            }
            boPhatAm = null;
        }
    }

    public static boolean dangBatAmThanh(Context nguCanh) {
        return layTuyChon(nguCanh).getBoolean(KHOA_BAT_AM_THANH, true);
    }

    public static void datBatAmThanh(Context nguCanh, boolean bat) {
        layTuyChon(nguCanh).edit().putBoolean(KHOA_BAT_AM_THANH, bat).apply();
    }

    private static SharedPreferences layTuyChon(Context nguCanh) {
        return nguCanh.getSharedPreferences(TEP_CAU_HINH, Context.MODE_PRIVATE);
    }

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

    private void phatAm(int maAm, int thoiLuongMs) {
        if (boPhatAm == null || !dangBatAmThanh(nguCanh)) {
            return;
        }
        try {
            boPhatAm.startTone(maAm, thoiLuongMs);
        } catch (RuntimeException boQua) {
        }
    }
}
