/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package quanlyktx.model;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author luong
 */
public class HopDong {
    String MaHD;
    String MSSV;
    String MaPhong;
    String MaNV;
    Date NgayLap;
    Date NgayBatDau;
    Date NgayKetThuc;
    BigDecimal TienCoc;
    BigDecimal DonGiaApDung;
    BigDecimal TyLeMienGiam;
    String TrangThai;

    public HopDong() {
    }

    public HopDong(String MaHD, String MaNV, String MSSV, String MaPhong, Date NgayLap, Date NgayBatDau, String TrangThai, Date NgayKetThuc, BigDecimal TienCoc, BigDecimal DonGiaApDung, BigDecimal TyLeMienGiam) {
        this.MaHD = MaHD;
        this.MaNV = MaNV;
        this.MSSV = MSSV;
        this.MaPhong = MaPhong;
        this.NgayLap = NgayLap;
        this.NgayBatDau = NgayBatDau;
        this.TrangThai = TrangThai;
        this.DonGiaApDung = DonGiaApDung;
        this.NgayKetThuc = NgayKetThuc;
        this.TienCoc = TienCoc;
        this.TyLeMienGiam = TyLeMienGiam;
    }

    public String getMaHD() {
        return MaHD;
    }

    public void setMaHD(String MaHD) { this.MaHD = MaHD;}

    public String getMaNV(){ return MaNV;
    }

    public void setMaNV(String MaNV) { this.MaNV = MaNV;
    }

    public String getMSSV() {
        return MSSV;
    }

    public void setMSSV(String MSSV) {
        this.MSSV = MSSV;
    }

    public String getMaPhong() {
        return MaPhong;
    }

    public void setMaPhong(String MaPhong) {
        this.MaPhong = MaPhong;
    }

    public Date getNgayLap() {
        return NgayLap;
    }

    public void setNgayLap(Date NgayLap) {
        this.NgayLap = NgayLap;
    }

    public Date getNgayBatDau() {
        return NgayBatDau;
    }

    public void setNgayBatDau(Date NgayBatDau) {
        this.NgayBatDau = NgayBatDau;
    }

    public String getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(String TrangThai) {
        this.TrangThai = TrangThai;
    }

    public BigDecimal getDonGiaApDung() {
        return DonGiaApDung;
    }

    public void setDonGiaApDung(BigDecimal DonGiaApDung) {
        this.DonGiaApDung = DonGiaApDung;
    }

    public Date getNgayKetThuc() {
        return NgayKetThuc;
    }

    public void setNgayKetThuc(Date NgayKetThuc) {
        this.NgayKetThuc = NgayKetThuc;
    }

    public BigDecimal getTienCoc() {
        return TienCoc;
    }

    public void setNgayRoiDi(BigDecimal TienCoc) {
        this.TienCoc = TienCoc;
    }
    
    public BigDecimal getTyLeMienGiam() {
        return TyLeMienGiam;
    }

    public void setTyLeMienGiam(BigDecimal TyLeMienGiam) {
        this.TyLeMienGiam = TyLeMienGiam;
    }
}
