package com.example.btl_mobile.GUI;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mobile.ADAPTER.sp_adapter;
import com.example.btl_mobile.DAO.SANPHAM_DAO;
import com.example.btl_mobile.DTO.SANPHAM_DTO;
import com.example.btl_mobile.R;

import java.util.ArrayList;
import java.util.List;

public class Main_sp_us extends AppCompatActivity {
    EditText etTimKiem;
    ListView lvDanhSach;
    SANPHAM_DAO sanPhamDAO;
    sp_adapter sanPhamUserAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sanpham_user);

        etTimKiem = findViewById(R.id.etTimKiem);
        lvDanhSach = findViewById(R.id.lvDanhSach);
        sanPhamDAO = new SANPHAM_DAO(this);

        loadDanhSach();

        // Setting up search functionality
        etTimKiem.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                timKiem();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    // Method to load the full product list into the ListView
    private void loadDanhSach() {
        Cursor cursor = sanPhamDAO.getSanPham();
        if (cursor != null) {
            List<SANPHAM_DTO> data = new ArrayList<>();
            while (cursor.moveToNext()) {
                String MASP = cursor.getString(0);
                String MALH = cursor.getString(1);
                String TENSP = cursor.getString(2);
                int SOLUONG = cursor.getInt(3);
                int GIA = Integer.parseInt(cursor.getString(4));
                byte[] HINHANH = cursor.getBlob(5);
                SANPHAM_DTO sanPhamDTO = new SANPHAM_DTO(MASP, MALH, TENSP, SOLUONG, GIA, HINHANH);
                data.add(sanPhamDTO);
            }
            sanPhamUserAdapter = new sp_adapter(this, R.layout.item_spuser, data);
            lvDanhSach.setAdapter(sanPhamUserAdapter);
            cursor.close();  // Close the cursor after using it
        }
    }


    private void timKiem() {
        String keyword = etTimKiem.getText().toString().trim();
        Cursor cursor = sanPhamDAO.timKiem(keyword);
        if (cursor != null) {
            List<SANPHAM_DTO> data = new ArrayList<>();
            while (cursor.moveToNext()) {
                String MASP = cursor.getString(0);
                String MALH = cursor.getString(1);
                String TENSP = cursor.getString(2);
                int SOLUONG = cursor.getInt(3);
                int GIA = Integer.parseInt(cursor.getString(4));
                byte[] HINHANH = cursor.getBlob(5);
                SANPHAM_DTO sanPhamDTO = new SANPHAM_DTO(MASP, MALH, TENSP, SOLUONG, GIA, HINHANH);
                data.add(sanPhamDTO);
            }
            sanPhamUserAdapter = new sp_adapter(this, R.layout.item_spuser, data);
            lvDanhSach.setAdapter(sanPhamUserAdapter);
            cursor.close();
        }
    }
}