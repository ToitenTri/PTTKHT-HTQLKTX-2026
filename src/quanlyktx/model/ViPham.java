package quanlyktx.model;

import java.util.Date;

public class ViPham {
    private String MaVP;
    private String MaSV;
    private String MaPhong;
    private String MaNV;
    private Date NgayViPham;
    private String NoiDungViPham;
    private String HinhThucXuLy;

    public ViPham() {
    }

    public ViPham(String MaVP, String MaSV, String MaPhong, String MaNV,
                  Date NgayViPham, String NoiDungViPham, String HinhThucXuLy) {
        this.MaVP = MaVP;
        this.MaSV = MaSV;
        this.MaPhong = MaPhong;
        this.MaNV = MaNV;
        this.NgayViPham = NgayViPham;
        this.NoiDungViPham = NoiDungViPham;
        this.HinhThucXuLy = HinhThucXuLy;
    }

    public String getMaVP() {
        return MaVP;
    }

    public void setMaVP(String MaVP) {
        this.MaVP = MaVP;
    }

    public String getMaSV() {
        return MaSV;
    }

    public void setMaSV(String MaSV) {
        this.MaSV = MaSV;
    }

    public String getMaPhong() {
        return MaPhong;
    }

    public void setMaPhong(String MaPhong) {
        this.MaPhong = MaPhong;
    }

    public String getMaNV() {
        return MaNV;
    }

    public void setMaNV(String maNV) {
        this.MaNV = MaNV;
    }

    public Date getNgayViPham() {
        return NgayViPham;
    }

    public void setNgayViPham(Date NgayViPham) {
        this.NgayViPham = NgayViPham;
    }

    public String getNoiDungViPham() {
        return NoiDungViPham;
    }

    public void setNoiDungViPham(String NoiDungViPham) {
        this.NoiDungViPham = NoiDungViPham;
    }

    public String getHinhThucXuLy() {
        return HinhThucXuLy;
    }

    public void setHinhThucXuLy(String HinhThucXuLy) {
        this.HinhThucXuLy = HinhThucXuLy;
    }
}