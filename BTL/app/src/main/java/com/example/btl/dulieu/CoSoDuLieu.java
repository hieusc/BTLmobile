package com.example.btl.dulieu;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Handler;
import android.os.Looper;

import com.example.btl.bangxephang.BanGhiDiem;
import com.example.btl.trochoi.CheDoChoi;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Cơ sở dữ liệu SQLite cục bộ (mẫu Singleton).
 * Mọi thao tác đọc/ghi bất đồng bộ chạy trên luồng nền (ExecutorService)
 * để không chặn giao diện (Main Thread).
 *
 * Bảng bang_diem lưu thêm ma_nguoi_dung (UID Firebase) để bảng xếp hạng
 * gộp điểm theo tài khoản thay vì theo tên (hai người trùng tên không bị gộp).
 */
public class CoSoDuLieu extends SQLiteOpenHelper {

    // =====================================================================
    // 1. CẤU TRÚC CƠ SỞ DỮ LIỆU
    // =====================================================================
    private static final String TEN_CSDL = "game.db";
    private static final int PHIEN_BAN_CSDL = 3;

    private static final String BANG_DIEM = "bang_diem";
    private static final String COT_MA = "ma";
    private static final String COT_MA_NGUOI_DUNG = "ma_nguoi_dung";
    private static final String COT_TEN_NGUOI_CHOI = "ten_nguoi_choi";
    private static final String COT_CHE_DO = "che_do";
    private static final String COT_DIEM = "diem";
    private static final String COT_THOI_GIAN_CHOI = "thoi_gian_choi";

    /** Bảng của phiên bản 1–2 (tên tiếng Anh), chỉ dùng khi nâng cấp dữ liệu cũ. */
    private static final String BANG_CU = "scores";

    private static final String CAU_LENH_TAO_BANG = "CREATE TABLE " + BANG_DIEM + " ("
            + COT_MA + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COT_MA_NGUOI_DUNG + " TEXT, "
            + COT_TEN_NGUOI_CHOI + " TEXT NOT NULL, "
            + COT_CHE_DO + " TEXT NOT NULL, "
            + COT_DIEM + " INTEGER NOT NULL, "
            + COT_THOI_GIAN_CHOI + " INTEGER NOT NULL)";

    // =====================================================================
    // 2. SINGLETON VÀ LUỒNG NỀN
    // =====================================================================
    private static volatile CoSoDuLieu thucThe;

    private final ExecutorService boThucThiNen = Executors.newSingleThreadExecutor();
    private final Handler boXuLyChinh = new Handler(Looper.getMainLooper());

    public interface KhiLuuXong {
        void khiXong();
    }

    public interface KhiCoTop5 {
        void khiCoDuLieu(List<BanGhiDiem> danhSach);
    }

    public interface KhiCoKyLuc {
        /** -1 nghĩa là chưa chơi chế độ đó lần nào. */
        void khiCoKyLuc(int kyLucLeoThang, int kyLucDuoiHinh);
    }

    private CoSoDuLieu(Context nguCanh) {
        super(nguCanh.getApplicationContext(), TEN_CSDL, null, PHIEN_BAN_CSDL);
    }

    /** Lấy thể hiện duy nhất, an toàn đa luồng (double-checked locking). */
    public static CoSoDuLieu layThucThe(Context nguCanh) {
        if (thucThe == null) {
            synchronized (CoSoDuLieu.class) {
                if (thucThe == null) {
                    thucThe = new CoSoDuLieu(nguCanh);
                }
            }
        }
        return thucThe;
    }

    // =====================================================================
    // 3. TẠO VÀ NÂNG CẤP BẢNG
    // =====================================================================
    @Override
    public void onCreate(SQLiteDatabase csdl) {
        csdl.execSQL(CAU_LENH_TAO_BANG);
    }

    @Override
    public void onUpgrade(SQLiteDatabase csdl, int phienBanCu, int phienBanMoi) {
        if (phienBanCu < 2) {
            // Phiên bản 1 lưu chế độ bằng tiếng Anh
            csdl.execSQL("UPDATE " + BANG_CU + " SET mode = ? WHERE mode = ?",
                    new String[]{CheDoChoi.DO_CHU, "text"});
            csdl.execSQL("UPDATE " + BANG_CU + " SET mode = ? WHERE mode = ?",
                    new String[]{CheDoChoi.DUOI_HINH, "picture"});
        }
        if (phienBanCu < 3) {
            // Phiên bản 3: đổi sang bảng/cột tiếng Việt và thêm mã người dùng, giữ nguyên điểm cũ
            csdl.execSQL(CAU_LENH_TAO_BANG);
            csdl.execSQL("INSERT INTO " + BANG_DIEM + " ("
                    + COT_TEN_NGUOI_CHOI + ", " + COT_CHE_DO + ", " + COT_DIEM + ", " + COT_THOI_GIAN_CHOI + ")"
                    + " SELECT name, mode, score, played_at FROM " + BANG_CU);
            csdl.execSQL("DROP TABLE IF EXISTS " + BANG_CU);
        }
    }

