package com.example.btl_mobile.DTO;

public class LOAIHANG_DTO {
    String MALOAI, TENLOAI, MOTA;

    public LOAIHANG_DTO(String MALOAI, String TENLOAI, String MOTA) {
        this.MALOAI = MALOAI;
        this.TENLOAI = TENLOAI;
        this.MOTA = MOTA;
    }

    public String getMALOAI() {
        return MALOAI;
    }

    public void setMALOAI(String MALOAI) {this.MALOAI = MALOAI;
    }

    public String getTENLOAI() {
        return TENLOAI;
    }

    public void setTENLOAI(String TENLOAI) {
        this.TENLOAI = TENLOAI;
    }

    public String getMOTA() {
        return MOTA;
    }

    public void setMOTA(String MOTA) {
        this.MOTA = MOTA;
    }
}
