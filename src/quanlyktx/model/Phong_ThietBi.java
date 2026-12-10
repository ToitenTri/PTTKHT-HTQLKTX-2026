package quanlyktx.model;

public class Phong_ThietBi {
    private String MaPhong;
    private String MaThietBi;
    private int SoLuong;
    private String TinhTrang;

    public Phong_ThietBi() {
    }

    public Phong_ThietBi(String maPhong, String maThietBi, int soLuong, String tinhTrang) {
        this.MaPhong = maPhong;
        this.MaThietBi = maThietBi;
        this.SoLuong = soLuong;
        this.TinhTrang = tinhTrang;
    }

    public String getMaPhong() { return MaPhong; }
    public void setMaPhong(String maPhong) { this.MaPhong = maPhong; }

    public String getMaThietBi() { return MaThietBi; }
    public void setMaThietBi(String maThietBi) { this.MaThietBi = maThietBi; }

    public int getSoLuong() { return SoLuong; }
    public void setSoLuong(int soLuong) { this.SoLuong = soLuong; }

    public String getTinhTrang() { return TinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.TinhTrang = tinhTrang; }
}
