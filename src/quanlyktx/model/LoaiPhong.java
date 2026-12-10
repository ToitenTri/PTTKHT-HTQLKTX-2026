package quanlyktx.model;

import java.math.BigDecimal;

public class LoaiPhong {
    private String MaLoaiPhong;
    private String TenLoaiPhong;
    private int SucChua;
    private BigDecimal DonGiaPhong;
    private BigDecimal DinhMucDien;
    private BigDecimal DinhMucNuoc;

    public LoaiPhong() {
    }

    public LoaiPhong(String maLoaiPhong, String tenLoaiPhong, int sucChua,
                     BigDecimal donGiaPhong, BigDecimal dinhMucDien, BigDecimal dinhMucNuoc) {
        this.MaLoaiPhong = maLoaiPhong;
        this.TenLoaiPhong = tenLoaiPhong;
        this.SucChua = sucChua;
        this.DonGiaPhong = donGiaPhong;
        this.DinhMucDien = dinhMucDien;
        this.DinhMucNuoc = dinhMucNuoc;
    }

    public String getMaLoaiPhong() { return MaLoaiPhong; }
    public void setMaLoaiPhong(String maLoaiPhong) { this.MaLoaiPhong = maLoaiPhong; }

    public String getTenLoaiPhong() { return TenLoaiPhong; }
    public void setTenLoaiPhong(String tenLoaiPhong) { this.TenLoaiPhong = tenLoaiPhong; }

    public int getSucChua() { return SucChua; }
    public void setSucChua(int sucChua) { this.SucChua = sucChua; }

    public BigDecimal getDonGiaPhong() { return DonGiaPhong; }
    public void setDonGiaPhong(BigDecimal donGiaPhong) { this.DonGiaPhong = donGiaPhong; }
    public void setDonGiaPhong(double donGiaPhong) { this.DonGiaPhong = BigDecimal.valueOf(donGiaPhong); }

    public BigDecimal getDinhMucDien() { return DinhMucDien; }
    public void setDinhMucDien(BigDecimal dinhMucDien) { this.DinhMucDien = dinhMucDien; }
    public void setDinhMucDien(double dinhMucDien) { this.DinhMucDien = BigDecimal.valueOf(dinhMucDien); }

    public BigDecimal getDinhMucNuoc() { return DinhMucNuoc; }
    public void setDinhMucNuoc(BigDecimal dinhMucNuoc) { this.DinhMucNuoc = dinhMucNuoc; }
    public void setDinhMucNuoc(double dinhMucNuoc) { this.DinhMucNuoc = BigDecimal.valueOf(dinhMucNuoc); }

    @Override
    public String toString() {
        double gia = DonGiaPhong == null ? 0 : DonGiaPhong.doubleValue();
        return TenLoaiPhong + " (" + String.format("%,.0f", gia) + " đ/tháng)";
    }
}
