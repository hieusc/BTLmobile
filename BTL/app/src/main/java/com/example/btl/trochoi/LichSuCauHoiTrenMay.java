package com.example.btl.trochoi;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.List;

/**
 * Lịch sử câu đã hỏi lưu bằng SharedPreferences: tắt ứng dụng mở lại
 * vẫn nhớ, nên lượt chơi mới không lặp lại câu của các lượt gần đây.
 * Danh sách mã câu được lưu dưới dạng mảng JSON để giữ đúng thứ tự đã hỏi.
 */
public class LichSuCauHoiTrenMay implements LichSuCauHoi {

    private static final String TEN_BO_NHO = "lich_su_cau_hoi";
    private static final String TIEN_TO_KHOA = "da_hoi_";

    private final SharedPreferences boNho;

    public LichSuCauHoiTrenMay(Context nguCanh) {
        boNho = nguCanh.getApplicationContext().getSharedPreferences(TEN_BO_NHO, Context.MODE_PRIVATE);
    }

    @Override
    public List<String> layDaHoi(String ngan) {
        List<String> daHoi = new ArrayList<>();
        String daLuu = boNho.getString(TIEN_TO_KHOA + ngan, null);
        if (daLuu == null) {
            return daHoi;
        }
        try {
            JSONArray mang = new JSONArray(daLuu);
            for (int i = 0; i < mang.length(); i++) {
                daHoi.add(mang.getString(i));
            }
        } catch (JSONException loi) {
            daHoi.clear(); // dữ liệu hỏng hoặc định dạng cũ: coi như chưa hỏi câu nào
        }
        return daHoi;
    }

    @Override
    public void luuDaHoi(String ngan, List<String> danhSachMa) {
        boNho.edit().putString(TIEN_TO_KHOA + ngan, new JSONArray(danhSachMa).toString()).apply();
    }
}
