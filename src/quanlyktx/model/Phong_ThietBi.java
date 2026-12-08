package quanlyktx.model;

public class Phong_ThietBi {
    String MaPhong;
    String MaThietBi;
    int SoLuong;
    String TinhTrang;

    public Phong_ThietBi() {
    }

    public Phong_ThietBi(String MaPhong, String MaThietBi,int SoLuong, String TinhTrang) {
        this.MaPhong = MaPhong;
        this.MaThietBi = MaThietBi;
        this.SoLuong = SoLuong;
        this.TinhTrang = TinhTrang;
    }

    public String getMaPhong() {
        return MaPhong;
    }

    public void setMaPhong(String MaPhong) {
        this.MaPhong = MaPhong;
    }

    public String getMaThietBi() {
        return MaThietBi;
    }

    public void setMaThietBi(String MaThietBi) {
        this.MaThietBi = MaThietBi;
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int SoLuong) {
        this.SoLuong = SoLuong;
    }

    public String getTinhTrang() {
        return TinhTrang;
    }

    public void setTinhTrang(String TinhTrang) {
        this.TinhTrang = TinhTrang;
    }
}
