package com.example.btl_mobile.GUI;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mobile.ADAPTER.TAIKHOAN_ADAPTER;
import com.example.btl_mobile.DAO.TAIKHOAN_DAO;
import com.example.btl_mobile.DTO.TAIKHOAN_DTO;
import com.example.btl_mobile.R;

import java.util.ArrayList;
import java.util.List;

public class MainTaiKhoan extends AppCompatActivity {

    EditText etTENDANGNHAP, etMATKHAU, etTEN, etEMAIL, etTimKiem;
    Spinner etQUYEN;
    Button btnThem, btnSua, btnXoa;
    ListView lvDanhSach;
    TAIKHOAN_DAO taiKhoan_dao;

    TAIKHOAN_ADAPTER taikhoan_adapter;
    List<TAIKHOAN_DTO> data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.taikhoan);

        initializeViews();
        taiKhoan_dao = new TAIKHOAN_DAO(this);

        GetQuyen(); // Load quyền
        setupListeners();
        loadData();
    }

    private void initializeViews() {
        etTENDANGNHAP = findViewById(R.id.etTENDANGNHAP);
        etMATKHAU = findViewById(R.id.etMATKHAU);
        etTEN = findViewById(R.id.etTEN);
        etEMAIL = findViewById(R.id.etEMAIL);
        etQUYEN = findViewById(R.id.etQUYEN);
        etTimKiem = findViewById(R.id.etTimKiem);
        btnThem = findViewById(R.id.btnThem);
        btnSua = findViewById(R.id.btnSua);
        btnXoa = findViewById(R.id.btnXoa);
        lvDanhSach = findViewById(R.id.lvDanhSach);
        findViewById(R.id.back).setOnClickListener(v -> finish());
    }

    private void GetQuyen() {
        ArrayList<String> arrQuyen = new ArrayList<>();
        arrQuyen.add("User");
        arrQuyen.add("Admin");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, arrQuyen
        );
        etQUYEN.setAdapter(adapter);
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

        btnThem.setOnClickListener(view -> themTaiKhoan());
        btnSua.setOnClickListener(view -> suaTaiKhoan());
        btnXoa.setOnClickListener(view -> XoaTaiKhoan());

        lvDanhSach.setOnItemClickListener((parent, view, position, id) -> {
            TAIKHOAN_DTO selected = (TAIKHOAN_DTO) parent.getItemAtPosition(position);
            etTENDANGNHAP.setText(selected.getTENDANGNHAP());
            etMATKHAU.setText(selected.getMATKHAU());
            etTEN.setText(selected.getTEN());
            etEMAIL.setText(selected.getEMAIL());
            etQUYEN.setSelection(getQuyenIndex(selected.getQUYEN()));
        });
    }

    private int getQuyenIndex(String quyen) {
        ArrayAdapter<String> adapter = (ArrayAdapter<String>) etQUYEN.getAdapter();
        return adapter.getPosition(quyen);
    }

    private void timKiem() {
        String keyword = etTimKiem.getText().toString().trim();
        Cursor cursor = taiKhoan_dao.TimKiem(keyword);
        List<TAIKHOAN_DTO> taiKhoanList = new ArrayList<>();

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String tenDangNhap = cursor.getString(0);
                String matKhau = cursor.getString(1);
                String ten = cursor.getString(2);
                String email = cursor.getString(3);
                String quyen = cursor.getString(4);
                taiKhoanList.add(new TAIKHOAN_DTO(tenDangNhap, matKhau, ten, email, quyen));
            }
            cursor.close();
        }

        taikhoan_adapter = new TAIKHOAN_ADAPTER(this, R.layout.item_taikhoan, taiKhoanList);
        lvDanhSach.setAdapter(taikhoan_adapter);

        if (taiKhoanList.isEmpty()) {
            Toast.makeText(this, "Không tìm thấy kết quả", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadData() {
        data = new ArrayList<>();
        Cursor cursor = taiKhoan_dao.getAllData();

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String tenDangNhap = cursor.getString(0);
                String matKhau = cursor.getString(1);
                String ten = cursor.getString(2);
                String email = cursor.getString(3);
                String quyen = cursor.getString(4);
                data.add(new TAIKHOAN_DTO(tenDangNhap, matKhau, ten, email, quyen));
            }
            cursor.close();
        }

        taikhoan_adapter = new TAIKHOAN_ADAPTER(this, R.layout.item_taikhoan, data);
        lvDanhSach.setAdapter(taikhoan_adapter);
    }

    private void themTaiKhoan() {
        String tenDangNhap = etTENDANGNHAP.getText().toString().trim();
        String matKhau = etMATKHAU.getText().toString().trim();
        String ten = etTEN.getText().toString().trim();
        String email = etEMAIL.getText().toString().trim();
        String quyen = etQUYEN.getSelectedItem().toString();

        if (tenDangNhap.isEmpty() || matKhau.isEmpty() || ten.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        if (quyen.equals("Chọn quyền")) {
            Toast.makeText(this, "Vui lòng chọn quyền hợp lệ", Toast.LENGTH_SHORT).show();
            return;
        }

        TAIKHOAN_DTO taiKhoan = new TAIKHOAN_DTO(tenDangNhap, matKhau, ten, email, quyen);
        if (taiKhoan_dao.ThemTk(taiKhoan)) {
            Toast.makeText(this, "Thêm thành công", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadData();
        } else {
            Toast.makeText(this, "Thêm thất bại", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearInputs() {
        etTENDANGNHAP.setText("");
        etMATKHAU.setText("");
        etTEN.setText("");
        etEMAIL.setText("");
        etQUYEN.setSelection(0);
        etTENDANGNHAP.setEnabled(true);
    }
    private void suaTaiKhoan() {
        String tenDangNhap = etTENDANGNHAP.getText().toString().trim();
        String matKhau = etMATKHAU.getText().toString().trim();
        String ten = etTEN.getText().toString().trim();
        String email = etEMAIL.getText().toString().trim();
        String quyen = etQUYEN.getSelectedItem().toString();

        TAIKHOAN_DTO taiKhoan = new TAIKHOAN_DTO(tenDangNhap, matKhau, ten, email, quyen);
        if (taiKhoan_dao.SuaTk(taiKhoan)) {
            Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadData();
        } else {
            Toast.makeText(this, "Cập nhật thất bại", Toast.LENGTH_SHORT).show();
        }
    }





    private void XoaTaiKhoan() {
        String TENDANGNHAP = etTENDANGNHAP.getText().toString();

        if (TENDANGNHAP.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập mã loại cần xoá", Toast.LENGTH_SHORT).show();
            return;
        }

        if (taiKhoan_dao.XoaTk(TENDANGNHAP)) {
            Toast.makeText(this, "Xoá thành công", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadData();
        } else {
            Toast.makeText(this, "Xoá thất bại", Toast.LENGTH_SHORT).show();
        }
    }
}