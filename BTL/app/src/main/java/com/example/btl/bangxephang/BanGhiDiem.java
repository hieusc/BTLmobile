package com.example.btl.bangxephang;

/**
 * Một dòng dữ liệu trong bảng xếp hạng Top 5.
 */
public class BanGhiDiem {

    private final String maNguoiDung; // UID Firebase, có thể null với dữ liệu cũ
    private final String tenNguoiChoi;
    private final String cheDo;
    private final int diemCaoNhat;

    public BanGhiDiem(String maNguoiDung, String tenNguoiChoi, String cheDo, int diemCaoNhat) {
        this.maNguoiDung = maNguoiDung;
        this.tenNguoiChoi = tenNguoiChoi;
        this.cheDo = cheDo;
        this.diemCaoNhat = diemCaoNhat;
    }

    public String layMaNguoiDung() {
        return maNguoiDung;
    }

    public String layTenNguoiChoi() {
        return tenNguoiChoi;
    }

    public String layCheDo() {
        return cheDo;
    }

    public int layDiemCaoNhat() {
        return diemCaoNhat;
    }
}
