package quanlyktx.model;

import java.time.LocalDate;
import java.util.Date;

public class YeuCauPhong {
    private String MaYC;
    private String MaHD;
    private String MaPhongMoi;
    private String LoaiYeuCau;
    private Date NgayGui;
    private String LyDo;
    private String KetQuaXuLy;

    /** Tra từ hợp đồng, không lưu trong bảng yeucauphong. */
    private String maSV;
    private String hoTenSV;
    private String maPhongHienTai;

    public YeuCauPhong() {
    }

    public String getMaYC() { return MaYC; }
    public void setMaYC(String maYC) { this.MaYC = maYC; }

    public String getMaHD() { return MaHD; }
    public void setMaHD(String maHD) { this.MaHD = maHD; }

    public String getMaPhongMoi() { return MaPhongMoi; }
    public void setMaPhongMoi(String maPhongMoi) { this.MaPhongMoi = maPhongMoi; }

    public String getLoaiYeuCau() { return LoaiYeuCau; }
    public void setLoaiYeuCau(String loaiYeuCau) { this.LoaiYeuCau = loaiYeuCau; }

    public Date getNgayGui() { return NgayGui; }
    public void setNgayGui(Date ngayGui) { this.NgayGui = ngayGui; }
    public void setNgayGui(LocalDate ngayGui) {
        this.NgayGui = ngayGui == null ? null : java.sql.Date.valueOf(ngayGui);
    }

    public String getLyDo() { return LyDo; }
    public void setLyDo(String lyDo) { this.LyDo = lyDo; }

    public String getKetQuaXuLy() { return KetQuaXuLy; }
    public void setKetQuaXuLy(String ketQuaXuLy) { this.KetQuaXuLy = ketQuaXuLy; }

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public String getHoTenSV() { return hoTenSV; }
    public void setHoTenSV(String hoTenSV) { this.hoTenSV = hoTenSV; }

    public String getMaPhongHienTai() { return maPhongHienTai; }
    public void setMaPhongHienTai(String maPhongHienTai) { this.maPhongHienTai = maPhongHienTai; }
}
