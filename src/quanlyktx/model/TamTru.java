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

    public TamTru(String maTamTru, String maSV, String maPhong, String maNV, Date ngayLap, Date ngayBatDau) {
        this.MaTamTru = maTamTru;
        this.MaSV = maSV;
        this.MaPhong = maPhong;
        this.MaNV = maNV;
        this.NgayLap = ngayLap;
        this.NgayBatDau = ngayBatDau;
    }

    public String getMaTamTru() { return MaTamTru; }
    public void setMaTamTru(String maTamTru) { this.MaTamTru = maTamTru; }

    public String getMaSV() { return MaSV; }
    public void setMaSV(String maSV) { this.MaSV = maSV; }

    public String getMaPhong() { return MaPhong; }
    public void setMaPhong(String maPhong) { this.MaPhong = maPhong; }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { this.MaNV = maNV; }

    public Date getNgayLap() { return NgayLap; }
    public void setNgayLap(Date ngayLap) { this.NgayLap = ngayLap; }

    public Date getNgayBatDau() { return NgayBatDau; }
    public void setNgayBatDau(Date ngayBatDau) { this.NgayBatDau = ngayBatDau; }
}
