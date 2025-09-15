package com.example.btl_mobile.GUI;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mobile.R;

public class MainTrangadmin extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.trangchu_admin); // Ensure the layout is loaded correctly


        findViewById(R.id.qllh).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainTrangadmin.this, MainLoaihang.class);
                startActivity(intent);
            }
        });

        findViewById(R.id.qlcf).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainTrangadmin.this, MainSanpham.class);
                startActivity(intent);
            }
        });

        findViewById(R.id.qlhd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainTrangadmin.this, MainHoadon.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.qltk).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainTrangadmin.this, MainTaiKhoan.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.qltke).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainTrangadmin.this, Mainthongke.class);
                startActivity(intent);
            }
        });


    }
}
