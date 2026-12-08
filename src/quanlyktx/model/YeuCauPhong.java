package quanlyktx.model;

import java.util.Date;

public class YeuCauPhong {

         String MaYC;
         String MaHD;
         String MaPhongMoi;
         String LoaiYeuCau;
         Date NgayGui;
         String LyDo;
         String KetQuaXuLy;

     public YeuCauPhong() {
     }
    public YeuCauPhong(String MaYC, String MaHD, String MaPhongMoi,
                       String LoaiYeuCau, Date NgayGui, String LyDo, String KetQuaXuLy) {
        this.MaYC = MaYC;
        this.MaHD = MaHD;
        this.MaPhongMoi = MaPhongMoi;
        this.LoaiYeuCau = LoaiYeuCau;
        this.NgayGui = NgayGui;
        this.LyDo = LyDo;
        this.KetQuaXuLy = KetQuaXuLy;
    }

    public String getMaYC() {
        return MaYC;
    }

    public void setMaYC(String MaYC) {
        this.MaYC = MaYC;
    }
    public String getMaHD() {
         return MaHD;
    }
    public void setMaHD(String MaHD) {
        this.MaHD = MaHD;
    }

        public String getMaPhongMoi() {
            return MaPhongMoi;
        }

        public void setMaPhongMoi(String MaPhongMoi) {
            this.MaPhongMoi = MaPhongMoi;
        }

        public String getLoaiYeuCau() {
            return LoaiYeuCau;
        }

        public void setLoaiYeuCau(String LoaiYeuCau) {
            this.LoaiYeuCau = LoaiYeuCau;
        }

        public Date getNgayGui() {
            return NgayGui;
        }

        public void setNgayGui(Date NgayGui) {
            this.NgayGui = NgayGui;
        }

        public String getLyDo() {
            return LyDo;
        }

        public void setLyDo(String lyDo) {
            this.LyDo = lyDo;
        }

        public String getKetQuaXuLy() {
            return KetQuaXuLy;
        }

        public void setKetQuaXuLy(String ketQuaXuLy) {
            this.KetQuaXuLy = ketQuaXuLy;}
}