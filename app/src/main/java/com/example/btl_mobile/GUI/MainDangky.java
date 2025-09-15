package com.example.btl_mobile.GUI;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.btl_mobile.DAO.TAIKHOAN_DAO;
import com.example.btl_mobile.DTO.TAIKHOAN_DTO;
import com.example.btl_mobile.R;

public class MainDangky extends AppCompatActivity {
    Button btnDk;
    EditText Ename, Eemail, Eten,Epass, Epass2;
    CheckBox CheckP;
    TextView txtDn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dangky);

        Eemail = findViewById(R.id.Eemail);
        btnDk = findViewById(R.id.btnDk);
        Ename = findViewById(R.id.Ename);
        Eten = findViewById(R.id.Eten);
        Epass = findViewById(R.id.Epass);
        Epass2 = findViewById(R.id.Epass2);
        CheckP = findViewById(R.id.CheckP);
        txtDn = findViewById(R.id.txtDn);

        btnDk.setOnClickListener(v -> {
            String email = Eemail.getText().toString();
            String ten = Eten.getText().toString();
            String tenDangNhap = Ename.getText().toString();
            String matKhau = Epass.getText().toString();
            String matKhauXacNhan = Epass2.getText().toString();

            if (tenDangNhap.trim().isEmpty() || email.trim().isEmpty() || matKhau.trim().isEmpty() || matKhauXacNhan.trim().isEmpty()) {
                Toast.makeText(MainDangky.this, "Vui lòng nhập đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (matKhau.length() < 6) {
                Toast.makeText(this, "Mật khẩu phải có ít nhất 6 ký tự", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!matKhau.equals(matKhauXacNhan)) {
                Toast.makeText(this, "Mật khẩu xác nhận không đúng!", Toast.LENGTH_SHORT).show();
                return;
            }

            TAIKHOAN_DTO taikhoanDto = new TAIKHOAN_DTO(tenDangNhap, matKhau ,ten,email, "user");
            TAIKHOAN_DAO taikhoanDao = new TAIKHOAN_DAO(this);
            taikhoanDao.ThemTk(taikhoanDto);
            Toast.makeText(this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(MainDangky.this, MainDangnhap.class));
        });

        txtDn.setOnClickListener(v -> startActivity(new Intent(MainDangky.this, MainDangnhap.class)));

        CheckP.setOnClickListener(v -> {
            if (CheckP.isChecked()) {
                Epass.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                Epass2.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                Epass.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
                Epass2.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
        });
    }
}