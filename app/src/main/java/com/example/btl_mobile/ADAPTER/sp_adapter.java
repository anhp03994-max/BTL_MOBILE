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

import com.example.btl_mobile.DTO.SANPHAM_DTO;
import com.example.btl_mobile.R;

import java.util.List;

public class sp_adapter extends BaseAdapter {
    private Context context;
    private int layout;
    private List<SANPHAM_DTO> sanPhamDTOList;

    public sp_adapter(Context context, int layout, List<SANPHAM_DTO> sanPhamDTOList) {
        this.context = context;
        this.layout = layout;
        this.sanPhamDTOList = sanPhamDTOList;
    }

    @Override
    public int getCount() {
        return sanPhamDTOList.size();
    }

    @Override
    public Object getItem(int position) {
        return sanPhamDTOList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(layout, null);
        }

        TextView tvTen = view.findViewById(R.id.tvTen);
        ImageView tvHinh = view.findViewById(R.id.tvHinh);
        TextView tvGia = view.findViewById(R.id.tvGia);

        SANPHAM_DTO sanPhamDTO = sanPhamDTOList.get(position);
        tvTen.setText(sanPhamDTO.getTENSP());
        byte[] anhsanpham = sanPhamDTO.getHINHANH();
        if (anhsanpham != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(anhsanpham,0,anhsanpham.length);
            tvHinh.setImageBitmap(bitmap);
        }
        tvGia.setText(String.valueOf(sanPhamDTO.getGIA()));
        return view;
    }
}
