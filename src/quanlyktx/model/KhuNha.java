package quanlyktx.model;

public class KhuNha {
    String MaKhuNha;
    String TenKhuNha;
    String GioiTinhKhu;
    String MoTa;

    public KhuNha() {
    }

    public KhuNha(String MaKhuNha, String TenKhuNha, String GioiTinhKhu, String MoTa) {
        this.MaKhuNha = MaKhuNha;
        this.TenKhuNha = TenKhuNha;
        this.GioiTinhKhu = GioiTinhKhu;
        this.MoTa = MoTa;
    }

    public String getMaKhuNha() {
        return MaKhuNha;
    }

    public void setMaKhuNha(String maKhuNha) {
        this.MaKhuNha = maKhuNha;
    }

    public String getTenKhuNha() {
        return TenKhuNha;
    }

    public void setTenKhuNha(String tenKhuNha) {
        this.TenKhuNha = tenKhuNha;
    }

    public String getGioiTinhKhu() {
        return GioiTinhKhu;
    }

    public void setGioiTinh(String gioiTinhKhu) {
        this.GioiTinhKhu = gioiTinhKhu;
    }

    public String getMoTa() {
        return MoTa;
    }

    public void setMoTa(String moTa) {
        this.MoTa = moTa;
    }
}
