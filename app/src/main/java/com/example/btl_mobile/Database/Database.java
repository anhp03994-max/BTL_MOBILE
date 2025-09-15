package com.example.btl_mobile.Database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

public class Database extends SQLiteOpenHelper {

    public Database(@Nullable Context context) {
        super(context, "QLCF.sqlite", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS TAIKHOAN(" +
                "TENDANGNHAP TEXT PRIMARY KEY, " +
                "MATKHAU TEXT , " +
                "TEN TEXT, " +
                "EMAIL TEXT, " +
                "QUYEN TEXT)");


        db.execSQL("CREATE TABLE IF NOT EXISTS LOAIHANG(" +
                "MALOAI TEXT PRIMARY KEY, " +
                "TENLOAI TEXT ," +
                "MOTA TEXT)");

        db.execSQL("CREATE TABLE IF NOT EXISTS SANPHAM(" +
                "MASP TEXT PRIMARY KEY, " +
                "MALOAI TEXT, " +
                "TENSP TEXT, " +
                "SOLUONG INT, " +
                "GIA INT, " +
                "HINHANH BLOB, " +
                "FOREIGN KEY (MALOAI) REFERENCES LOAIHANG(MALOAI)ON DELETE CASCADE ON UPDATE CASCADE)");

        db.execSQL("CREATE TABLE IF NOT EXISTS HOADON (" +
                "MAHD TEXT PRIMARY KEY, " +
                "NGAYLAP DATE, " +
                "TENDANGNHAP TEXT, " +
                "MASP TEXT, " +
                "SOLUONG INT, " +
                "GIA INT, " +
                "THANHTIEN INT, " +
                "FOREIGN KEY (MASP) REFERENCES SANPHAM(MASP) ON DELETE CASCADE ON UPDATE CASCADE," +
                "FOREIGN KEY (TENDANGNHAP) REFERENCES TAIKHOAN(TENDANGNHAP) ON DELETE CASCADE ON UPDATE CASCADE)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS TAIKHOAN");
        db.execSQL("DROP TABLE IF EXISTS LOAIHANG");
        db.execSQL("DROP TABLE IF EXISTS SANPHAM");
        db.execSQL("DROP TABLE IF EXISTS HOADON");

        onCreate(db);
    }
}