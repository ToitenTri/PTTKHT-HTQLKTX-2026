package quanlyktx.model;

import java.math.BigDecimal;

public class ThietBi {
    String MaThietBi;
    String TenThietBi;
    String DonViTinh;
    BigDecimal DonGiaDenBu;

    public ThietBi(String MaThietBi, String TenThietBi, String DonViTinh, BigDecimal DonGiaDenBu) {
        this.MaThietBi = MaThietBi;
        this.TenThietBi = TenThietBi;
        this.DonViTinh = DonViTinh;
        this.DonGiaDenBu = DonGiaDenBu;
    }

    public String getMaThietBi() {
        return MaThietBi;
    }

    public void setMaThietBi(String MaThietBi) {
        this.MaThietBi = MaThietBi;
    }

    public String getTenThietBi() {
        return TenThietBi;
    }

    public void setTenThietBi(String TenThietBi) {
        this.TenThietBi = TenThietBi;
    }

    public String getDonViTinh() {
        return DonViTinh;
    }

    public void setDonViTinh(String DonViTinh) {
        this.DonViTinh = DonViTinh;
    }

    public BigDecimal getDonGiaDenBu() {
        return DonGiaDenBu;
    }

    public void setDonGiaDenBu(BigDecimal DonGiaDenBu) {
        this.DonGiaDenBu = DonGiaDenBu;
    }
}

