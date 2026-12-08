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
public class HoaDon {

    String MaHoaDon;
    String MaHD;
    String MaChiSo;
    String MaNVLap;
    String MaNVThu;
    String KyHoaDon;
    Date NgayLap;
    Date HanNop;
    BigDecimal TienPhong;
    BigDecimal TienDien;
    BigDecimal TienNuoc;
    BigDecimal TienDenBu;
    String TrangThaiThanhToan;
    String HinhThucThanhToan;
    Date NgayThanhToan;
    public HoaDon() {
    }

    public HoaDon(String MaHoaDon, String MaHD, String MaChiSo, String MaNVLap, String MaNVThu,
                  String KyHoaDon, Date NgayLap, Date HanNop,
                  BigDecimal TienPhong, BigDecimal TienDien, BigDecimal TienNuoc, BigDecimal TienDenBu,
                  String TrangThaiThanhToan, String HinhThucThanhToan, String NgayThanhToan) {
        this.MaHoaDon = MaHoaDon;
        this.MaHD = MaHD;
        this.MaChiSo = MaChiSo;
        this.MaNVLap = MaNVLap;
        this.MaNVThu = MaNVThu;
        this.KyHoaDon = KyHoaDon;
        this.NgayLap = NgayLap;
        this.HanNop = HanNop;
        this.TienPhong = TienPhong;
        this.TienDien = TienDien;
        this.TienNuoc = TienNuoc;
        this.TienDenBu = TienDenBu;
        this.TrangThaiThanhToan = TrangThaiThanhToan;
        this.HinhThucThanhToan = HinhThucThanhToan;
    }

    public String getMaHoaDon() {
        return MaHoaDon;
    }

    public void setMaHoaDon(String MaHoaDon) {
        this.MaHoaDon = MaHoaDon;
    }

    public String getMaHD() {
        return MaHD;
    }

    public void setMaHD(String MaHD) {
        this.MaHD = MaHD;
    }

    public String getMaChiSo() {
        return MaChiSo;
    }

    public void setMaChiSo(String MaChiSo) {
        this.MaChiSo = MaChiSo;
    }

    public String getMaNVLap() {
        return MaNVLap;
    }

    public void setMaNVLap(String MaNVLap) {
        this.MaNVLap = MaNVLap;
    }

    public String getMaNVThu() {
        return MaNVThu;
    }

    public void setMaNVThu(String maNVThu) {
        this.MaNVThu = maNVThu;
    }

    public String getKyHoaDon() {
        return KyHoaDon;
    }

    public void setKyHoaDon(String KyHoaDon) {
        this.KyHoaDon = KyHoaDon;
    }

    public Date getNgayLap() {
        return NgayLap;
    }

    public void setNgayLap(Date NgayLap) {
        this.NgayLap = NgayLap;
    }

    public Date getHanNop() {
        return HanNop;
    }

    public void setHanNop(Date HanNop) {
        this.HanNop = HanNop;
    }

    public BigDecimal getTienPhong() {
        return TienPhong;
    }

    public void setTienPhong(BigDecimal TienPhong) {
        this.TienPhong = TienPhong;
    }

    public BigDecimal getTienDien() {
        return TienDien;
    }

    public void setTienDien(BigDecimal TienDien) {
        this.TienDien = TienDien;
    }

    public BigDecimal getTienNuoc() {
        return TienNuoc;
    }

    public void setTienNuoc(BigDecimal TienNuoc) {
        this.TienNuoc = TienNuoc;
    }

    public BigDecimal getTienDenBu() {
        return TienDenBu;
    }

    public void setTienDenBu(BigDecimal TienDenBu) {
        this.TienDenBu = TienDenBu;
    }

    public String getTrangThaiThanhToan() {
        return TrangThaiThanhToan;
    }

    public void setTrangThaiThanhToan(String TrangThaiThanhToan) {
        this.TrangThaiThanhToan = TrangThaiThanhToan;
    }

    public String getHinhThucThanhToan() {
        return HinhThucThanhToan;
    }

    public void setHinhThucThanhToan(String HinhThucThanhToan) {
        this.HinhThucThanhToan = HinhThucThanhToan;
    }

    public Date getNgayThanhToan() {
        return NgayThanhToan;
    }

    public void setNgayThanhToan(Date NgayThanhToan) {
        this.NgayThanhToan = NgayThanhToan;
    }
}