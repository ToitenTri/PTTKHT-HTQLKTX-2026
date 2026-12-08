package quanlyktx.model;
import java.util.Date;
public class DangKy {
    String MaDK;
    String MSSV;
    String MaLoaiPhong;
    Date NgayNop;
    String HocKy;
    String NamHoc;
    String TrangThaiDuyet;
    String LyDo;

    public DangKy() {
    }

    public DangKy(String MaDK, String MSSV, String MaLoaiPhong, Date NgayNop,
                  String HocKy, String NamHoc, String TrangThaiDuyet, String LyDo) {
        this.MaDK = MaDK;
        this.MSSV = MSSV;
        this.MaLoaiPhong = MaLoaiPhong;
        this.NgayNop = NgayNop;
        this.HocKy = HocKy;
        this.NamHoc = NamHoc;
        this.TrangThaiDuyet = TrangThaiDuyet;
        this.LyDo = LyDo;
    }

    public String getMaDK() {
        return MaDK;
    }

    public void setMaDK(String maDK) {
        this.MaDK = maDK;
    }

    public String getMaSV() {
        return MSSV;
    }

    public void setMaSV(String maSV) {
        this.MSSV = maSV;
    }

    public String getMaLoaiPhong() {
        return MaLoaiPhong;
    }

    public void setMaLoaiPhong(String maLoaiPhong) {
        this.MaLoaiPhong = maLoaiPhong;
    }

    public Date getNgayNop() {
        return NgayNop;
    }

    public void setNgayNop(Date ngayNop) {
        this.NgayNop = ngayNop;
    }

    public String getHocKy() {
        return HocKy;
    }

    public void setHocKy(String hocKy) {
        this.HocKy = hocKy;
    }

    public String getNamHoc() {
        return NamHoc;
    }

    public void setNamHoc(String namHoc) {
        this.NamHoc = namHoc;
    }

    public String getTrangThaiDuyet() {
        return TrangThaiDuyet;
    }

    public void setTrangThaiDuyet(String trangThaiDuyet) {
        this.TrangThaiDuyet = trangThaiDuyet;
    }

    public String getLyDo() {
        return LyDo;
    }

    public void setLyDo(String lyDo) {
        this.LyDo = lyDo;
    }
}