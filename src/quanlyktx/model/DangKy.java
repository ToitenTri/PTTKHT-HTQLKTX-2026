package quanlyktx.model;

import java.time.LocalDate;
import java.util.Date;

public class DangKy {
    private String MaDK;
    private String MSSV;
    private String MaLoaiPhong;
    private Date NgayNop;
    private String HocKy;
    private String NamHoc;
    private String TrangThaiDuyet;
    private String LyDo;

    /** Hiển thị khi JOIN, không lưu trong bảng dangky. */
    private String hoTenSV;
    private String gioiTinhSV;
    private String tenLoaiPhong;
    private String doiTuongUuTien;
    private double tyLeMienGiam;
    private boolean biCamKTX;

    public DangKy() {
    }

    public String getMaDK() { return MaDK; }
    public void setMaDK(String maDK) { this.MaDK = maDK; }

    public String getMSSV() { return MSSV; }
    public void setMSSV(String mssv) { this.MSSV = mssv; }

    public String getMaSV() { return MSSV; }
    public void setMaSV(String maSV) { this.MSSV = maSV; }

    public String getMaLoaiPhong() { return MaLoaiPhong; }
    public void setMaLoaiPhong(String maLoaiPhong) { this.MaLoaiPhong = maLoaiPhong; }

    public Date getNgayNop() { return NgayNop; }
    public void setNgayNop(Date ngayNop) { this.NgayNop = ngayNop; }
    public void setNgayNop(LocalDate ngayNop) {
        this.NgayNop = ngayNop == null ? null : java.sql.Date.valueOf(ngayNop);
    }

    public String getHocKy() { return HocKy; }
    public void setHocKy(String hocKy) { this.HocKy = hocKy; }

    public String getNamHoc() { return NamHoc; }
    public void setNamHoc(String namHoc) { this.NamHoc = namHoc; }

    public String getTrangThaiDuyet() { return TrangThaiDuyet; }
    public void setTrangThaiDuyet(String trangThaiDuyet) { this.TrangThaiDuyet = trangThaiDuyet; }

    public String getLyDo() { return LyDo; }
    public void setLyDo(String lyDo) { this.LyDo = lyDo; }

    public String getHoTenSV() { return hoTenSV; }
    public void setHoTenSV(String hoTenSV) { this.hoTenSV = hoTenSV; }

    public String getGioiTinhSV() { return gioiTinhSV; }
    public void setGioiTinhSV(String gioiTinhSV) { this.gioiTinhSV = gioiTinhSV; }

    public String getTenLoaiPhong() { return tenLoaiPhong; }
    public void setTenLoaiPhong(String tenLoaiPhong) { this.tenLoaiPhong = tenLoaiPhong; }

    public String getDoiTuongUuTien() { return doiTuongUuTien; }
    public void setDoiTuongUuTien(String doiTuongUuTien) { this.doiTuongUuTien = doiTuongUuTien; }

    public double getTyLeMienGiam() { return tyLeMienGiam; }
    public void setTyLeMienGiam(double tyLeMienGiam) { this.tyLeMienGiam = tyLeMienGiam; }

    public boolean isBiCamKTX() { return biCamKTX; }
    public void setBiCamKTX(boolean biCamKTX) { this.biCamKTX = biCamKTX; }
}
