package quanlyktx.model;

import java.math.BigDecimal;
import java.util.Date;

public class ChiSoDienNuoc {
     String MaChiSo;
    String MaPhong;
     String MaNV;
    int Thang;
    int Nam;
     BigDecimal ChiSoDienCu;
     BigDecimal ChiSoDienMoi;
    BigDecimal ChiSoNuocCu;
    BigDecimal ChiSoNuocMoi;
     Date NgayChot;
    Date NgayApDung;
   BigDecimal DonGiaDien;
   BigDecimal DonGiaNuoc;

    public ChiSoDienNuoc() {
    }

    public ChiSoDienNuoc(String MaChiSo, String MaPhong, String MaNV, int Thang, int Nam,
                         BigDecimal ChiSoDienCu, BigDecimal ChiSoDienMoi,
                         BigDecimal ChiSoNuocCu, BigDecimal ChiSoNuocMoi,
                         Date NgayChot, Date NgayApDung,
                         BigDecimal DonGiaDien, BigDecimal DonGiaNuoc) {
        this.MaChiSo = MaChiSo;
        this.MaPhong = MaPhong;
        this.MaNV = MaNV;
        this.Thang = Thang;
        this.Nam = Nam;
        this.ChiSoDienCu = ChiSoDienCu;
        this.ChiSoDienMoi = ChiSoDienMoi;
        this.ChiSoNuocCu = ChiSoNuocCu;
        this.ChiSoNuocMoi = ChiSoNuocMoi;
        this.NgayChot = NgayChot;
        this.NgayApDung = NgayApDung;
        this.DonGiaDien = DonGiaDien;
        this.DonGiaNuoc = DonGiaNuoc;
    }

    public String getMaChiSo() {
        return MaChiSo;
    }

    public void setMaChiSo(String MaChiSo) {
        this.MaChiSo = MaChiSo;
    }

    public String getMaPhong() {
        return MaPhong;
    }

    public void setMaPhong(String MaPhong) {
        this.MaPhong = MaPhong;
    }

    public String getMaNV() {
        return MaNV;
    }

    public void setMaNV(String MaNV) {
        this.MaNV = MaNV;
    }

    public int getThang() {
        return Thang;
    }

    public void setThang(int Thang) {
        this.Thang = Thang;
    }

    public int getNam() {
        return Nam;
    }

    public void setNam(int Nam) {
        this.Nam = Nam;
    }

    public BigDecimal getChiSoDienCu() {
        return ChiSoDienCu;
    }

    public void setChiSoDienCu(BigDecimal ChiSoDienCu) {
        this.ChiSoDienCu = ChiSoDienCu;
    }

    public BigDecimal getChiSoDienMoi() {
        return ChiSoDienMoi;
    }

    public void setChiSoDienMoi(BigDecimal ChiSoDienMoi) {
        this.ChiSoDienMoi = ChiSoDienMoi;
    }

    public BigDecimal getChiSoNuocCu() {
        return ChiSoNuocCu;
    }

    public void setChiSoNuocCu(BigDecimal ChiSoNuocCu) {
        this.ChiSoNuocCu = ChiSoNuocCu;
    }

    public BigDecimal getChiSoNuocMoi() {
        return ChiSoNuocMoi;
    }

    public void setChiSoNuocMoi(BigDecimal ChiSoNuocMoi) {
        this.ChiSoNuocMoi = ChiSoNuocMoi;
    }

    public Date getNgayChot() {
        return NgayChot;
    }

    public void setNgayChot(Date NgayChot) {
        this.NgayChot = NgayChot;
    }

    public Date getNgayApDung() {
        return NgayApDung;
    }

    public void setNgayApDung(Date NgayApDung) {
        this.NgayApDung = NgayApDung;
    }

    public BigDecimal getDonGiaDien() {
        return DonGiaDien;
    }

    public void setDonGiaDien(BigDecimal DonGiaDien) {
        this.DonGiaDien = DonGiaDien;
    }

    public BigDecimal getDonGiaNuoc() {
        return DonGiaNuoc;
    }

    public void setDonGiaNuoc(BigDecimal DonGiaNuoc) {
        this.DonGiaNuoc = DonGiaNuoc;
    }
}

