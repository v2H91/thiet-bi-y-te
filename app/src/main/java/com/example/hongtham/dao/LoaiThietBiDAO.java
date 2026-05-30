package com.example.hongtham.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.hongtham.database.DatabaseHelper;
import com.example.hongtham.model.LoaiThietBi;
import java.util.ArrayList;
import java.util.List;

public class LoaiThietBiDAO {
    private SQLiteDatabase db;

    public LoaiThietBiDAO(Context context) {
        DatabaseHelper helper = new DatabaseHelper(context);
        db = helper.getWritableDatabase();
    }

    // Thêm loại thiết bị
    public long insert(LoaiThietBi loai) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_LOAI_TEN, loai.getTenLoai());
        return db.insert(DatabaseHelper.TABLE_LOAI_THIET_BI, null, values);
    }

    // Sửa loại thiết bị
    public int update(LoaiThietBi loai) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_LOAI_TEN, loai.getTenLoai());
        return db.update(DatabaseHelper.TABLE_LOAI_THIET_BI, values,
                DatabaseHelper.COL_LOAI_MA + " = ?", new String[]{String.valueOf(loai.getMaLoai())});
    }

    // Xóa loại thiết bị
    public int delete(int maLoai) {
        return db.delete(DatabaseHelper.TABLE_LOAI_THIET_BI,
                DatabaseHelper.COL_LOAI_MA + " = ?", new String[]{String.valueOf(maLoai)});
    }

    // Lấy danh sách loại thiết bị
    public List<LoaiThietBi> getAll() {
        List<LoaiThietBi> list = new ArrayList<>();
        Cursor cursor = db.query(DatabaseHelper.TABLE_LOAI_THIET_BI, null, null, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                LoaiThietBi loai = new LoaiThietBi();
                loai.setMaLoai(cursor.getInt(0));
                loai.setTenLoai(cursor.getString(1));
                list.add(loai);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return list;
    }
}
