package quanlyktx.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class HoaDon {
    private String MaHoaDon;
    private String MaHD;
    private String MaChiSo;
    private String MaNVLap;
    private String MaNVThu;
    private String KyHoaDon;
    private Date NgayLap;
    private Date HanNop;
    private BigDecimal TienPhong;
    private BigDecimal TienDien;
    private BigDecimal TienNuoc;
    private BigDecimal TienDenBu;
    private String TrangThaiThanhToan;
    private String HinhThucThanhToan;
    private Date NgayThanhToan;

    /** Hiển thị khi JOIN hóa đơn với hợp đồng và sinh viên. */
    private String maSV;
    private String hoTenSV;
    private String maPhong;

    public HoaDon() {
    }

    public String getMaHoaDon() { return MaHoaDon; }
    public void setMaHoaDon(String maHoaDon) { this.MaHoaDon = maHoaDon; }

    public String getMaHD() { return MaHD; }
    public void setMaHD(String maHD) { this.MaHD = maHD; }

    public String getMaChiSo() { return MaChiSo; }
    public void setMaChiSo(String maChiSo) { this.MaChiSo = maChiSo; }

    public String getMaNVLap() { return MaNVLap; }
    public void setMaNVLap(String maNVLap) { this.MaNVLap = maNVLap; }

    public String getMaNVThu() { return MaNVThu; }
    public void setMaNVThu(String maNVThu) { this.MaNVThu = maNVThu; }

    public String getKyHoaDon() { return KyHoaDon; }
    public void setKyHoaDon(String kyHoaDon) { this.KyHoaDon = kyHoaDon; }

    public Date getNgayLap() { return NgayLap; }
    public void setNgayLap(Date ngayLap) { this.NgayLap = ngayLap; }
    public void setNgayLap(LocalDate ngayLap) {
        this.NgayLap = ngayLap == null ? null : java.sql.Date.valueOf(ngayLap);
    }

    public Date getHanNop() { return HanNop; }
    public void setHanNop(Date hanNop) { this.HanNop = hanNop; }
    public void setHanNop(LocalDate hanNop) {
        this.HanNop = hanNop == null ? null : java.sql.Date.valueOf(hanNop);
    }

    public BigDecimal getTienPhong() { return TienPhong; }
    public void setTienPhong(BigDecimal v) { this.TienPhong = v; }
    public void setTienPhong(double v) { this.TienPhong = BigDecimal.valueOf(v); }

    public BigDecimal getTienDien() { return TienDien; }
    public void setTienDien(BigDecimal v) { this.TienDien = v; }
    public void setTienDien(double v) { this.TienDien = BigDecimal.valueOf(v); }

    public BigDecimal getTienNuoc() { return TienNuoc; }
    public void setTienNuoc(BigDecimal v) { this.TienNuoc = v; }
    public void setTienNuoc(double v) { this.TienNuoc = BigDecimal.valueOf(v); }

    public BigDecimal getTienDenBu() { return TienDenBu; }
    public void setTienDenBu(BigDecimal v) { this.TienDenBu = v; }
    public void setTienDenBu(double v) { this.TienDenBu = BigDecimal.valueOf(v); }

    public String getTrangThaiThanhToan() { return TrangThaiThanhToan; }
    public void setTrangThaiThanhToan(String v) { this.TrangThaiThanhToan = v; }

    public String getHinhThucThanhToan() { return HinhThucThanhToan; }
    public void setHinhThucThanhToan(String v) { this.HinhThucThanhToan = v; }

    public Date getNgayThanhToan() { return NgayThanhToan; }
    public void setNgayThanhToan(Date ngayThanhToan) { this.NgayThanhToan = ngayThanhToan; }
    public void setNgayThanhToan(LocalDate ngayThanhToan) {
        this.NgayThanhToan = ngayThanhToan == null ? null : java.sql.Date.valueOf(ngayThanhToan);
    }

    public BigDecimal getTongTien() {
        return nz(TienPhong).add(nz(TienDien)).add(nz(TienNuoc)).add(nz(TienDenBu));
    }

    private static BigDecimal nz(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public String getHoTenSV() { return hoTenSV; }
    public void setHoTenSV(String hoTenSV) { this.hoTenSV = hoTenSV; }

    public String getMaPhong() { return maPhong; }
    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }
}
