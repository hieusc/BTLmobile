package com.example.btl.tienich;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

import java.io.IOException;
import java.io.InputStream;

/** Nạp hình ảnh ngoại tuyến từ thư mục assets cho chế độ Đuổi hình bắt chữ. */
public final class HinhGoiY {

    private HinhGoiY() {
    }

    /**
     * Hiển thị ảnh từ đường dẫn trong thư mục assets vào ImageView.
     *
     * @return true nếu nạp ảnh thành công, false nếu thiếu đường dẫn hoặc lỗi đọc tệp.
     */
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
