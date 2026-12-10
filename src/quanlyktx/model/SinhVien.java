package quanlyktx.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class SinhVien {
    private String MSSV;
    private String HoDem;
    private String Ten;
    private Date NgaySinh;
    private String GioiTinh;
    private String CCCD;
    private String SoDienThoai;
    private String Email;
    private String Lop;
    private String Khoa;
    private String DiaChi;
    private String DoiTuongUuTien;
    private BigDecimal TyLeMienGiam;

    /** Trạng thái tính từ hợp đồng, không lưu trong bảng sinhvien. */
    private String trangThaiNoiTru;

    public SinhVien() {
    }

    public SinhVien(String mssv, String hoDem, String ten, Date ngaySinh,
                    String gioiTinh, String cccd, String soDienThoai, String email,
                    String lop, String khoa, String diaChi,
                    String doiTuongUuTien, BigDecimal tyLeMienGiam) {
        this.MSSV = mssv;
        this.HoDem = hoDem;
        this.Ten = ten;
        this.NgaySinh = ngaySinh;
        this.GioiTinh = gioiTinh;
        this.CCCD = cccd;
        this.SoDienThoai = soDienThoai;
        this.Email = email;
        this.Lop = lop;
        this.Khoa = khoa;
        this.DiaChi = diaChi;
        this.DoiTuongUuTien = doiTuongUuTien;
        this.TyLeMienGiam = tyLeMienGiam;
    }

    public String getMSSV() { return MSSV; }
    public void setMSSV(String mssv) { this.MSSV = mssv; }

    public String getMaSV() { return MSSV; }
    public void setMaSV(String maSV) { this.MSSV = maSV; }

    public String getHoDem() { return HoDem; }
    public void setHoDem(String hoDem) { this.HoDem = hoDem; }

    public String getTen() { return Ten; }
    public void setTen(String ten) { this.Ten = ten; }

    public Date getNgaySinh() { return NgaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.NgaySinh = ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) {
        this.NgaySinh = ngaySinh == null ? null : java.sql.Date.valueOf(ngaySinh);
    }

    public String getGioiTinh() { return GioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.GioiTinh = gioiTinh; }

    public String getCccd() { return CCCD; }
    public void setCccd(String cccd) { this.CCCD = cccd; }

    public String getSoDienThoai() { return SoDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.SoDienThoai = soDienThoai; }

    public String getEmail() { return Email; }
    public void setEmail(String email) { this.Email = email; }

    public String getLop() { return Lop; }
    public void setLop(String lop) { this.Lop = lop; }

    public String getKhoa() { return Khoa; }
    public void setKhoa(String khoa) { this.Khoa = khoa; }

    public String getDiaChi() { return DiaChi; }
    public void setDiaChi(String diaChi) { this.DiaChi = diaChi; }

    public String getDoiTuongUuTien() { return DoiTuongUuTien; }
    public void setDoiTuongUuTien(String doiTuongUuTien) { this.DoiTuongUuTien = doiTuongUuTien; }

    public BigDecimal getTyLeMienGiam() { return TyLeMienGiam; }
    public void setTyLeMienGiam(BigDecimal tyLeMienGiam) { this.TyLeMienGiam = tyLeMienGiam; }
    public void setTyLeMienGiam(double tyLeMienGiam) { this.TyLeMienGiam = BigDecimal.valueOf(tyLeMienGiam); }

    public String getTrangThaiNoiTru() { return trangThaiNoiTru; }
    public void setTrangThaiNoiTru(String trangThaiNoiTru) { this.trangThaiNoiTru = trangThaiNoiTru; }

    public String getHoTen() {
        return (HoDem != null ? HoDem : "") + " " + (Ten != null ? Ten : "");
    }
}
