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
public class NhanVien {
    String MaNV;
    String Ten;
    String SDT;
    String Email;
    String ChucVu;

    public NhanVien() {
    }

    public NhanVien(String MaNV, String Ten, String SDT,String Email, String ChucVu ) {
        this.MaNV = MaNV;
        this.Ten = Ten;
        this.SDT = SDT;
        this.Email = Email;
        this.ChucVu = ChucVu;
    }

    public String getMaNV() {
        return MaNV;
    }

    public void setMaNV(String MaNV) {
        this.MaNV = MaNV;
    }

    public String getTen() {
        return Ten;
    }

    public void setTen(String Ten) {
        this.Ten = Ten;
    }

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String SDT) {
        this.SDT = SDT;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getChucVu() { return ChucVu;}

    public void setChucVu(String ChucVu) {this.ChucVu = ChucVu;}
}
