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

    public YeuCauSuaChua(String MaYeuCau, String MaSV, String MaPhong, String MaNV,
                         Date NgayBao, String TrangThai, String KetQua, BigDecimal ChiPhiDenBu) {
        this.MaYeuCau = MaYeuCau;
        this.MaSV = MaSV;
        this.MaPhong = MaPhong;
        this.MaNV = MaNV;
        this.NgayBao = NgayBao;
        this.TrangThai = TrangThai;
        this.KetQua = KetQua;
        this.ChiPhiDenBu = ChiPhiDenBu;
    }

    public String getMaYeuCau() {
        return MaYeuCau;
    }

    public void setMaYeuCau(String MaYeuCau) {
        this.MaYeuCau = MaYeuCau;
    }

    public String getMaSV() {
        return MaSV;
    }

    public void setMaSV(String maSV) {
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

    public Date getNgayBao() {
        return NgayBao;
    }

    public void setNgayBao(Date NgayBao) {
        this.NgayBao = NgayBao;
    }

    public String getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(String TrangThai) {
        this.TrangThai = TrangThai;
    }

    public String getKetQua() {
        return KetQua;
    }

    public void setKetQua(String KetQua) {
        this.KetQua = KetQua;
    }

    public BigDecimal getChiPhiDenBu() {
        return ChiPhiDenBu;
    }

    public void setChiPhiDenBu(BigDecimal ChiPhiDenBu) {
        this.ChiPhiDenBu = ChiPhiDenBu;
    }
}
