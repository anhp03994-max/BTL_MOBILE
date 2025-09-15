package com.example.btl_mobile.DTO;

public class TAIKHOAN_DTO {
    String  TENDANGNHAP, MATKHAU,TEN,EMAIL, QUYEN;

    public TAIKHOAN_DTO( String TENDANGNHAP, String MATKHAU,String TEN,String EMAIL, String QUYEN) {

        this.TENDANGNHAP = TENDANGNHAP;
        this.MATKHAU = MATKHAU;
        this.TEN = TEN;
        this.EMAIL = EMAIL;
        this.QUYEN = QUYEN;
    }



    public String getTENDANGNHAP() {
        return TENDANGNHAP;
    }

    public void setTENDANGNHAP(String TENDANGNHAP) {
        this.TENDANGNHAP = TENDANGNHAP;
    }

    public String getMATKHAU() {
        return MATKHAU;
    }

    public void setMATKHAU(String MATKHAU) {
        this.MATKHAU = MATKHAU;
    }

    public String getTEN() {
        return TEN;
    }

    public void setTEN(String TEN) {
        this.TEN = TEN;
    }

    public String getEMAIL() {
        return EMAIL;
    }

    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL;
    }

    public String getQUYEN() {
        return QUYEN;
    }

    public void setQUYEN(String QUYEN) {
        this.QUYEN = QUYEN;
    }
}
