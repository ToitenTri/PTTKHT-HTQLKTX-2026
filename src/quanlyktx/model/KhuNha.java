package quanlyktx.model;

public class KhuNha {
    private String MaKhuNha;
    private String TenKhuNha;
    private String GioiTinhKhu;
    private String MoTa;

    public KhuNha() {
    }

    public KhuNha(String maKhuNha, String tenKhuNha, String gioiTinhKhu, String moTa) {
        this.MaKhuNha = maKhuNha;
        this.TenKhuNha = tenKhuNha;
        this.GioiTinhKhu = gioiTinhKhu;
        this.MoTa = moTa;
    }

    public String getMaKhuNha() { return MaKhuNha; }
    public void setMaKhuNha(String maKhuNha) { this.MaKhuNha = maKhuNha; }

    public String getMaKhu() { return MaKhuNha; }
    public void setMaKhu(String maKhu) { this.MaKhuNha = maKhu; }

    public String getTenKhuNha() { return TenKhuNha; }
    public void setTenKhuNha(String tenKhuNha) { this.TenKhuNha = tenKhuNha; }

    public String getTenKhu() { return TenKhuNha; }
    public void setTenKhu(String tenKhu) { this.TenKhuNha = tenKhu; }

    public String getGioiTinhKhu() { return GioiTinhKhu; }
    public void setGioiTinhKhu(String gioiTinhKhu) { this.GioiTinhKhu = gioiTinhKhu; }
    public void setGioiTinh(String gioiTinhKhu) { this.GioiTinhKhu = gioiTinhKhu; }

    public String getMoTa() { return MoTa; }
    public void setMoTa(String moTa) { this.MoTa = moTa; }

    @Override
    public String toString() {
        return MaKhuNha + " - " + TenKhuNha + " (" + GioiTinhKhu + ")";
    }
}
