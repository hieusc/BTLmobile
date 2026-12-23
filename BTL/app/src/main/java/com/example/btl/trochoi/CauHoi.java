package com.example.btl.trochoi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CauHoi {

    public static final int DE = 1;
    public static final int TRUNG_BINH = 2;
    public static final int KHO = 3;
    public static final int SO_LUA_CHON = 4;

    private final String maCauHoi;
    private final int doKho;
    private final String chuDe;
    private final String hinhAnh;
    private final String noiDung;
    private final String dapAnDung;
    private final List<String> danhSachLuaChon = new ArrayList<>();

    public CauHoi(int doKho, String chuDe, String hinhAnh, String noiDung, String dapAnDung,
                  String dapAnSai1, String dapAnSai2, String dapAnSai3) {
        this("", doKho, chuDe, hinhAnh, noiDung, dapAnDung, dapAnSai1, dapAnSai2, dapAnSai3);
    }

    public CauHoi(String maCauHoi, int doKho, String chuDe, String hinhAnh, String noiDung,
                  String dapAnDung, String dapAnSai1, String dapAnSai2, String dapAnSai3) {
        this.maCauHoi = maCauHoi == null ? "" : maCauHoi;
        this.doKho = doKho;
        this.chuDe = chuDe;
        this.hinhAnh = hinhAnh;
        this.noiDung = noiDung;
        this.dapAnDung = dapAnDung;

        danhSachLuaChon.add(dapAnDung);
        danhSachLuaChon.add(dapAnSai1);
        danhSachLuaChon.add(dapAnSai2);
        danhSachLuaChon.add(dapAnSai3);
        Collections.shuffle(danhSachLuaChon);
    }

    public String layMaCauHoi() {
        return maCauHoi;
    }

    public int layDoKho() {
        return doKho;
    }

    public String layChuDe() {
        return chuDe;
    }

    public String layMa() {
        if (!maCauHoi.isEmpty()) {
            return maCauHoi;
        }
        return hinhAnh + "|" + noiDung + "|" + dapAnDung;
    }

    public String layHinhAnh() {
        return hinhAnh;
    }

    public boolean coHinhAnh() {
        return hinhAnh != null && !hinhAnh.isEmpty();
    }

    public String layNoiDung() {
        return noiDung;
    }

    public String layDapAnDung() {
        return dapAnDung;
    }

    public List<String> layDanhSachLuaChon() {
        return Collections.unmodifiableList(danhSachLuaChon);
    }

    public String layLuaChon(int viTri) {
        return danhSachLuaChon.get(viTri);
    }

    public int layViTriDapAnDung() {
        return danhSachLuaChon.indexOf(dapAnDung);
    }

    public boolean laDapAnDung(int viTri) {
        return viTri == layViTriDapAnDung();
    }
}
