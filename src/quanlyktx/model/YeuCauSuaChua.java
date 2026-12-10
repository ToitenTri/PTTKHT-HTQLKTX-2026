package quanlyktx.model;

import java.math.BigDecimal;
import java.util.Date;

public class YeuCauSuaChua {
    private String MaYeuCau;
    private String MaSV;
    private String MaPhong;
    private String MaNV;
    private Date NgayBao;
    private String TrangThai;
    private String KetQua;
    private BigDecimal ChiPhiDenBu;

    public YeuCauSuaChua() {
    }

    public YeuCauSuaChua(String maYeuCau, String maSV, String maPhong, String maNV,
                         Date ngayBao, String trangThai, String ketQua, BigDecimal chiPhiDenBu) {
        this.MaYeuCau = maYeuCau;
        this.MaSV = maSV;
        this.MaPhong = maPhong;
        this.MaNV = maNV;
        this.NgayBao = ngayBao;
        this.TrangThai = trangThai;
        this.KetQua = ketQua;
        this.ChiPhiDenBu = chiPhiDenBu;
    }

    public String getMaYeuCau() { return MaYeuCau; }
    public void setMaYeuCau(String maYeuCau) { this.MaYeuCau = maYeuCau; }

    public String getMaSV() { return MaSV; }
    public void setMaSV(String maSV) { this.MaSV = maSV; }

    public String getMaPhong() { return MaPhong; }
    public void setMaPhong(String maPhong) { this.MaPhong = maPhong; }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { this.MaNV = maNV; }

    public Date getNgayBao() { return NgayBao; }
    public void setNgayBao(Date ngayBao) { this.NgayBao = ngayBao; }

    public String getTrangThai() { return TrangThai; }
    public void setTrangThai(String trangThai) { this.TrangThai = trangThai; }

    public String getKetQua() { return KetQua; }
    public void setKetQua(String ketQua) { this.KetQua = ketQua; }

    public BigDecimal getChiPhiDenBu() { return ChiPhiDenBu; }
    public void setChiPhiDenBu(BigDecimal chiPhiDenBu) { this.ChiPhiDenBu = chiPhiDenBu; }
}
