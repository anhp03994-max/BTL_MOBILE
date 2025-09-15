package com.example.btl_mobile.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.Nullable;

import com.example.btl_mobile.DTO.LOAIHANG_DTO;
import com.example.btl_mobile.DTO.SANPHAM_DTO;
import com.example.btl_mobile.DTO.TAIKHOAN_DTO;
import com.example.btl_mobile.Database.Database;

import java.util.ArrayList;
import java.util.List;

public class SANPHAM_DAO extends Database {

    public SANPHAM_DAO(@Nullable Context context) {
        super(context);
    }

    public boolean Themsp(SANPHAM_DTO sp) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("MASP", sp.getMASP());
        contentValues.put("MALOAI", sp.getMALOAI());
        contentValues.put("TENSP", sp.getTENSP());
        contentValues.put("SOLUONG", sp.getSOLUONG());
        contentValues.put("GIA", sp.getGIA());
        contentValues.put("HINHANH", sp.getHINHANH());
        long result = db.insert("SANPHAM", null, contentValues);
        if (result == -1)
            return false;
        db.close();
        return true;

    }

    public boolean Suasp(SANPHAM_DTO sp) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MALOAI", sp.getMALOAI());
        values.put("TENSP", sp.getTENSP());
        values.put("SOLUONG", sp.getSOLUONG());
        values.put("GIA", sp.getGIA());
        values.put("HINHANH", sp.getHINHANH());
        boolean result = db.update("SANPHAM", values, "MASP = ?", new String[]{sp.getMASP()}) > 0;
        db.close();
        return result;
    }

    public boolean Xoasp(String maSP) {
        SQLiteDatabase db = getWritableDatabase();
        boolean result = db.delete("SANPHAM", "MASP = ?", new String[]{maSP}) > 0;
        db.close();
        return result;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM SANPHAM", null);
    }

    public Cursor timKiem(String keyword) {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM SANPHAM WHERE MASP LIKE ? OR TENSP LIKE ? OR MALOAI LIKE ?",
                new String[]{"%" + keyword + "%", "%" + keyword + "%"}
        );
    }

    public Cursor getMa() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT MALOAI FROM LOAIHANG", null);
    }

    public Cursor getSanPham() {
        String selectQuery = "SELECT SanPham.* FROM SANPHAM JOIN LOAIHANG ON SanPham.MALOAI = LOAIHANG.MALOAI";
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(selectQuery, null);
    }
}



