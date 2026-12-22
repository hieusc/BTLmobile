package com.example.btl.trochoi;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.view.ContextThemeWrapper;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.example.btl.R;
import com.example.btl.tienich.HinhGoiY;

import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

@RunWith(AndroidJUnit4.class)
public class KiemThuHinhGoiY {

    @Test
    public void moiCauDuAnhThucTeVaNutDapAnKhongBiCat() {
        android.app.Instrumentation boKiemThu = InstrumentationRegistry.getInstrumentation();
        boKiemThu.runOnMainSync(() -> {
            Context nguCanh = new ContextThemeWrapper(boKiemThu.getTargetContext(), R.style.Theme_BTL);
            View manHinh = LayoutInflater.from(nguCanh).inflate(R.layout.man_hinh_choi_game, null);
            ImageView khung = manHinh.findViewById(R.id.ivHinhAnh);
            khung.setVisibility(View.VISIBLE);
            manHinh.findViewById(R.id.cuonThangDiem).setVisibility(View.GONE);
            manHinh.findViewById(R.id.tvCauHoi).setVisibility(View.GONE);
            manHinh.findViewById(R.id.tvNhanCauHoi).setVisibility(View.GONE);
            float matDo = nguCanh.getResources().getDisplayMetrics().density;
            int rong = View.MeasureSpec.makeMeasureSpec(Math.round(320 * matDo), View.MeasureSpec.EXACTLY);
            int cao = View.MeasureSpec.makeMeasureSpec(Math.round(720 * matDo), View.MeasureSpec.EXACTLY);
            manHinh.measure(rong, cao);
            manHinh.layout(0, 0, manHinh.getMeasuredWidth(), manHinh.getMeasuredHeight());

            int[] maNut = {R.id.btnDapAnA, R.id.btnDapAnB, R.id.btnDapAnC, R.id.btnDapAnD};
            List<CauHoi> kho = NganHangCauHoi.layCauHoiDuoiHinh();
            assertEquals(30, kho.size());
            for (CauHoi cau : kho) {
                String duongDan = cau.layHinhAnh();
                assertTrue(duongDan, HinhGoiY.ganHinh(khung, duongDan));
                assertNotNull(duongDan, khung.getDrawable());
                assertTrue(duongDan, khung.getDrawable().getIntrinsicWidth() > 0);
                assertTrue(duongDan, khung.getDrawable().getIntrinsicHeight() > 0);

                for (int i = 0; i < maNut.length; i++) {
                    TextView nut = manHinh.findViewById(maNut[i]);
                    nut.setText((char) ('A' + i) + ":  " + cau.layLuaChon(i));
                }
                manHinh.measure(rong, cao);
                manHinh.layout(0, 0, manHinh.getMeasuredWidth(), manHinh.getMeasuredHeight());
                for (int ma : maNut) {
                    TextView nut = manHinh.findViewById(ma);
                    int dongCuoi = nut.getLineCount() - 1;
                    assertTrue(duongDan, dongCuoi >= 0);
                    assertEquals(duongDan, 0, nut.getLayout().getEllipsisCount(dongCuoi));
                    assertEquals(duongDan, nut.length(), nut.getLayout().getLineEnd(dongCuoi));
                }
            }
            assertFalse(HinhGoiY.ganHinh(khung, ""));
            assertNull(khung.getDrawable());
            assertFalse(HinhGoiY.ganHinh(khung, "hinh_duoi_hinh/khong_ton_tai.jpg"));
            assertNull(khung.getDrawable());
        });
    }
}
