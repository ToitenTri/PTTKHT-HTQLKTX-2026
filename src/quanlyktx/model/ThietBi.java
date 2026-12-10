package quanlyktx.model;

import java.math.BigDecimal;

public class ThietBi {
    private String MaThietBi;
    private String TenThietBi;
    private String DonViTinh;
    private BigDecimal DonGiaDenBu;

    public ThietBi() {
    }

    public ThietBi(String maThietBi, String tenThietBi, String donViTinh, BigDecimal donGiaDenBu) {
        this.MaThietBi = maThietBi;
        this.TenThietBi = tenThietBi;
        this.DonViTinh = donViTinh;
        this.DonGiaDenBu = donGiaDenBu;
    }

    public String getMaThietBi() { return MaThietBi; }
    public void setMaThietBi(String maThietBi) { this.MaThietBi = maThietBi; }

    public String getTenThietBi() { return TenThietBi; }
    public void setTenThietBi(String tenThietBi) { this.TenThietBi = tenThietBi; }

    public String getDonViTinh() { return DonViTinh; }
    public void setDonViTinh(String donViTinh) { this.DonViTinh = donViTinh; }

    public BigDecimal getDonGiaDenBu() { return DonGiaDenBu; }
    public void setDonGiaDenBu(BigDecimal donGiaDenBu) { this.DonGiaDenBu = donGiaDenBu; }
}
