package quanlyktx.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class ChiSoDienNuoc {
    private String MaChiSo;
    private String MaPhong;
    private String MaNV;
    private int Thang;
    private int Nam;
    private BigDecimal ChiSoDienCu;
    private BigDecimal ChiSoDienMoi;
    private BigDecimal ChiSoNuocCu;
    private BigDecimal ChiSoNuocMoi;
    private Date NgayChot;
    private Date NgayApDung;
    private BigDecimal DonGiaDien;
    private BigDecimal DonGiaNuoc;

    public ChiSoDienNuoc() {
    }

    public String getMaChiSo() { return MaChiSo; }
    public void setMaChiSo(String maChiSo) { this.MaChiSo = maChiSo; }

    public String getMaPhong() { return MaPhong; }
    public void setMaPhong(String maPhong) { this.MaPhong = maPhong; }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { this.MaNV = maNV; }

    public int getThang() { return Thang; }
    public void setThang(int thang) { this.Thang = thang; }

    public int getNam() { return Nam; }
    public void setNam(int nam) { this.Nam = nam; }

    public BigDecimal getChiSoDienCu() { return ChiSoDienCu; }
    public void setChiSoDienCu(BigDecimal v) { this.ChiSoDienCu = v; }
    public void setChiSoDienCu(double v) { this.ChiSoDienCu = BigDecimal.valueOf(v); }

    public BigDecimal getChiSoDienMoi() { return ChiSoDienMoi; }
    public void setChiSoDienMoi(BigDecimal v) { this.ChiSoDienMoi = v; }
    public void setChiSoDienMoi(double v) { this.ChiSoDienMoi = BigDecimal.valueOf(v); }

    public BigDecimal getChiSoNuocCu() { return ChiSoNuocCu; }
    public void setChiSoNuocCu(BigDecimal v) { this.ChiSoNuocCu = v; }
    public void setChiSoNuocCu(double v) { this.ChiSoNuocCu = BigDecimal.valueOf(v); }

    public BigDecimal getChiSoNuocMoi() { return ChiSoNuocMoi; }
    public void setChiSoNuocMoi(BigDecimal v) { this.ChiSoNuocMoi = v; }
    public void setChiSoNuocMoi(double v) { this.ChiSoNuocMoi = BigDecimal.valueOf(v); }

    public Date getNgayChot() { return NgayChot; }
    public void setNgayChot(Date ngayChot) { this.NgayChot = ngayChot; }
    public void setNgayChot(LocalDate ngayChot) {
        this.NgayChot = ngayChot == null ? null : java.sql.Date.valueOf(ngayChot);
    }

    public Date getNgayApDung() { return NgayApDung; }
    public void setNgayApDung(Date ngayApDung) { this.NgayApDung = ngayApDung; }
    public void setNgayApDung(LocalDate ngayApDung) {
        this.NgayApDung = ngayApDung == null ? null : java.sql.Date.valueOf(ngayApDung);
    }

    public BigDecimal getDonGiaDien() { return DonGiaDien; }
    public void setDonGiaDien(BigDecimal v) { this.DonGiaDien = v; }
    public void setDonGiaDien(double v) { this.DonGiaDien = BigDecimal.valueOf(v); }

    public BigDecimal getDonGiaNuoc() { return DonGiaNuoc; }
    public void setDonGiaNuoc(BigDecimal v) { this.DonGiaNuoc = v; }
    public void setDonGiaNuoc(double v) { this.DonGiaNuoc = BigDecimal.valueOf(v); }

    public double getDienTieuThu() {
        if (ChiSoDienMoi == null || ChiSoDienCu == null) return 0;
        return ChiSoDienMoi.subtract(ChiSoDienCu).doubleValue();
    }

    public double getNuocTieuThu() {
        if (ChiSoNuocMoi == null || ChiSoNuocCu == null) return 0;
        return ChiSoNuocMoi.subtract(ChiSoNuocCu).doubleValue();
    }
}
