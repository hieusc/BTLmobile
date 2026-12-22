package com.example.btl.trochoi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Mô hình một câu hỏi trong trò chơi.
 * - maCauHoi: mã định danh duy nhất (ví dụ "dh_01" cho chế độ đuổi hình bắt chữ).
 * - doKho: DE, TRUNG_BINH hoặc KHO (dùng để xếp câu trên thang điểm).
 * - chuDe: nhãn chủ đề hiện phía trên câu hỏi, ví dụ "Địa lý".
 * - hinhAnh: đường dẫn ảnh trong thư mục assets cho chế độ đuổi hình bắt chữ (đố chữ để chuỗi rỗng).
 * - noiDung: nội dung câu hỏi (chế độ đuổi hình bắt chữ để chuỗi rỗng).
 * - dapAnDung: đáp án đúng.
 * - danhSachLuaChon: 4 phương án đã được xáo trộn ngẫu nhiên.
 */
public class CauHoi {

    // ===== 1. HẰNG SỐ =====
    public static final int DE = 1;
    public static final int TRUNG_BINH = 2;
    public static final int KHO = 3;
    public static final int SO_LUA_CHON = 4;

    // ===== 2. DỮ LIỆU CÂU HỎI =====
    private final String maCauHoi;
    private final int doKho;
    private final String chuDe;
    private final String hinhAnh;
    private final String noiDung;
    private final String dapAnDung;
    private final List<String> danhSachLuaChon = new ArrayList<>();

    // ===== 3. KHỞI TẠO =====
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
        Collections.shuffle(danhSachLuaChon); // Đảo vị trí để đáp án đúng không cố định ở 1 nút
    }

    // ===== 4. TRUY XUẤT =====
    public String layMaCauHoi() {
        return maCauHoi;
    }

    public int layDoKho() {
        return doKho;
    }

    public String layChuDe() {
        return chuDe;
    }

    /** Mã nhận diện duy nhất của câu, dùng để ghi nhớ câu đã hỏi ở các lượt trước. */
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

    // ===== 5. KIỂM TRA ĐÁP ÁN =====
    public int layViTriDapAnDung() {
        return danhSachLuaChon.indexOf(dapAnDung);
    }

    public boolean laDapAnDung(int viTri) {
        return viTri == layViTriDapAnDung();
    }
}
