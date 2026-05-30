package com.example.hongtham.model;

import java.io.Serializable;

public class ThietBi implements Serializable {
    private int maThietBi;
    private String tenThietBi;
    private String hang;
    private int namSanXuat;
    private String tinhTrang;
    private int maLoai;
    private String tenLoai; // Thêm tên loại để hiển thị khi JOIN

    public ThietBi() {}

    public ThietBi(int maThietBi, String tenThietBi, String hang, int namSanXuat, String tinhTrang, int maLoai) {
        this.maThietBi = maThietBi;
        this.tenThietBi = tenThietBi;
        this.hang = hang;
        this.namSanXuat = namSanXuat;
        this.tinhTrang = tinhTrang;
        this.maLoai = maLoai;
    }

    public int getMaThietBi() {
        return maThietBi;
    }

    public void setMaThietBi(int maThietBi) {
        this.maThietBi = maThietBi;
    }

    public String getTenThietBi() {
        return tenThietBi;
    }

    public void setTenThietBi(String tenThietBi) {
        this.tenThietBi = tenThietBi;
    }

    public String getHang() {
        return hang;
    }

    public void setHang(String hang) {
        this.hang = hang;
    }

    public int getNamSanXuat() {
        return namSanXuat;
    }

    public void setNamSanXuat(int namSanXuat) {
        this.namSanXuat = namSanXuat;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public int getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(int maLoai) {
        this.maLoai = maLoai;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }
}
