package com.example.hongtham.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.hongtham.database.DatabaseHelper;
import com.example.hongtham.model.ThietBi;
import java.util.ArrayList;
import java.util.List;

public class ThietBiDAO {
    private SQLiteDatabase db;

    public ThietBiDAO(Context context) {
        DatabaseHelper helper = new DatabaseHelper(context);
        db = helper.getWritableDatabase();
    }

    // Thêm thiết bị
    public long insert(ThietBi tb) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_TB_TEN, tb.getTenThietBi());
        values.put(DatabaseHelper.COL_TB_HANG, tb.getHang());
        values.put(DatabaseHelper.COL_TB_NAM_SX, tb.getNamSanXuat());
        values.put(DatabaseHelper.COL_TB_TINH_TRANG, tb.getTinhTrang());
        values.put(DatabaseHelper.COL_TB_MA_LOAI, tb.getMaLoai());
        return db.insert(DatabaseHelper.TABLE_THIET_BI, null, values);
    }

    // Sửa thiết bị
    public int update(ThietBi tb) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_TB_TEN, tb.getTenThietBi());
        values.put(DatabaseHelper.COL_TB_HANG, tb.getHang());
        values.put(DatabaseHelper.COL_TB_NAM_SX, tb.getNamSanXuat());
        values.put(DatabaseHelper.COL_TB_TINH_TRANG, tb.getTinhTrang());
        values.put(DatabaseHelper.COL_TB_MA_LOAI, tb.getMaLoai());
        return db.update(DatabaseHelper.TABLE_THIET_BI, values,
                DatabaseHelper.COL_TB_MA + " = ?", new String[]{String.valueOf(tb.getMaThietBi())});
    }

    // Xóa thiết bị
    public int delete(int maTB) {
        return db.delete(DatabaseHelper.TABLE_THIET_BI,
                DatabaseHelper.COL_TB_MA + " = ?", new String[]{String.valueOf(maTB)});
    }

    // Lấy tất cả thiết bị (kèm tên loại bằng JOIN)
    public List<ThietBi> getAll() {
        String sql = "SELECT tb.*, ltb." + DatabaseHelper.COL_LOAI_TEN + 
                     " FROM " + DatabaseHelper.TABLE_THIET_BI + " tb " +
                     " JOIN " + DatabaseHelper.TABLE_LOAI_THIET_BI + " ltb " +
                     " ON tb." + DatabaseHelper.COL_TB_MA_LOAI + " = ltb." + DatabaseHelper.COL_LOAI_MA;
        return getListFromCursor(db.rawQuery(sql, null));
    }

    // Liệt kê thiết bị theo loại
    public List<ThietBi> getThietBiByLoai(int maLoai) {
        String sql = "SELECT tb.*, ltb." + DatabaseHelper.COL_LOAI_TEN + 
                     " FROM " + DatabaseHelper.TABLE_THIET_BI + " tb " +
                     " JOIN " + DatabaseHelper.TABLE_LOAI_THIET_BI + " ltb " +
                     " ON tb." + DatabaseHelper.COL_TB_MA_LOAI + " = ltb." + DatabaseHelper.COL_LOAI_MA +
                     " WHERE tb." + DatabaseHelper.COL_TB_MA_LOAI + " = ?";
        return getListFromCursor(db.rawQuery(sql, new String[]{String.valueOf(maLoai)}));
    }

    /**
     * Tìm kiếm linh hoạt
     * @param namSX Giá trị năm
     * @param operator Toán tử so sánh (>, <, =)
     * @param tinhTrang Tình trạng thiết bị
     * @return Danh sách thiết bị thỏa điều kiện
     */
    public List<ThietBi> searchThietBiAdvanced(int namSX, String operator, String tinhTrang) {
        String sql = "SELECT tb.*, ltb." + DatabaseHelper.COL_LOAI_TEN +
                " FROM " + DatabaseHelper.TABLE_THIET_BI + " tb " +
                " JOIN " + DatabaseHelper.TABLE_LOAI_THIET_BI + " ltb " +
                " ON tb." + DatabaseHelper.COL_TB_MA_LOAI + " = ltb." + DatabaseHelper.COL_LOAI_MA +
                " WHERE tb." + DatabaseHelper.COL_TB_NAM_SX + " " + operator + " ? AND tb." + DatabaseHelper.COL_TB_TINH_TRANG + " = ?";
        return getListFromCursor(db.rawQuery(sql, new String[]{String.valueOf(namSX), tinhTrang}));
    }

    private List<ThietBi> getListFromCursor(Cursor cursor) {
        List<ThietBi> list = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                ThietBi tb = new ThietBi();
                tb.setMaThietBi(cursor.getInt(0));
                tb.setTenThietBi(cursor.getString(1));
                tb.setHang(cursor.getString(2));
                tb.setNamSanXuat(cursor.getInt(3));
                tb.setTinhTrang(cursor.getString(4));
                tb.setMaLoai(cursor.getInt(5));
                tb.setTenLoai(cursor.getString(6)); // Lấy từ cột JOIN
                list.add(tb);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return list;
    }
}
