package com.example.btl;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Kiểm thử chạy trên máy ảo/điện thoại.
 * Tên gói phải khớp với package name đã đăng ký trên Firebase Console.
 */
@RunWith(AndroidJUnit4.class)
public class KiemThuTrenThietBi {

    @Test
    public void tenGoiKhopVoiFirebase() {
        Context nguCanh = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.example.btl", nguCanh.getPackageName());
    }
}
