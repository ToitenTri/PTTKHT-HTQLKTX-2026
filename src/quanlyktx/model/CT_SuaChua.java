package quanlyktx.model;

public class CT_SuaChua {
    private String MaYeuCau;
    private String MaThietBi;
    private String NoiDungHong;

    public CT_SuaChua() {
    }

    public CT_SuaChua(String MaYeuCau, String MaThietBi, String NoiDungHong) {
        this.MaYeuCau = MaYeuCau;
        this.MaThietBi = MaThietBi;
        this.NoiDungHong = NoiDungHong;
    }

    public String getMaYeuCau() {
        return MaYeuCau;
    }

    public void setMaYeuCau(String MaYeuCau) {
        this.MaYeuCau = MaYeuCau;
    }

    public String getMaThietBi() {
        return MaThietBi;
    }

    public void setMaThietBi(String MaThietBi) {
        this.MaThietBi = MaThietBi;
    }

    public String getNoiDungHong() {
        return NoiDungHong;
    }

    public void setNoiDungHong(String NoiDungHong) {
        this.NoiDungHong = NoiDungHong;
    }
}