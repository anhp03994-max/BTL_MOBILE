
package com.example.btl_mobile.GUI;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mobile.ADAPTER.LOAIHANG_ADAPTER;
import com.example.btl_mobile.DAO.LOAIHANG_DAO;
import com.example.btl_mobile.DTO.LOAIHANG_DTO;
import com.example.btl_mobile.R;

import java.util.ArrayList;
import java.util.List;

public class MainLoaihang extends AppCompatActivity {
    EditText etMaLoai, etTenLoai, eMoTa, etTimKiem;
    Button btnThem, btnSua, btnXoa;
    ListView lvLoaihang;
    LOAIHANG_DAO loaihangDao;
    LOAIHANG_ADAPTER loaihangAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.loaihang);

        initializeViews();
        loaihangDao = new LOAIHANG_DAO(this);

        setupListeners();
        loadData();
    }

    private void initializeViews() {
        etMaLoai = findViewById(R.id.etMaLoai);
        etTenLoai = findViewById(R.id.etTenLoai);
        eMoTa = findViewById(R.id.etMoTa);
        etTimKiem = findViewById(R.id.etTimKiem);
        btnThem = findViewById(R.id.btnThem);
        btnSua = findViewById(R.id.btnSua);
        btnXoa = findViewById(R.id.btnXoa);
        lvLoaihang = findViewById(R.id.lvLoaihang);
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

        btnThem.setOnClickListener(view -> themLoaiHang());
        btnSua.setOnClickListener(view -> suaLoaiHang());
        btnXoa.setOnClickListener(view -> xoaLoaiHang());

        lvLoaihang.setOnItemClickListener((parent, view, position, id) -> {
            LOAIHANG_DTO selectedLoaiHang = (LOAIHANG_DTO) parent.getItemAtPosition(position);
            etMaLoai.setText(selectedLoaiHang.getMALOAI());
            etTenLoai.setText(selectedLoaiHang.getTENLOAI());
            eMoTa.setText(selectedLoaiHang.getMOTA());
            etMaLoai.setEnabled(false);
        });
    }

    private void themLoaiHang() {
        String maLoai = etMaLoai.getText().toString();
        String tenLoai = etTenLoai.getText().toString();
        String moTa = eMoTa.getText().toString();

        if (maLoai.isEmpty() || tenLoai.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập mã loại và tên loại", Toast.LENGTH_SHORT).show();
            return;
        }

        LOAIHANG_DTO loaiHang = new LOAIHANG_DTO(maLoai, tenLoai, moTa);
        if (loaihangDao.ThemLH(loaiHang)) {
            Toast.makeText(this, "Thêm thành công", Toast.LENGTH_SHORT).show();
            etMaLoai.setText("");
            etTenLoai.setText("");
            eMoTa.setText("");
            loadData();
        } else {
            Toast.makeText(this, "Thêm thất bại", Toast.LENGTH_SHORT).show();
        }
    }

    private void suaLoaiHang() {
        String maLoai = etMaLoai.getText().toString();
        String tenLoai = etTenLoai.getText().toString();
        String moTa = eMoTa.getText().toString();

        LOAIHANG_DTO loaiHang = new LOAIHANG_DTO(maLoai, tenLoai, moTa);
        if (loaihangDao.SuaLH(loaiHang)) {
            Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
            etMaLoai.setText("");
            etTenLoai.setText("");
            eMoTa.setText("");
            loadData();
        } else {
            Toast.makeText(this, "Cập nhật thất bại", Toast.LENGTH_SHORT).show();
        }
    }

    private void xoaLoaiHang() {
        String maLoai = etMaLoai.getText().toString();

        if (maLoai.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập mã loại cần xoá", Toast.LENGTH_SHORT).show();
            return;
        }

        if (loaihangDao.xoaLoaiHang(maLoai)) {
            Toast.makeText(this, "Xoá thành công", Toast.LENGTH_SHORT).show();
            etMaLoai.setText("");
            etTenLoai.setText("");
            eMoTa.setText("");
            loadData();
        } else {
            Toast.makeText(this, "Xoá thất bại", Toast.LENGTH_SHORT).show();
        }
    }


    private void timKiem() {
        String keyword = etTimKiem.getText().toString();
        Cursor cursor = loaihangDao.timKiem(keyword);
        List<LOAIHANG_DTO> loaiHangList = new ArrayList<>();

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String maLoai = cursor.getString(0);
                String tenLoai = cursor.getString(1);
                String moTa = cursor.getString(2);
                loaiHangList.add(new LOAIHANG_DTO(maLoai, tenLoai, moTa));
            }
            cursor.close();
        }

        if (loaiHangList.isEmpty()) {
            Toast.makeText(this, "Không tìm thấy kết quả", Toast.LENGTH_SHORT).show();
        }

        loaihangAdapter = new LOAIHANG_ADAPTER(this, R.layout.item_loaihang, loaiHangList);
        lvLoaihang.setAdapter(loaihangAdapter);
    }

    private void loadData() {
        List<LOAIHANG_DTO> data = new ArrayList<>();
        Cursor cursor = loaihangDao.getAllData();

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String maLoai = cursor.getString(0);
                String tenLoai = cursor.getString(1);
                String moTa = cursor.getString(2);
                data.add(new LOAIHANG_DTO(maLoai, tenLoai, moTa));
                etMaLoai.setEnabled(true);
            }
            cursor.close();
        }

        loaihangAdapter = new LOAIHANG_ADAPTER(this, R.layout.item_loaihang, data);
        lvLoaihang.setAdapter(loaihangAdapter);
    }

}

