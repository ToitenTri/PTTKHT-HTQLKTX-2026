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

    public ViPham(String maVP, String maSV, String maPhong, String maNV,
                  Date ngayViPham, String noiDungViPham, String hinhThucXuLy) {
        this.MaVP = maVP;
        this.MaSV = maSV;
        this.MaPhong = maPhong;
        this.MaNV = maNV;
        this.NgayViPham = ngayViPham;
        this.NoiDungViPham = noiDungViPham;
        this.HinhThucXuLy = hinhThucXuLy;
    }

    public String getMaVP() { return MaVP; }
    public void setMaVP(String maVP) { this.MaVP = maVP; }

    public String getMaSV() { return MaSV; }
    public void setMaSV(String maSV) { this.MaSV = maSV; }

    public String getMaPhong() { return MaPhong; }
    public void setMaPhong(String maPhong) { this.MaPhong = maPhong; }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { this.MaNV = maNV; }

    public Date getNgayViPham() { return NgayViPham; }
    public void setNgayViPham(Date ngayViPham) { this.NgayViPham = ngayViPham; }

    public String getNoiDungViPham() { return NoiDungViPham; }
    public void setNoiDungViPham(String noiDungViPham) { this.NoiDungViPham = noiDungViPham; }

    public String getHinhThucXuLy() { return HinhThucXuLy; }
    public void setHinhThucXuLy(String hinhThucXuLy) { this.HinhThucXuLy = hinhThucXuLy; }
}
