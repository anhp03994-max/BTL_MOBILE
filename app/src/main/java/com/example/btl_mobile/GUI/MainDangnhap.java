package com.example.btl_mobile.GUI;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mobile.DAO.TAIKHOAN_DAO;
import com.example.btl_mobile.R;

public class MainDangnhap extends AppCompatActivity {
    Button btnDn;
    EditText Ename, Epass;
    CheckBox CheckP;
    TextView txtDk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dangnhap);

        txtDk = findViewById(R.id.txtDk);
        btnDn = findViewById(R.id.btnDn);
        Ename = findViewById(R.id.Ename);
        Epass = findViewById(R.id.Epass);
        CheckP = findViewById(R.id.CheckP);

        CheckP.setOnClickListener(v -> {
            if (CheckP.isChecked()) {
                Epass.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                Epass.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
        });

        btnDn.setOnClickListener(v -> {
            String tenDangNhap = Ename.getText().toString().trim();
            String matKhau = Epass.getText().toString().trim();

            // Kiểm tra thông tin có bị bỏ trống không
            if (tenDangNhap.isEmpty() || matKhau.isEmpty()) {
                Toast.makeText(this, "Vui loòng điền đầy đủ thông tin đăng nhập!", Toast.LENGTH_SHORT).show();
                return;
            }

            TAIKHOAN_DAO taiKhoanDAO = new TAIKHOAN_DAO(this);
            boolean kiemTraDN = taiKhoanDAO.ktraDN(tenDangNhap, matKhau);

            if (kiemTraDN) {
                String quyen = taiKhoanDAO.getQuyen(tenDangNhap); // Giả sử phương thức này lấy quyền của tài khoản
                Intent intent;
                if (quyen.equals("Admin")) {
                    intent = new Intent(this, MainTrangadmin.class); // Nếu là admin
                } else {
                    intent = new Intent(this, Main_sp_us.class); // Nếu là user
                }
                startActivity(intent);
                Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Tài khoản hoặc mật khẩu không đúng", Toast.LENGTH_SHORT).show();
            }
        });


        txtDk.setOnClickListener(v -> {
            startActivity(new Intent(MainDangnhap.this, MainDangky.class));
        });


    }
}