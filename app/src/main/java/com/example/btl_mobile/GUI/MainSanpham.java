package com.example.btl_mobile.GUI;

import android.graphics.BitmapFactory;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mobile.ADAPTER.SANPHAM_ADAPTER;
import com.example.btl_mobile.DAO.SANPHAM_DAO;
import com.example.btl_mobile.DAO.LOAIHANG_DAO;
import com.example.btl_mobile.DTO.SANPHAM_DTO;
import com.example.btl_mobile.R;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

public class MainSanpham extends AppCompatActivity {
    EditText etMa, etTEN, etSoluong, etDongia, etTimKiem;
    ImageView img;
    Spinner etMaloai;
    Button btnThem, btnSua, btnXoa;
    ListView lvDanhSach;
    SANPHAM_DAO sanpham_dao;
    LOAIHANG_DAO loaihangDao;
    List<String> listlh;
    SANPHAM_ADAPTER sanphamAdapter;
    List<SANPHAM_DTO> data;
    int vitri = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sanpham);

        initializeViews();
        sanpham_dao = new SANPHAM_DAO(this);


        Loadlh();
        loadData();
        setupListeners();
    }

    private void setupListeners() {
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

        btnThem.setOnClickListener(view -> Themsp());
        btnSua.setOnClickListener(view -> Suasp());
        btnXoa.setOnClickListener(view -> Xoasp());

        lvDanhSach.setOnItemClickListener((parent, view, position, id) -> {
            SANPHAM_DTO selectedSanPham = data.get(position);  // Lấy sản phẩm từ dữ liệu
            etMa.setText(selectedSanPham.getMASP());
            etMaloai.setSelection(listlh.indexOf(selectedSanPham.getMALOAI()));
            etTEN.setText(selectedSanPham.getTENSP());
            etSoluong.setText(String.valueOf(selectedSanPham.getSOLUONG()));
            etDongia.setText(String.valueOf(selectedSanPham.getGIA()));
            Bitmap bitmap = BitmapFactory.decodeByteArray(selectedSanPham.getHINHANH(), 0, selectedSanPham.getHINHANH().length);
            img.setImageBitmap(bitmap);
            etMa.setEnabled(false);
        });
    }

    private void timKiem() {
        String keyword = etTimKiem.getText().toString();
        Cursor cursor = sanpham_dao.timKiem(keyword);

        data.clear();  // Clear existing data before adding new search results
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String MASP = cursor.getString(0);
                String MALOAI = cursor.getString(1);
                String TENSP = cursor.getString(2);
                int SOLUONG = Integer.parseInt(cursor.getString(3));
                int GIA = Integer.parseInt(cursor.getString(4));
                byte[] HINHANH = cursor.getBlob(5);
                data.add(new SANPHAM_DTO(MASP, MALOAI, TENSP, SOLUONG, GIA, HINHANH));
            }
            cursor.close();
            sanphamAdapter.notifyDataSetChanged(); // Notify adapter of data change
        }
    }

    private void initializeViews() {
        etMa = findViewById(R.id.etMa);
        etTEN = findViewById(R.id.etTEN);
        etSoluong = findViewById(R.id.etSoluong);
        etDongia = findViewById(R.id.etDongia);
        etTimKiem = findViewById(R.id.etTimKiem);
        img = findViewById(R.id.img);
        etMaloai = findViewById(R.id.etMaLoai);
        btnThem = findViewById(R.id.btnThem);
        btnSua = findViewById(R.id.btnSua);
        btnXoa = findViewById(R.id.btnXoa);
        lvDanhSach = findViewById(R.id.lvDanhSach);
        findViewById(R.id.back).setOnClickListener(v -> finish());
    }

    private void Loadlh() {
        Cursor cursor = sanpham_dao.getMa();
        if (cursor == null || cursor.getCount() == 0) {
            return;
        }

        listlh = new ArrayList<>();
        listlh.add("Chọn mã loại:");

        while (cursor.moveToNext()) {
            String MALH = cursor.getString(0);
            listlh.add(MALH);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listlh);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        etMaloai.setAdapter(adapter);
    }

    private void loadData() {
        data = new ArrayList<>();
        Cursor cursor = sanpham_dao.getAllData();

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String MASP = cursor.getString(0);
                String MALOAI = cursor.getString(1);
                String TENSP = cursor.getString(2);
                int SOLUONG = Integer.parseInt(cursor.getString(3));
                int GIA = Integer.parseInt(cursor.getString(4));
                byte[] HINHANH = cursor.getBlob(5);
                data.add(new SANPHAM_DTO(MASP, MALOAI, TENSP, SOLUONG, GIA, HINHANH));
            }
            cursor.close();
            sanphamAdapter = new SANPHAM_ADAPTER(this, R.layout.item_sanpham, data);
            lvDanhSach.setAdapter(sanphamAdapter);
        }
    }

    private void Themsp() {
        String ma = etMa.getText().toString().trim();
        String maloai = etMaloai.getSelectedItem().toString();
        String ten = etTEN.getText().toString().trim();
        int soluong = Integer.parseInt(etSoluong.getText().toString().trim());
        int dongia = Integer.parseInt(etDongia.getText().toString().trim());

        if (ma.isEmpty() || ten.isEmpty() || soluong <= 0 || dongia <= 0) {
            Toast.makeText(MainSanpham.this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        byte[] imageByteArray = imageToByteArray(img);

        SANPHAM_DTO sanPham = new SANPHAM_DTO(ma, maloai, ten, soluong, dongia, imageByteArray);

        if (sanpham_dao.Themsp(sanPham)) {
            loadData();
            clearFields();
            Toast.makeText(MainSanpham.this, "Thêm sản phẩm thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(MainSanpham.this, "Thêm sản phẩm thất bại!", Toast.LENGTH_SHORT).show();
        }
    }

    private void Suasp() {
        String ma = etMa.getText().toString().trim();
        String ten = etTEN.getText().toString().trim();
        int soluong = Integer.parseInt(etSoluong.getText().toString().trim());
        int dongia = Integer.parseInt(etDongia.getText().toString().trim());
        String maloai = etMaloai.getSelectedItem().toString();

        if (ma.isEmpty() || ten.isEmpty() || soluong <= 0 || dongia <= 0) {
            Toast.makeText(MainSanpham.this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        byte[] imageByteArray = imageToByteArray(img);

        SANPHAM_DTO sanPham = new SANPHAM_DTO(ma, maloai, ten, soluong, dongia, imageByteArray);

        if (sanpham_dao.Suasp(sanPham)) {
            loadData();
            clearFields();
            Toast.makeText(MainSanpham.this, "Sửa sản phẩm thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(MainSanpham.this, "Sửa sản phẩm thất bại!", Toast.LENGTH_SHORT).show();
        }
    }

    private void Xoasp() {
        String ma = etMa.getText().toString().trim();

        if (ma.isEmpty()) {
            Toast.makeText(MainSanpham.this, "Vui lòng nhập mã sản phẩm cần xóa", Toast.LENGTH_SHORT).show();
            return;
        }

        if (sanpham_dao.Xoasp(ma)) {
            loadData();
            clearFields();
            Toast.makeText(MainSanpham.this, "Xóa sản phẩm thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(MainSanpham.this, "Xóa sản phẩm thất bại!", Toast.LENGTH_SHORT).show();
        }
    }

    private byte[] imageToByteArray(ImageView imageView) {
        Bitmap bitmap = ((BitmapDrawable) imageView.getDrawable()).getBitmap();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    private void clearFields() {
        etMa.setText("");
        etTEN.setText("");
        etSoluong.setText("");
        etDongia.setText("");
        img.setImageResource(R.drawable.cf); // Default image
        etMa.setEnabled(true);
    }
}