    // =====================================================================
    // 4. LƯU ĐIỂM
    // =====================================================================
    public void luuDiem(String maNguoiDung, String tenNguoiChoi, String cheDo, int diemSo) {
        SQLiteDatabase csdl = getWritableDatabase();
        ContentValues giaTri = new ContentValues();
        giaTri.put(COT_MA_NGUOI_DUNG, maNguoiDung);
        giaTri.put(COT_TEN_NGUOI_CHOI, tenNguoiChoi);
        giaTri.put(COT_CHE_DO, cheDo);
        giaTri.put(COT_DIEM, diemSo);
        giaTri.put(COT_THOI_GIAN_CHOI, System.currentTimeMillis());
        csdl.insert(BANG_DIEM, null, giaTri);
    }

    public void luuDiemBatDongBo(String maNguoiDung, String tenNguoiChoi, String cheDo, int diemSo,
                                 KhiLuuXong langNghe) {
        boThucThiNen.execute(() -> {
            luuDiem(maNguoiDung, tenNguoiChoi, cheDo, diemSo);
            if (langNghe != null) {
                boXuLyChinh.post(langNghe::khiXong);
            }
        });
    }

    // =====================================================================
    // 5. TRUY VẤN TOP 5
    // =====================================================================
    /**
     * Top 5 điểm cao nhất theo chế độ (hoặc tất cả).
     * Gộp theo tài khoản (ma_nguoi_dung); dữ liệu cũ chưa có mã thì gộp theo tên không phân biệt hoa/thường.
     */
    public List<BanGhiDiem> layTop5(String cheDoLoc) {
        List<BanGhiDiem> ketQua = new ArrayList<>();
        SQLiteDatabase csdl = getReadableDatabase();

        boolean locTheoCheDo = cheDoLoc != null
                && !cheDoLoc.isEmpty()
                && !CheDoChoi.TAT_CA.equals(cheDoLoc);

        String cauLenhSql = "SELECT " + COT_MA_NGUOI_DUNG + ", " + COT_TEN_NGUOI_CHOI + ", " + COT_CHE_DO
                + ", MAX(" + COT_DIEM + ") AS diem_cao_nhat"
                + " FROM " + BANG_DIEM
                + (locTheoCheDo ? " WHERE " + COT_CHE_DO + " = ?" : "")
                + " GROUP BY COALESCE(" + COT_MA_NGUOI_DUNG + ", LOWER(" + COT_TEN_NGUOI_CHOI + "))"
                + " ORDER BY diem_cao_nhat DESC, " + COT_THOI_GIAN_CHOI + " ASC LIMIT 5";
        String[] thamSo = locTheoCheDo ? new String[]{cheDoLoc} : null;

        try (Cursor conTro = csdl.rawQuery(cauLenhSql, thamSo)) {
            while (conTro.moveToNext()) {
                ketQua.add(new BanGhiDiem(
                        conTro.getString(0),
                        conTro.getString(1),
                        conTro.getString(2),
                        conTro.getInt(3)));
            }
        }
        return ketQua;
    }

    public void layTop5BatDongBo(String cheDoLoc, KhiCoTop5 langNghe) {
        boThucThiNen.execute(() -> {
            List<BanGhiDiem> danhSach = layTop5(cheDoLoc);
            if (langNghe != null) {
                boXuLyChinh.post(() -> langNghe.khiCoDuLieu(danhSach));
            }
        });
    }

    // =====================================================================
    // 6. KỶ LỤC CÁ NHÂN (HIỆN TRÊN THẺ CHẾ ĐỘ Ở TRANG CHỦ)
    // =====================================================================
    /** Điểm cao nhất của một tài khoản ở một chế độ; -1 nếu chưa chơi lần nào. */
    public int layKyLuc(String maNguoiDung, String cheDo) {
        String cauLenhSql = "SELECT MAX(" + COT_DIEM + ") FROM " + BANG_DIEM
                + " WHERE " + COT_MA_NGUOI_DUNG + " = ? AND " + COT_CHE_DO + " = ?";
        try (Cursor conTro = getReadableDatabase().rawQuery(cauLenhSql, new String[]{maNguoiDung, cheDo})) {
            if (conTro.moveToFirst() && !conTro.isNull(0)) {
                return conTro.getInt(0);
            }
        }
        return -1;
    }

    public void layKyLucBatDongBo(String maNguoiDung, KhiCoKyLuc langNghe) {
        boThucThiNen.execute(() -> {
            int leoThang = layKyLuc(maNguoiDung, CheDoChoi.DO_CHU);
            int duoiHinh = layKyLuc(maNguoiDung, CheDoChoi.DUOI_HINH);
            boXuLyChinh.post(() -> langNghe.khiCoKyLuc(leoThang, duoiHinh));
        });
    }
}
