package com.example.btl_mobile.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;

import androidx.annotation.Nullable;

import com.example.btl_mobile.DTO.LOAIHANG_DTO;
import com.example.btl_mobile.Database.Database;

public class LOAIHANG_DAO extends Database{
    public LOAIHANG_DAO(@Nullable Context context) {
        super(context);
    }
    public boolean ThemLH(LOAIHANG_DTO lh){
        SQLiteDatabase db=getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put("MALOAI",lh.getMALOAI());
        values.put("TENLOAI",lh.getTENLOAI());
        values.put("MOTA",lh.getMOTA());
        long result=db.insert("LOAIHANG",null,values);
        db.close();
        return result>0;
    }

    public boolean SuaLH(LOAIHANG_DTO lh){
        SQLiteDatabase db=getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put("TENLOAI",lh.getTENLOAI());
        values.put("MOTA",lh.getMOTA());
        boolean result = db.update("LOAIHANG", values, "MALOAI = ?", new String[]{lh.getMALOAI()}) > 0;
        db.close();
        return result;
    }

    public boolean xoaLoaiHang(String maLH) {
        SQLiteDatabase db = getWritableDatabase();
        boolean result = db.delete("LOAIHANG", "MALOAI = ?", new String[]{maLH}) > 0;
        db.close();
        return result;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM LOAIHANG", null);
    }
    public Cursor timKiem(String keyword) {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM LOAIHANG WHERE MALOAI LIKE ? OR TENLOAI LIKE ?",
                new String[]{"%" + keyword + "%", "%" + keyword + "%"}
        );
    }

}