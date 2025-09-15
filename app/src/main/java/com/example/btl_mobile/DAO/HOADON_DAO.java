package com.example.btl_mobile.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.Nullable;

import com.example.btl_mobile.DTO.HOADON_DTO;
import com.example.btl_mobile.Database.Database;

public class HOADON_DAO extends Database {

    public HOADON_DAO(@Nullable Context context) {
        super(context);
    }

    // Insert a new invoice
    public boolean ThemHoaDon(HOADON_DTO hoaDon) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("MAHD", hoaDon.getMAHD());
        contentValues.put("NGAYLAP", hoaDon.getNGAYLAP());
        contentValues.put("TENDANGNHAP", hoaDon.getTENDANGNHAP());
        contentValues.put("MASP", hoaDon.getMASP());
        contentValues.put("SOLUONG", hoaDon.getSOLUONG());
        contentValues.put("GIA", hoaDon.getGIA());
        contentValues.put("THANHTIEN", hoaDon.getTHANHTIEN());
        long result = db.insert("HOADON", null, contentValues);
        db.close();
        return result != -1;
    }


    public boolean SuaHoaDon(HOADON_DTO hoaDon) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("NGAYLAP", hoaDon.getNGAYLAP());
        values.put("TENDANGNHAP", hoaDon.getTENDANGNHAP());
        values.put("MASP", hoaDon.getMASP());
        values.put("SOLUONG", hoaDon.getSOLUONG());
        values.put("GIA", hoaDon.getGIA());
        values.put("THANHTIEN", hoaDon.getTHANHTIEN());
        int result = db.update("HOADON", values, "MAHD = ?", new String[]{hoaDon.getMAHD()});
        db.close();
        return result > 0;
    }

    // Delete an invoice
    public boolean XoaHoaDon(String maHD) {
        SQLiteDatabase db = getWritableDatabase();
        int result = db.delete("HOADON", "MAHD = ?", new String[]{maHD});
        db.close();
        return result > 0;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM HOADON", null);
    }


    public Cursor timKiem(String keyword) {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM HOADON WHERE MAHD LIKE ? OR NGAYLAP LIKE ?",
                new String[]{"%" + keyword + "%", "%" + keyword + "%"}
        );
    }

    public Cursor getMa() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT MASP FROM SANPHAM", null);
    }

    public Cursor getTen() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT TENDANGNHAP FROM TAIKHOAN", null);
    }

    public Cursor thongKeDoanhThu(String ngay1, String ngay2) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT SUM(HOADON.THANHTIEN) AS DOANHTHU, HOADON.NGAYLAP AS NGAYLAP " +
                "FROM HOADON " +
                "WHERE HOADON.NGAYLAP BETWEEN ? AND ? " +
                "GROUP BY HOADON.NGAYLAP";

        String[] selectionArgs = {ngay1, ngay2};
        return db.rawQuery(query, selectionArgs);
    };
    public Cursor TOP(String ngay1, String ngay2) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT SANPHAM.MASP, SANPHAM.TENSP, SUM(HOADON.SOLUONG) AS SOLUONG, SUM(HOADON.SOLUONG) AS TongSoLuongBan, HOADON.NGAYLAP AS NgayTao " +
                "FROM SANPHAM " +
                "INNER JOIN HOADON ON SANPHAM.MASP = HOADON.MASP " +
                "WHERE HOADON.NGAYLAP BETWEEN ? AND ? " +
                "GROUP BY SANPHAM.MASP, HOADON.NGAYLAP " +
                "ORDER BY TongSoLuongBan DESC";

        String[] selectionArgs = {ngay1, ngay2};
        return db.rawQuery(query, selectionArgs);
    }
}
