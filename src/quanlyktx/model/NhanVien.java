package quanlyktx.model;

public class NhanVien {
    private String MaNV;
    private String Ten;
    private String SDT;
    private String Email;
    private String ChucVu;

    public NhanVien() {
    }

    public NhanVien(String maNV, String ten, String sdt, String email, String chucVu) {
        this.MaNV = maNV;
        this.Ten = ten;
        this.SDT = sdt;
        this.Email = email;
        this.ChucVu = chucVu;
    }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { this.MaNV = maNV; }

    public String getTen() { return Ten; }
    public void setTen(String ten) { this.Ten = ten; }

    public String getSDT() { return SDT; }
    public void setSDT(String sdt) { this.SDT = sdt; }

    public String getEmail() { return Email; }
    public void setEmail(String email) { this.Email = email; }

    public String getChucVu() { return ChucVu; }
    public void setChucVu(String chucVu) { this.ChucVu = chucVu; }
}
