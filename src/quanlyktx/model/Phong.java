/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package quanlyktx.model;

/**
 *
 * @author luong
 */
public class Phong {
    String MaPhong;
    String MaKhu;
    String TenPhong;
    String TinhTrangPhong;
    String MaLoaiPhong;
    int Tang;
    int DonGiaThang;
    public Phong() {
    }

    public Phong(String MaPhong, String MaKhu,String TenPhong, String TinhTrangPhong, String MaLoaiPhong, int Tang, int DonGiaThang) {
        this.MaPhong = MaPhong;
        this.MaKhu = MaKhu;
        this.TenPhong = TenPhong;
        this.TinhTrangPhong = TinhTrangPhong;
        this.MaLoaiPhong = MaLoaiPhong;
        this.Tang = Tang;
        this.DonGiaThang = DonGiaThang;
    }

    public String getMaPhong() {
        return MaPhong;
    }

    public void setMaPhong(String MaPhong) {
        this.MaPhong = MaPhong;
    }

    public String getMaKhu() {
        return MaKhu;
    }

    public void setMaDay(String MaDay) {
        this.MaKhu = MaKhu;
    }

    public String getTenPhong() {
        return TenPhong;
    }

    public void setTenPhong(int ToiThieu) {
        this.TenPhong = TenPhong;
    }

    public int getTang() {
        return Tang;
    }

    public void setToiDa(int Tang) {
        this.Tang = Tang;
    }

    public String getTinhTrangPhong() {
        return TinhTrangPhong;
    }

    public void setTinhTrang(String TinhTrangPhong) {
        this.TinhTrangPhong = TinhTrangPhong;
    }

    public String getMaLoaiPhong() {
        return MaLoaiPhong;
    }

    public void setMaLoaiPhong(String MaLoaiPhong) {
        this.MaLoaiPhong = MaLoaiPhong;
    }

    public int getDonGiaThang() {
        return DonGiaThang;
    }

    public void setDonGiaThang(int DonGiaThang) {
        this.DonGiaThang = DonGiaThang;
    }
}
