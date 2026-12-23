package com.example.btl.trochoi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface LichSuCauHoi {

    List<String> layDaHoi(String ngan);

    void luuDaHoi(String ngan, List<String> danhSachMa);

    static LichSuCauHoi trongBoNho() {
        Map<String, List<String>> boNho = new HashMap<>();
        return new LichSuCauHoi() {
            @Override
            public List<String> layDaHoi(String ngan) {
                List<String> daHoi = boNho.get(ngan);
                return daHoi == null ? new ArrayList<>() : new ArrayList<>(daHoi);
            }

            @Override
            public void luuDaHoi(String ngan, List<String> danhSachMa) {
                boNho.put(ngan, new ArrayList<>(danhSachMa));
            }
        };
    }
}
