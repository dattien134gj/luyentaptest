package de3;

public class BaiHat {
    private String ma;
    private String ten;
    private String tenCasi;
    private float thoiLuong;
    private String theLoai;

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getTenCasi() {
        return tenCasi;
    }

    public void setTenCasi(String tenCasi) {
        this.tenCasi = tenCasi;
    }

    public float getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(float thoiLuong) {
        this.thoiLuong = thoiLuong;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public BaiHat(String ma, String ten, String tenCasi, float thoiLuong, String theLoai) {
        this.ma = ma;
        this.ten = ten;
        this.tenCasi = tenCasi;
        this.thoiLuong = thoiLuong;
        this.theLoai = theLoai;
    }
}
