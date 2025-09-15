package com.example.btl_mobile.DTO;

public class HOADON_DTO {
    private String MAHD,NGAYLAP,TENDANGNHAP,MASP;
    private int SOLUONG,GIA,THANHTIEN;

    public HOADON_DTO(String MAHD, String NGAYLAP, String TENDANGNHAP, String MASP, int SOLUONG, int GIA, int THANHTIEN) {
        this.MAHD = MAHD;
        this.NGAYLAP = NGAYLAP;
        this.TENDANGNHAP = TENDANGNHAP;
        this.MASP = MASP;
        this.SOLUONG = SOLUONG;
        this.GIA = GIA;
        this.THANHTIEN = THANHTIEN;
    }

    public String getMAHD() {
        return MAHD;
    }

    public void setMAHD(String MAHD) {
        this.MAHD = MAHD;
    }

    public String getNGAYLAP() {
        return NGAYLAP;
    }

    public void setNGAYLAP(String NGAYLAP) {
        this.NGAYLAP = NGAYLAP;
    }

    public String getTENDANGNHAP() {
        return TENDANGNHAP;
    }

    public void setTENDANGNHAP(String TENDANGNHAP) {
        this.TENDANGNHAP = TENDANGNHAP;
    }

    public String getMASP() {
        return MASP;
    }

    public void setMASP(String MASP) {
        this.MASP = MASP;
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

    public int getTHANHTIEN() {
        return THANHTIEN;
    }

    public void setTHANHTIEN(int THANHTIEN) {
        this.THANHTIEN = THANHTIEN;
    }
}