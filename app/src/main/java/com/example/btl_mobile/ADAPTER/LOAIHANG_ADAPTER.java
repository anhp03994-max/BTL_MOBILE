package com.example.btl_mobile.ADAPTER;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.btl_mobile.DTO.LOAIHANG_DTO;
import com.example.btl_mobile.R;

import java.util.List;

public class LOAIHANG_ADAPTER extends BaseAdapter {
    private Context context;
    private int layout;
    private List<LOAIHANG_DTO> LoaihangDTO;
    public LOAIHANG_ADAPTER(Context context, int layout, List<LOAIHANG_DTO> LoaihangDTO) {
        this.context = context;
        this.layout = layout;
        this.LoaihangDTO = LoaihangDTO;
    }
    @Override
    public int getCount() {
        return LoaihangDTO.size();
    }
    @Override
    public Object getItem(int position) {
        return LoaihangDTO.get(position);
    }
    @Override
    public long getItemId(int position) {
        return position;
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View row = inflater.inflate(layout, null);
        TextView tvMALoai = row.findViewById(R.id.tvMALoai);
        TextView tvTenLoai = row.findViewById(R.id.tvTenLoai);
        TextView tvMota = row.findViewById(R.id.tvMota);
        LOAIHANG_DTO lh = LoaihangDTO.get(position);
        tvMALoai.setText(lh.getMALOAI());
        tvTenLoai.setText(lh.getTENLOAI());
        tvMota.setText(lh.getMOTA());
        return row;
    }
}
