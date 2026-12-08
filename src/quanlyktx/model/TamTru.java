package quanlyktx.model;

import java.util.Date;

public class TamTru {
    private String MaTamTru;
    private String MaSV;
    private String MaPhong;
    private String MaNV;
    private Date NgayLap;
    private Date NgayBatDau;

    public TamTru() {
    }

    public TamTru(String MaTamTru, String MaSV, String MaPhong, String MaNV,
                  Date NgayLap, Date NgayBatDau) {
        this.MaTamTru = MaTamTru;
        this.MaSV = MaSV;
        this.MaPhong = MaPhong;
        this.MaNV = MaNV;
        this.NgayLap = NgayLap;
        this.NgayBatDau = NgayBatDau;
    }

    public String getMaTamTru() {
        return MaTamTru;
    }

    public void setMaTamTru(String MaTamTru) {
        this.MaTamTru = MaTamTru;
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

    public void setMaNV(String MaNV) {
        this.MaNV = MaNV;
    }

    public Date getNgayLap() {
        return NgayLap;
    }

    public void setNgayLap(Date ngayLap) {
        this.NgayLap = NgayLap;
    }

    public Date getNgayBatDau() {
        return NgayBatDau;
    }

    public void setNgayBatDau(Date NgayBatDau) {
        this.NgayBatDau = NgayBatDau;
    }
}
