package com.example.btl_mobile.ADAPTER;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.btl_mobile.DTO.HOADON_DTO;
import com.example.btl_mobile.R;

import java.util.List;

public class HOADON_ADAPTER extends BaseAdapter {
    private Context context;
    private int layout;
    private List<HOADON_DTO> hoadonDTOList;

    public HOADON_ADAPTER(Context context, int layout, List<HOADON_DTO> hoadonDTOList) {
        this.context = context;
        this.layout = layout;
        this.hoadonDTOList = hoadonDTOList;
    }

    @Override
    public int getCount() {
        return hoadonDTOList.size();
    }

    @Override
    public Object getItem(int position) {
        return hoadonDTOList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            row = inflater.inflate(layout, parent, false);
        }

        TextView tvMAHD = row.findViewById(R.id.item_MAHD);
        TextView tvNGAY = row.findViewById(R.id.item_NGAY);
        TextView tvTEN = row.findViewById(R.id.item_TEN);
        TextView tvMASP = row.findViewById(R.id.item_MASP);
        TextView tvSL = row.findViewById(R.id.item_SL);
        TextView tvGIA = row.findViewById(R.id.item_GIA);
        TextView tvTHANHTIEN = row.findViewById(R.id.item_THANHTIEN);

        HOADON_DTO hoadon = hoadonDTOList.get(position);
        tvMAHD.setText(hoadon.getMAHD());
        tvNGAY.setText(hoadon.getNGAYLAP());
        tvTEN.setText(hoadon.getTENDANGNHAP());
        tvMASP.setText(hoadon.getMASP());
        tvSL.setText(String.valueOf(hoadon.getSOLUONG()));
        tvGIA.setText(String.valueOf(hoadon.getGIA()));
        tvTHANHTIEN.setText(String.valueOf(hoadon.getTHANHTIEN()));

        return row;
    }
}