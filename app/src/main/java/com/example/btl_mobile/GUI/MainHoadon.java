package com.example.btl_mobile.GUI;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.btl_mobile.ADAPTER.HOADON_ADAPTER;
import com.example.btl_mobile.ADAPTER.LOAIHANG_ADAPTER;
import com.example.btl_mobile.DAO.HOADON_DAO;
import com.example.btl_mobile.DTO.HOADON_DTO;
import com.example.btl_mobile.R;

import java.util.ArrayList;
import java.util.List;

public class MainHoadon extends Activity {
    EditText etMa, etNgay, etSoluong, etGia, etTimKiem;
    TextView eThanhtien;
    Spinner sTEN, sMasp;
    Button btnThem, btnSua, btnXoa;
    ListView lvDanhSach;

    HOADON_DAO hoadonDAO;
    List<HOADON_DTO> listHoaDon;
    HOADON_ADAPTER adapter;

    List<String> listNguoiLap;
    List<String> listSanPham;

    int viTriHienTai = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.hoadon);

        // Initialize components
        initializeViews();

        // Initialize DAO and data
        hoadonDAO = new HOADON_DAO(this);
        listHoaDon = new ArrayList<>();

        // Load data for spinners and list
        loadData();

        // Set up event listeners
        setupListeners();
    }

    private void initializeViews() {
        etMa = findViewById(R.id.etMa);
        etNgay = findViewById(R.id.etNgay);
        sTEN = findViewById(R.id.sTEN);
        sMasp = findViewById(R.id.sMasp);
        etSoluong = findViewById(R.id.etSoluong);
        etGia = findViewById(R.id.etGia);
        etTimKiem = findViewById(R.id.etTimKiem);
        eThanhtien = findViewById(R.id.eThanhtien);

        btnThem = findViewById(R.id.btnThem);
        btnSua = findViewById(R.id.btnSua);
        btnXoa = findViewById(R.id.btnXoa);
        lvDanhSach = findViewById(R.id.lvDanhSach);

        findViewById(R.id.back).setOnClickListener(v -> finish());
    }

    private void setupListeners() {
        // Add button
        btnThem.setOnClickListener(v -> ThemHoaDon());

        // Update button
        btnSua.setOnClickListener(v -> SuaHoaDon());

        // Delete button
        btnXoa.setOnClickListener(v -> XoaHoaDon());

        // ListView item click
        lvDanhSach.setOnItemClickListener((parent, view, position, id) -> {
            viTriHienTai = position;
            HOADON_DTO hoaDon = listHoaDon.get(position);

            // Set data to input fields
            etMa.setText(hoaDon.getMAHD());
            etNgay.setText(hoaDon.getNGAYLAP());
            sTEN.setSelection(listNguoiLap.indexOf(hoaDon.getTENDANGNHAP()));
            sMasp.setSelection(listSanPham.indexOf(hoaDon.getMASP()));
            etSoluong.setText(String.valueOf(hoaDon.getSOLUONG()));
            etGia.setText(String.valueOf(hoaDon.getGIA()));
            eThanhtien.setText(String.valueOf(hoaDon.getTHANHTIEN()));
            etMa.setEnabled(false);


        });

        // Search event
        etTimKiem.setOnClickListener(v -> timKiem());
    }

    private void loadData() {
        // Load data for Spinners
        listNguoiLap = layDuLieuSpinner(hoadonDAO.getTen());
        listSanPham = layDuLieuSpinner(hoadonDAO.getMa());

        ArrayAdapter<String> adapterTen = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listNguoiLap);
        adapterTen.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sTEN.setAdapter(adapterTen);

        ArrayAdapter<String> adapterSP = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listSanPham);
        adapterSP.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sMasp.setAdapter(adapterSP);


        hienThiDanhSach();
    }
    private void clearInputs() {
        etMa.setText("");
        etNgay.setText("");
        sTEN.setSelection(0);  // Chọn mục đầu tiên trong Spinner
        sMasp.setSelection(0); // Chọn mục đầu tiên trong Spinner
        etSoluong.setText("");
        etGia.setText("");
        eThanhtien.setText("");
        etTimKiem.setText("");
    }


    private void hienThiDanhSach() {
        listHoaDon.clear();
        Cursor cursor = hoadonDAO.getAllData();
        while (cursor.moveToNext()) {
            listHoaDon.add(new HOADON_DTO(
                    cursor.getString(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4),
                    cursor.getInt(5),
                    cursor.getInt(6)
            ));
        }
        cursor.close();
        etMa.setEnabled(true);
        adapter = new HOADON_ADAPTER(this, R.layout.item_hoadon, listHoaDon);
        lvDanhSach.setAdapter(adapter);
    }

    private List<String> layDuLieuSpinner(Cursor cursor) {
        List<String> data = new ArrayList<>();
        while (cursor.moveToNext()) {
            data.add(cursor.getString(0));
        }
        cursor.close();
        return data;
    }

    private void ThemHoaDon() {
        try {
            String maHD = etMa.getText().toString();
            String ngayLap = etNgay.getText().toString();
            String nguoiLap = sTEN.getSelectedItem().toString();
            String maSP = sMasp.getSelectedItem().toString();
            int soLuong = Integer.parseInt(etSoluong.getText().toString());
            int gia = Integer.parseInt(etGia.getText().toString());
            int thanhTien = soLuong * gia;

            HOADON_DTO hoaDon = new HOADON_DTO(maHD, ngayLap, nguoiLap, maSP, soLuong, gia, thanhTien);

            if (hoadonDAO.ThemHoaDon(hoaDon)) {
                Toast.makeText(this, "Thêm hóa đơn thành công!", Toast.LENGTH_SHORT).show();
                clearInputs();
                hienThiDanhSach();
            } else {
                Toast.makeText(this, "Thêm hóa đơn thất bại!", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi nhập liệu!", Toast.LENGTH_SHORT).show();
        }
    }

    private void SuaHoaDon() {
        if (viTriHienTai >= 0) {
            try {
                String maHD = etMa.getText().toString();
                String ngayLap = etNgay.getText().toString();
                String nguoiLap = sTEN.getSelectedItem().toString();
                String maSP = sMasp.getSelectedItem().toString();
                int soLuong = Integer.parseInt(etSoluong.getText().toString());
                int gia = Integer.parseInt(etGia.getText().toString());
                int thanhTien = soLuong * gia;

                HOADON_DTO hoaDon = new HOADON_DTO(maHD, ngayLap, nguoiLap, maSP, soLuong, gia, thanhTien);

                if (hoadonDAO.SuaHoaDon(hoaDon)) {
                    Toast.makeText(this, "Sửa hóa đơn thành công!", Toast.LENGTH_SHORT).show();
                    clearInputs();
                    hienThiDanhSach();
                } else {
                    Toast.makeText(this, "Sửa hóa đơn thất bại!", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                Toast.makeText(this, "Lỗi nhập liệu khi sửa!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Vui lòng chọn một hóa đơn để sửa!", Toast.LENGTH_SHORT).show();
        }
    }

    private void XoaHoaDon() {
        if (viTriHienTai >= 0) {
            String maHD = listHoaDon.get(viTriHienTai).getMAHD();
            if (hoadonDAO.XoaHoaDon(maHD)) {
                Toast.makeText(this, "Xóa hóa đơn thành công!", Toast.LENGTH_SHORT).show();
                clearInputs();
                hienThiDanhSach();
            } else {
                Toast.makeText(this, "Xóa hóa đơn thất bại!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Vui lòng chọn một hóa đơn để xóa!", Toast.LENGTH_SHORT).show();
        }
    }

    private void timKiem() {
        String keyword = etTimKiem.getText().toString().trim();
        listHoaDon.clear();
        Cursor cursor = hoadonDAO.timKiem(keyword);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                listHoaDon.add(new HOADON_DTO(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getInt(4),
                        cursor.getInt(5),
                        cursor.getInt(6)
                ));
            }
            cursor.close();
        }
        adapter = new HOADON_ADAPTER(this, R.layout.item_hoadon, listHoaDon);
        lvDanhSach.setAdapter(adapter);

        if (listHoaDon.isEmpty()) {
            Toast.makeText(this, "Không tìm thấy kết quả", Toast.LENGTH_SHORT).show();
        }
    }
}
