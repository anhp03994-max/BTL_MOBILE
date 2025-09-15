package com.example.btl_mobile.GUI;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.btl_mobile.DAO.HOADON_DAO;
import com.example.btl_mobile.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import androidx.appcompat.app.AppCompatActivity;

public class Mainthongke extends AppCompatActivity {
    Button btDoanhThu, btBanChay, btLamMoi;
    EditText etNgayBD, etNgayKT;
    TextView tvBanchay, tvDoanhthu;
    HOADON_DAO thongKeDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.thongke);

        // Initialize UI elements
        btDoanhThu = findViewById(R.id.btDoanhThu);
        btBanChay = findViewById(R.id.btBanChay);
        etNgayBD = findViewById(R.id.etNgayBD);
        etNgayKT = findViewById(R.id.etNgayKT);
        tvDoanhthu = findViewById(R.id.tvDoanhThu);
        tvBanchay = findViewById(R.id.tvBanChay);

        // Initialize DAO
        thongKeDAO = new HOADON_DAO(this);

        // Handle "Doanh Thu" button click
        btDoanhThu.setOnClickListener(v -> {
            String ngayBD = etNgayBD.getText().toString();
            String ngayKT = etNgayKT.getText().toString();
            if (ngayBD.isEmpty() || ngayKT.isEmpty()) {
                Toast.makeText(Mainthongke.this, "Không được bỏ trống", Toast.LENGTH_SHORT).show();
            } else {
                thongKeDoanhThu(ngayBD, ngayKT);
            }
        });

        // Handle "Bán Chạy" button click
        btBanChay.setOnClickListener(v -> {
            String ngayBD = etNgayBD.getText().toString();
            String ngayKT = etNgayKT.getText().toString();
            if (ngayBD.isEmpty() || ngayKT.isEmpty()) {
                Toast.makeText(Mainthongke.this, "Không được bỏ trống", Toast.LENGTH_SHORT).show();
            } else {
                thongKeSanPhamBanChay(ngayBD, ngayKT);
            }
        });

        // Handle "Làm Mới" button click
       
    }

    // Fetch and display revenue data
    private void thongKeDoanhThu(String ngayBD, String ngayKT) {
        Cursor cursor = thongKeDAO.thongKeDoanhThu(ngayBD, ngayKT);
        StringBuilder result = new StringBuilder();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                long doanhThu = cursor.getLong(0);
                String ngayTao = cursor.getString(1);
                result.append("Ngày tạo: ").append(ngayTao)
                      .append("\nDoanh thu: ").append(doanhThu).append(" VNĐ\n\n");
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (result.length() == 0) {
            result.append("Không có dữ liệu doanh thu cho khoảng thời gian này.");
        }

        tvDoanhthu.setText(result.toString());
    }

    // Fetch and display top-selling products
    private void thongKeSanPhamBanChay(String ngayBD, String ngayKT) {
        Cursor cursor = thongKeDAO.TOP(ngayBD, ngayKT);
        StringBuilder result = new StringBuilder();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String maSanPham = cursor.getString(0);
                String tenSanPham = cursor.getString(1);
                int tongSoLuongBan = cursor.getInt(2);
                String ngayTao = cursor.getString(3);
                result.append("Mã sản phẩm: ").append(maSanPham)
                      .append("\nTên sản phẩm: ").append(tenSanPham)
                      .append("\nTổng số lượng bán: ").append(tongSoLuongBan)
                      .append("\nNgày tạo: ").append(ngayTao).append("\n\n");
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (result.length() == 0) {
            result.append("Không có dữ liệu sản phẩm bán chạy cho khoảng thời gian này.");
        }

        tvBanchay.setText(result.toString());
    }

    // Validate date format
    private boolean isValidDate(String date) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

}