package quanlyktx.model;

public class TaiKhoan {
    /*
     * To change this license header, choose License Headers in Project Properties.
     * To change this template file, choose Tools | Templates
     * and open the template in the editor.
     */


    /**
     *
     * @author luong
     */
        String MSSV;
        String TenTK;
        String MatKhau;
        String Email;
        String VaiTro;

        public TaiKhoan() {
        }

        public TaiKhoan(String MSSV, String TenTK, String MatKhau, String Email, int ID_role) {
            this.MSSV = MSSV;
            this.TenTK = TenTK;
            this.MatKhau = MatKhau;
            this.Email = Email;
            this.VaiTro = VaiTro;
        }

        public String getMSSV() { return MSSV;}

    public void setMSSV(String MSSV) { this.MSSV = MSSV; }

        public String getTenTK() {
            return TenTK;
        }

        public void setTenTK(String TenTK) {
            this.TenTK = TenTK;
        }

        public String getMatKhau() {
            return MatKhau;
        }

        public void setMatKhau(String MatKhau) {
            this.MatKhau = MatKhau;
        }

        public String getEmail() {
            return Email;
        }

        public void setEmail(String Email) {
            this.Email = Email;
        }

        public String getID_role() {
            return VaiTro;
        }

        public void setID_role(String VaiTro) {
            this.VaiTro = VaiTro;
        }

    }
