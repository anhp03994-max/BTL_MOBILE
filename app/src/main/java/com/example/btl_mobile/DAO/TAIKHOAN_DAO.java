package com.example.btl_mobile.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;

import androidx.annotation.Nullable;

import com.example.btl_mobile.DTO.TAIKHOAN_DTO;
import com.example.btl_mobile.Database.Database;

public class TAIKHOAN_DAO extends Database {

    public TAIKHOAN_DAO(@Nullable Context context) {
        super(context);
    }

    public boolean ThemTk(TAIKHOAN_DTO tk) {
        SQLiteDatabase db=getWritableDatabase();
        ContentValues contentValues=new ContentValues();
            contentValues.put("TENDANGNHAP", tk.getTENDANGNHAP());
            contentValues.put("MATKHAU", tk.getMATKHAU());
            contentValues.put("TEN", tk.getTEN());
            contentValues.put("EMAIL", tk.getEMAIL());
            contentValues.put("QUYEN", tk.getQUYEN());

        long result=db.insert("TAIKHOAN",null,contentValues);
        db.close();
        return result>0;
    }

    public boolean KtraEmail(String email) {
        SQLiteDatabase db = null;
        Cursor cursor = null;
        try {
            db = getReadableDatabase();
            cursor = db.rawQuery("SELECT * FROM TAIKHOAN WHERE EMAIL = ?", new String[]{email});
            return cursor.getCount() > 0;
        } catch (SQLiteException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }
    }

    public boolean ktraDN(String tenDangNhap, String matKhau) {
        SQLiteDatabase db = null;
        Cursor cursor = null;
        try {
            db = getReadableDatabase();
            String query = "SELECT * FROM TAIKHOAN WHERE TENDANGNHAP = ? AND MATKHAU = ?";
            cursor = db.rawQuery(query, new String[]{tenDangNhap, matKhau});
            boolean exists = cursor.getCount() > 0;
            return exists;
        } catch (SQLiteException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }
    }
    public String getQuyen(String tenDangNhap) {
    SQLiteDatabase db = null;
    Cursor cursor = null;
    try {
        db = getReadableDatabase();
        String query = "SELECT QUYEN FROM TAIKHOAN WHERE TENDANGNHAP = ?";
        cursor = db.rawQuery(query, new String[]{tenDangNhap});

        if (cursor != null && cursor.moveToFirst()) {
            int quyenColumnIndex = cursor.getColumnIndex("QUYEN");
            if (quyenColumnIndex != -1) {
                return cursor.getString(quyenColumnIndex);
            } else {
                return null;
            }
        }
        return null;
    } catch (SQLiteException e) {
        e.printStackTrace();
        return null;
    } finally {
        if (cursor != null) cursor.close();
        if (db != null) db.close();
    }
}



    public Cursor getAllData() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM TaiKhoan", null);
    }


    public Cursor TimKiem(String keyword) {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM TAIKHOAN WHERE TENDANGNHAP LIKE ? OR TEN LIKE ? OR EMAIL LIKE ?",
                new String[]{"%" + keyword + "%", "%" + keyword + "%", "%" + keyword + "%"}
        );
    }

    public boolean SuaTk(TAIKHOAN_DTO taiKhoan) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MATKHAU", taiKhoan.getMATKHAU());
        values.put("TEN", taiKhoan.getTEN());
        values.put("EMAIL", taiKhoan.getEMAIL());
        values.put("QUYEN", taiKhoan.getQUYEN());
        boolean result = db.update("TAIKHOAN", values, "TENDANGNHAP = ?", new String[]{taiKhoan.getTENDANGNHAP()}) > 0;
        db.close();
        return result;
    }

    public boolean XoaTk(String tenDangNhap) {
        SQLiteDatabase db = getWritableDatabase();
        boolean result = db.delete("TAIKHOAN", "TENDANGNHAP = ?", new String[]{tenDangNhap}) > 0;
        db.close();
        return result;
    }
}
