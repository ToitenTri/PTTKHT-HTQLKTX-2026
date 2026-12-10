package quanlyktx.model;

public class Phong {
    private String MaPhong;
    private String MaKhu;
    private String TenPhong;
    private String TinhTrangPhong;
    private String MaLoaiPhong;
    private int Tang;
    private int DonGiaThang;

    /** Lấy từ JOIN, không lưu trong bảng phong. */
    private String tenKhu;
    private String gioiTinhKhu;
    private String tenLoaiPhong;
    private int sucChua;
    private double donGiaPhong;
    private int soDangO;

    public Phong() {
    }

    public Phong(String maPhong, String maKhu, String maLoaiPhong,
                 String tenPhong, String tinhTrangPhong, int tang) {
        this.MaPhong = maPhong;
        this.MaKhu = maKhu;
        this.MaLoaiPhong = maLoaiPhong;
        this.TenPhong = tenPhong;
        this.TinhTrangPhong = tinhTrangPhong;
        this.Tang = tang;
    }

    public String getMaPhong() { return MaPhong; }
    public void setMaPhong(String maPhong) { this.MaPhong = maPhong; }

    public String getMaKhu() { return MaKhu; }
    public void setMaKhu(String maKhu) { this.MaKhu = maKhu; }

    public String getTenPhong() { return TenPhong; }
    public void setTenPhong(String tenPhong) { this.TenPhong = tenPhong; }

    public String getTinhTrangPhong() { return TinhTrangPhong; }
    public void setTinhTrangPhong(String tinhTrangPhong) { this.TinhTrangPhong = tinhTrangPhong; }

    public String getMaLoaiPhong() { return MaLoaiPhong; }
    public void setMaLoaiPhong(String maLoaiPhong) { this.MaLoaiPhong = maLoaiPhong; }

    public int getTang() { return Tang; }
    public void setTang(int tang) { this.Tang = tang; }

    public int getDonGiaThang() { return DonGiaThang; }
    public void setDonGiaThang(int donGiaThang) { this.DonGiaThang = donGiaThang; }

    public String getTenKhu() { return tenKhu; }
    public void setTenKhu(String tenKhu) { this.tenKhu = tenKhu; }

    public String getGioiTinhKhu() { return gioiTinhKhu; }
    public void setGioiTinhKhu(String gioiTinhKhu) { this.gioiTinhKhu = gioiTinhKhu; }

    public String getTenLoaiPhong() { return tenLoaiPhong; }
    public void setTenLoaiPhong(String tenLoaiPhong) { this.tenLoaiPhong = tenLoaiPhong; }

    public int getSucChua() { return sucChua; }
    public void setSucChua(int sucChua) { this.sucChua = sucChua; }

    public double getDonGiaPhong() { return donGiaPhong; }
    public void setDonGiaPhong(double donGiaPhong) { this.donGiaPhong = donGiaPhong; }

    public int getSoDangO() { return soDangO; }
    public void setSoDangO(int soDangO) { this.soDangO = soDangO; }

    public int getSoGiuongTrong() {
        return Math.max(0, sucChua - soDangO);
    }

    public String getTinhTrangHienThi() {
        if ("Đang sửa chữa".equals(TinhTrangPhong) || "Ngừng sử dụng".equals(TinhTrangPhong)) {
            return TinhTrangPhong;
        }
        if (sucChua > 0 && soDangO >= sucChua) return "Đầy";
        if (sucChua > 0 && soDangO * 4 >= sucChua * 3) return "Gần đầy";
        return "Còn chỗ";
    }

    @Override
    public String toString() {
        return MaPhong + " (" + soDangO + "/" + sucChua + " - " + tenLoaiPhong + ")";
    }
}
