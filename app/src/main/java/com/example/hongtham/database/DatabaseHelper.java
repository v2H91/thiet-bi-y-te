package com.example.hongtham.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "YTeManager.db";
    private static final int DATABASE_VERSION = 3;

    // Tên bảng
    public static final String TABLE_LOAI_THIET_BI = "LoaiThietBi";
    public static final String TABLE_THIET_BI = "ThietBi";

    // Cột bảng LoaiThietBi
    public static final String COL_LOAI_MA = "maLoai";
    public static final String COL_LOAI_TEN = "tenLoai";

    // Cột bảng ThietBi
    public static final String COL_TB_MA = "maThietBi";
    public static final String COL_TB_TEN = "tenThietBi";
    public static final String COL_TB_HANG = "hang";
    public static final String COL_TB_NAM_SX = "namSanXuat";
    public static final String COL_TB_TINH_TRANG = "tinhTrang";
    public static final String COL_TB_MA_LOAI = "maLoai";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng LoaiThietBi
        String createTableLoai = "CREATE TABLE " + TABLE_LOAI_THIET_BI + " (" +
                COL_LOAI_MA + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_LOAI_TEN + " TEXT NOT NULL)";
        db.execSQL(createTableLoai);

        // Tạo bảng ThietBi
        String createTableThietBi = "CREATE TABLE " + TABLE_THIET_BI + " (" +
                COL_TB_MA + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TB_TEN + " TEXT NOT NULL, " +
                COL_TB_HANG + " TEXT, " +
                COL_TB_NAM_SX + " INTEGER, " +
                COL_TB_TINH_TRANG + " TEXT, " +
                COL_TB_MA_LOAI + " INTEGER, " +
                "FOREIGN KEY(" + COL_TB_MA_LOAI + ") REFERENCES " + TABLE_LOAI_THIET_BI + "(" + COL_LOAI_MA + "))";
        db.execSQL(createTableThietBi);
        
        // Chèn dữ liệu mẫu
        db.execSQL("INSERT INTO " + TABLE_LOAI_THIET_BI + " (tenLoai) VALUES ('Máy siêu âm'), ('Máy X-quang'), ('Máy đo huyết áp'), ('Máy xét nghiệm'), ('Thiết bị hỗ trợ thở')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_THIET_BI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAI_THIET_BI);
        onCreate(db);
    }
}
