package com.example.btl_mobile.ADAPTER;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.btl_mobile.DTO.SANPHAM_DTO;
import com.example.btl_mobile.R;

import java.util.List;

public class SANPHAM_ADAPTER extends BaseAdapter {
    private Context context;
    private int layout;
    private List<SANPHAM_DTO> sanPhamDtoList;

    public SANPHAM_ADAPTER(Context context, int layout, List<SANPHAM_DTO> sanPhamDtoList) {
        this.context = context;
        this.layout = layout;
        this.sanPhamDtoList = sanPhamDtoList;
    }

    @Override
    public int getCount() {
        return sanPhamDtoList != null ? sanPhamDtoList.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return sanPhamDtoList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Khởi tạo view từ layout
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View row = inflater.inflate(layout, null);

        TextView etMASP = row.findViewById(R.id.item_MASP);
        TextView etMALOAI = row.findViewById(R.id.item_MALOAI);
        TextView etTENSP = row.findViewById(R.id.item_TENSP);
        TextView etSOLUONG = row.findViewById(R.id.item_SOLUONG);
        TextView etGIA = row.findViewById(R.id.item_GIA);
        ImageView img = row.findViewById(R.id.item_HINHANH);


        SANPHAM_DTO sanpham = sanPhamDtoList.get(position);


        etMASP.setText(sanpham.getMASP());
        etMALOAI.setText(sanpham.getMALOAI());
        etTENSP.setText(sanpham.getTENSP());
        etSOLUONG.setText(String.valueOf(sanpham.getSOLUONG()));
        etGIA.setText(String.valueOf(sanpham.getGIA()));

        byte[] hinhAnhData = sanpham.getHINHANH();
        if (hinhAnhData != null && hinhAnhData.length > 0) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(hinhAnhData, 0, hinhAnhData.length);
            img.setImageBitmap(bitmap);
        } else {
            img.setImageResource(R.drawable.cf);
        }


        return row;
    }
}