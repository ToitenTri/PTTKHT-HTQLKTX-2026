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
public class SinhVien {
    String MSSV;
    String HoDem;
    String Ten;
    Date NgaySinh;
    String GioiTinh;
    String CCCD;
    String SoDienThoai;
    String Email;
    String Lop;
    String Khoa;
    String DiaChi;
    String DoiTuongUuTien;
    BigDecimal TyLeMienGiam;

    public SinhVien() {
    }

    public SinhVien(String MSSV, String hoDem, String Ten, Date NgaySinh, String GioiTinh, String CCCD, String SoDienThoai, String Email, String Lop, String Khoa, String DiaChi, String DoiTuongUuTien, BigDecimal TyLeMienGiam) {
        this.MSSV = MSSV;
        this.HoDem = hoDem;
        this.Ten = Ten;
        this.NgaySinh = NgaySinh;
        this.GioiTinh = GioiTinh;
        this.CCCD = CCCD;
        this.SoDienThoai = SoDienThoai;
        this.Email = Email;
        this.Lop = Lop;
        this.Khoa = Khoa;
        this.DiaChi = DiaChi;
        this.DoiTuongUuTien = DoiTuongUuTien;
        this.TyLeMienGiam = TyLeMienGiam;
    }

    public String getMaSV() {
        return MSSV;
    }

    public void setMaSV(String maSV) {
        this.MSSV = MSSV;
    }

    public String getHoDem() {
        return HoDem;
    }

    public void setHoDem(String hoDem) {
        this.HoDem = hoDem;
    }

    public String getTen() {
        return Ten;
    }

    public void setTen(String ten) {
        this.Ten = ten;
    }

    public Date getNgaySinh() {
        return NgaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.NgaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return GioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.GioiTinh = gioiTinh;
    }

    public String getCCCD() {
        return CCCD;
    }

    public void setCCCD(String CCCD) {
        this.CCCD = CCCD;
    }

    public String getSoDienThoai() {
        return SoDienThoai;
    }

    public void setSoDienThoai(String SoDienThoai) {
        this.SoDienThoai = SoDienThoai;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getLop() {
        return Lop;
    }

    public void setLop(String Lop) {
        this.Lop = Lop;
    }

    public String getKhoa() {
        return Khoa;
    }

    public void setKhoa(String Khoa) {
        this.Khoa = Khoa;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String DiaChi) {
        this.DiaChi = DiaChi;
    }

    public String getDoiTuongUuTien() {
        return DoiTuongUuTien;
    }

    public void setDoiTuongUuTien(String DoiTuongUuTien) {
        this.DoiTuongUuTien = DoiTuongUuTien;
    }

    public BigDecimal getTyLeMienGiam() {
        return TyLeMienGiam;
    }

    public void setTyLeMienGiam(BigDecimal TyLeMienGiam) {
        this.TyLeMienGiam = TyLeMienGiam;
    }
}