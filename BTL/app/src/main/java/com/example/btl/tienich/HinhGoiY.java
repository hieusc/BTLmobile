package com.example.btl.tienich;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

import java.io.IOException;
import java.io.InputStream;

public final class HinhGoiY {

    private HinhGoiY() {
    }

    public static boolean ganHinh(ImageView khung, String duongDanAnh) {
        String duongDan = duongDanAnh == null ? "" : duongDanAnh.trim();
        if (duongDan.isEmpty()) {
            khung.setImageDrawable(null);
            return false;
        }
        try (InputStream luong = khung.getContext().getAssets().open(duongDan)) {
            Bitmap anh = BitmapFactory.decodeStream(luong);
            if (anh == null) {
                khung.setImageDrawable(null);
                return false;
            }
            khung.setImageBitmap(anh);
            return true;
        } catch (IOException loi) {
            khung.setImageDrawable(null);
            return false;
        }
    }
}
