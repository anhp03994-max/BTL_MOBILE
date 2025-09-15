package com.example.btl_mobile.ADAPTER;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.btl_mobile.DTO.TAIKHOAN_DTO;
import com.example.btl_mobile.R;

import java.util.List;

public class TAIKHOAN_ADAPTER extends BaseAdapter {
    private Context context;
    private int layout;
    private List<TAIKHOAN_DTO> taiKhoanDTOList;

    public TAIKHOAN_ADAPTER(Context context, int layout, List<TAIKHOAN_DTO> taiKhoanDTOList) {
        this.context = context;
        this.layout = layout;
        this.taiKhoanDTOList = taiKhoanDTOList;
    }

    @Override
    public int getCount() {
        return taiKhoanDTOList.size();
    }

    @Override
    public Object getItem(int position) {
        return taiKhoanDTOList.get(position);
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

        TextView tvTaiKhoan= view.findViewById(R.id.item_TaiKhoan);
        TextView tvMatKhau = view.findViewById(R.id.item_MatKhau);
        TextView tvHoTen = view.findViewById(R.id.item_HoTen);
        TextView tvEmail = view.findViewById(R.id.item_Email);
        TextView tvQuyen = view.findViewById(R.id.item_Quyen);

        TAIKHOAN_DTO taiKhoanDTO = taiKhoanDTOList.get(position);
        tvTaiKhoan.setText(taiKhoanDTO.getTENDANGNHAP());
        tvMatKhau.setText(taiKhoanDTO.getMATKHAU());
        tvHoTen.setText(taiKhoanDTO.getTEN());
        tvEmail.setText(taiKhoanDTO.getEMAIL());
        tvQuyen.setText(taiKhoanDTO.getQUYEN());

        return view;
    }
}
