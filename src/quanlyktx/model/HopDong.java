package quanlyktx.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class HopDong {
    private String MaHD;
    private String MSSV;
    private String MaPhong;
    private String MaNV;
    private Date NgayLap;
    private Date NgayBatDau;
    private Date NgayKetThuc;
    private BigDecimal TienCoc;
    private BigDecimal DonGiaApDung;
    private BigDecimal TyLeMienGiam;
    private String TrangThai;

    /** Hiển thị khi JOIN. */
    private String hoTenSV;
    private String tenPhong;

    public HopDong() {
    }

    public String getMaHD() { return MaHD; }
    public void setMaHD(String maHD) { this.MaHD = maHD; }

    public String getMSSV() { return MSSV; }
    public void setMSSV(String mssv) { this.MSSV = mssv; }

    public String getMaSV() { return MSSV; }
    public void setMaSV(String maSV) { this.MSSV = maSV; }

    public String getMaPhong() { return MaPhong; }
    public void setMaPhong(String maPhong) { this.MaPhong = maPhong; }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { this.MaNV = maNV; }

    public Date getNgayLap() { return NgayLap; }
    public void setNgayLap(Date ngayLap) { this.NgayLap = ngayLap; }
    public void setNgayLap(LocalDate ngayLap) {
        this.NgayLap = ngayLap == null ? null : java.sql.Date.valueOf(ngayLap);
    }

    public Date getNgayBatDau() { return NgayBatDau; }
    public void setNgayBatDau(Date ngayBatDau) { this.NgayBatDau = ngayBatDau; }
    public void setNgayBatDau(LocalDate ngayBatDau) {
        this.NgayBatDau = ngayBatDau == null ? null : java.sql.Date.valueOf(ngayBatDau);
    }

    public Date getNgayKetThuc() { return NgayKetThuc; }
    public void setNgayKetThuc(Date ngayKetThuc) { this.NgayKetThuc = ngayKetThuc; }
    public void setNgayKetThuc(LocalDate ngayKetThuc) {
        this.NgayKetThuc = ngayKetThuc == null ? null : java.sql.Date.valueOf(ngayKetThuc);
    }

    public BigDecimal getTienCoc() { return TienCoc; }
    public void setTienCoc(BigDecimal tienCoc) { this.TienCoc = tienCoc; }
    public void setTienCoc(double tienCoc) { this.TienCoc = BigDecimal.valueOf(tienCoc); }

    public BigDecimal getDonGiaApDung() { return DonGiaApDung; }
    public void setDonGiaApDung(BigDecimal donGiaApDung) { this.DonGiaApDung = donGiaApDung; }
    public void setDonGiaApDung(double donGiaApDung) { this.DonGiaApDung = BigDecimal.valueOf(donGiaApDung); }

    public BigDecimal getTyLeMienGiam() { return TyLeMienGiam; }
    public void setTyLeMienGiam(BigDecimal tyLeMienGiam) { this.TyLeMienGiam = tyLeMienGiam; }
    public void setTyLeMienGiam(double tyLeMienGiam) { this.TyLeMienGiam = BigDecimal.valueOf(tyLeMienGiam); }

    /** Cột CSDL là tylemiengiamapdung. */
    public BigDecimal getTyLeMienGiamApDung() { return TyLeMienGiam; }
    public void setTyLeMienGiamApDung(BigDecimal tyLe) { this.TyLeMienGiam = tyLe; }
    public void setTyLeMienGiamApDung(double tyLe) { this.TyLeMienGiam = BigDecimal.valueOf(tyLe); }

    public String getTrangThai() { return TrangThai; }
    public void setTrangThai(String trangThai) { this.TrangThai = trangThai; }

    public String getHoTenSV() { return hoTenSV; }
    public void setHoTenSV(String hoTenSV) { this.hoTenSV = hoTenSV; }

    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }
}
