/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package quanlyktx.model;

import java.math.BigDecimal;

/**
 *
 * @author luong
 */
public class LoaiPhong {
    String MaLoaiPhong;
    String TenLoaiPhong;
    int SucChua;
    BigDecimal DonGiaPhong;
    BigDecimal DinhMucDien;
    BigDecimal DinhMucNuoc;

    public LoaiPhong() {
    }

    public LoaiPhong(String MaLoaiPhong, String TenLoaiPhong, int SucChua, BigDecimal DinhMucDien, BigDecimal DinhMucNuoc) {
        this.MaLoaiPhong = MaLoaiPhong;
        this.TenLoaiPhong = TenLoaiPhong;
        this.SucChua = SucChua;
        this.DinhMucDien = DinhMucDien;
        this.DinhMucNuoc = DinhMucNuoc;
    }

    public String getMaLoaiPhong() {
        return MaLoaiPhong;
    }

    public void setMaLoaiPhong(String maLoaiPhong) {
        this.MaLoaiPhong = maLoaiPhong;
    }

    public String getTenLoaiPhong() {
        return TenLoaiPhong;
    }

    public void setTenLoaiPhong(String tenLoaiPhong) {
        this.TenLoaiPhong = tenLoaiPhong;
    }

    public int getSucChua() {
        return SucChua;
    }

    public void setSucChua(int sucChua) {
        this.SucChua = sucChua;
    }

    public BigDecimal getDonGiaPhong() {
        return DonGiaPhong;
    }

    public void setDonGiaPhong(BigDecimal donGiaPhong) {
        this.DonGiaPhong = donGiaPhong;
    }

    public BigDecimal getDinhMucDien() {
        return DinhMucDien;
    }

    public void setDinhMucDien(BigDecimal dinhMucDien) {
        this.DinhMucDien = dinhMucDien;
    }

    public BigDecimal getDinhMucNuoc() {
        return DinhMucNuoc;
    }

    public void setDinhMucNuoc(BigDecimal dinhMucNuoc) {
        this.DinhMucNuoc = dinhMucNuoc;
    }
    
}
