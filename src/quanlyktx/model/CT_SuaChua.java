package quanlyktx.model;

public class CT_SuaChua {
    private String MaYeuCau;
    private String MaThietBi;
    private String NoiDungHong;

    public CT_SuaChua() {
    }

    public CT_SuaChua(String maYeuCau, String maThietBi, String noiDungHong) {
        this.MaYeuCau = maYeuCau;
        this.MaThietBi = maThietBi;
        this.NoiDungHong = noiDungHong;
    }

    public String getMaYeuCau() { return MaYeuCau; }
    public void setMaYeuCau(String maYeuCau) { this.MaYeuCau = maYeuCau; }

    public String getMaThietBi() { return MaThietBi; }
    public void setMaThietBi(String maThietBi) { this.MaThietBi = maThietBi; }

    public String getNoiDungHong() { return NoiDungHong; }
    public void setNoiDungHong(String noiDungHong) { this.NoiDungHong = noiDungHong; }
}
