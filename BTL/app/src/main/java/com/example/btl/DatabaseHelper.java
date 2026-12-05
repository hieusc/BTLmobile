package com.example.btl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Lưu điểm vào SQLite (CSDL nằm ngay trên điện thoại).
 * Bảng scores: id | name | mode | score | played_at
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "game.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE scores ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT NOT NULL, "
                + "mode TEXT NOT NULL, "
                + "score INTEGER NOT NULL, "
                + "played_at INTEGER NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS scores");
        onCreate(db);
    }

    /** Lưu điểm của 1 lượt chơi. */
    public void saveScore(String name, String mode, int score) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("mode", mode);
        values.put("score", score);
        values.put("played_at", System.currentTimeMillis());
        db.insert("scores", null, values);
        db.close();
    }

    /**
     * Lấy 5 người chơi có điểm cao nhất.
     * Mỗi người chỉ lấy điểm cao nhất của họ (GROUP BY name),
     * để 1 người chơi nhiều lần không chiếm hết bảng xếp hạng.
     */
    public List<String> getTop5() {
        List<String> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT name, MAX(score) AS best FROM scores "
                        + "GROUP BY name ORDER BY best DESC LIMIT 5", null);

        int rank = 1;
        while (cursor.moveToNext()) {
            String name = cursor.getString(0);
            int best = cursor.getInt(1);
            result.add(rank + ".  " + name + "  -  " + best + " điểm");
            rank++;
        }

        cursor.close();
        db.close();
        return result;
    }
}
