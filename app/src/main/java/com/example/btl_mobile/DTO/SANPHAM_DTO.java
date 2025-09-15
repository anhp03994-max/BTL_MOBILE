package com.example.btl_mobile.DTO;

public class SANPHAM_DTO {
private String MASP;
private String MALOAI;
private String TENSP;
private int SOLUONG;
private int GIA;
private byte[] HINHANH;

    public SANPHAM_DTO(String masp, String maloai, String tensp, int soluong, int gia, byte[] hinhanh) {
        MASP = masp;
        MALOAI = maloai;
        TENSP = tensp;
        SOLUONG = soluong;
        GIA = gia;
        HINHANH = hinhanh;
    }


    public String getMASP() {
    return MASP;
}

public void setMASP(String MASP) {
    this.MASP = MASP;
}

public String getMALOAI() {
    return MALOAI;
}

public void setMALOAI(String MALOAI) {
    this.MALOAI = MALOAI;
}

public String getTENSP() {
    return TENSP;
}

public void setTENSP(String TENSP) {
    this.TENSP = TENSP;
}

public int getSOLUONG() {
    return SOLUONG;
}

public void setSOLUONG(int SOLUONG) {
    this.SOLUONG = SOLUONG;
}

public int getGIA() {
    return GIA;
}

public void setGIA(int GIA) {
    this.GIA = GIA;
}

public byte[] getHINHANH() {
    return HINHANH;
}

public void setHINHANH(byte[] HINHANH) {
    this.HINHANH = HINHANH;
}
}
