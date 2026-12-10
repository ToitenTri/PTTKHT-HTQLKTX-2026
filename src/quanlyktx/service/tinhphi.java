package quanlyktx.service;

import quanlyktx.config.DBconnection;
import quanlyktx.config.Session;
import quanlyktx.dao.daochiso;
import quanlyktx.dao.daohoadon;
import quanlyktx.dao.daohopdong;
import quanlyktx.dao.daoloaiphong;
import quanlyktx.dao.daophong;
import quanlyktx.model.ChiSoDienNuoc;
import quanlyktx.model.HoaDon;
import quanlyktx.model.HopDong;
import quanlyktx.model.LoaiPhong;
import quanlyktx.model.Phong;
import quanlyktx.util.dinhdang;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

/** P-Spec 3.2: định mức điện nước và tiền phòng theo miễn giảm. */
public class tinhphi {
    private final daochiso csDao = new daochiso();
    private final daohoadon hdDao = new daohoadon();
    private final daohopdong hopDao = new daohopdong();
    private final daophong phongDao = new daophong();
    private final daoloaiphong loaiDao = new daoloaiphong();

    public static class Chia {
        public int soSV;
        public double dienTieuThu;
        public double nuocTieuThu;
        public double dienVuot;
        public double nuocVuot;
        public double tienDienPhong;
        public double tienNuocPhong;
        public double tienDienSV;
        public double tienNuocSV;
    }

    public void ghiChiSo(ChiSoDienNuoc cs) throws SQLException {
        if (cs.getMaPhong() == null || cs.getMaPhong().isBlank()) throw new IllegalStateException("Chọn phòng.");
        if (cs.getThang() < 1 || cs.getThang() > 12) throw new IllegalStateException("Tháng phải từ 1 đến 12.");
        if (cs.getNam() < 2000 || cs.getNam() > 2100) throw new IllegalStateException("Năm không hợp lệ.");
        if (nhoHon(cs.getChiSoDienMoi(), cs.getChiSoDienCu()) || nhoHon(cs.getChiSoNuocMoi(), cs.getChiSoNuocCu())) {
            throw new IllegalStateException("Chỉ số mới phải lớn hơn hoặc bằng chỉ số cũ.");
        }
        if (csDao.daCoKy(cs.getMaPhong(), cs.getThang(), cs.getNam())) {
            throw new IllegalStateException("Phòng đã có chỉ số tháng " + cs.getThang() + "/" + cs.getNam() + ".");
        }
        if (cs.getMaNV() == null || cs.getMaNV().isBlank()) cs.setMaNV(xetduyet.maNhanVien());
        if (cs.getNgayChot() == null) cs.setNgayChot(LocalDate.now());
        if (cs.getNgayApDung() == null) cs.setNgayApDung(LocalDate.of(cs.getNam(), cs.getThang(), 1));
        csDao.them(cs);
    }

    public Chia xemTruoc(String maPhong, String maChiSo) throws SQLException {
        try (Connection conn = DBconnection.getConnection()) {
            ArrayList<HopDong> ds = hopDao.hieuLucTheoPhong(conn, maPhong);
            ChiSoDienNuoc cs = (maChiSo == null || maChiSo.isBlank()) ? null : csDao.timTheoMa(conn, maChiSo);
            return chia(maPhong, cs, ds.size());
        }
    }

    public int lapTheoPhong(String maPhong, String ky, String maChiSo, int soThang, double tienDenBu, LocalDate hanNop) throws SQLException {
        if (ky == null || ky.isBlank()) throw new IllegalStateException("Nhập kỳ hóa đơn, ví dụ 11/2026.");
        if (soThang < 0) throw new IllegalStateException("Số tháng không hợp lệ.");
        if (tienDenBu < 0) throw new IllegalStateException("Tiền đền bù không được âm.");
        if (hanNop == null) throw new IllegalStateException("Nhập hạn nộp.");
        boolean coChiSo = maChiSo != null && !maChiSo.isBlank();
        if (soThang == 0 && !coChiSo) throw new IllegalStateException("Chọn chỉ số điện nước hoặc số tháng tiền phòng.");
        String maNV = Session.getMaNV() == null ? "NV04" : Session.getMaNV();

        try (Connection conn = DBconnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                ArrayList<HopDong> ds = hopDao.hieuLucTheoPhong(conn, maPhong);
                if (ds.isEmpty()) {
                    throw new IllegalStateException("Phòng không có hợp đồng hiệu lực, không lập hóa đơn.");
                }
                ChiSoDienNuoc cs = null;
                if (coChiSo) {
                    cs = csDao.timTheoMa(conn, maChiSo);
                    if (cs == null) throw new IllegalStateException("Không tìm thấy chỉ số.");
                    if (!maPhong.equals(cs.getMaPhong())) throw new IllegalStateException("Chỉ số không thuộc phòng đã chọn.");
                }
                Chia c = chia(maPhong, cs, ds.size());
                int n = 0;
                for (HopDong hd : ds) {
                    if (hdDao.trungKy(conn, hd.getMaHD(), ky.trim())) {
                        throw new IllegalStateException("Hợp đồng " + hd.getMaHD() + " đã có hóa đơn kỳ " + ky + ".");
                    }
                    if (cs != null && hdDao.trungChiSo(conn, hd.getMaHD(), cs.getMaChiSo())) {
                        throw new IllegalStateException("Hợp đồng " + hd.getMaHD() + " đã có hóa đơn cho chỉ số " + cs.getMaChiSo() + ".");
                    }
                    double tp = Math.round(dinhdang.so(hd.getDonGiaApDung()) * soThang * (1 - dinhdang.so(hd.getTyLeMienGiamApDung()) / 100.0));
                    HoaDon bill = new HoaDon();
                    bill.setMaHD(hd.getMaHD());
                    bill.setMaChiSo(cs == null ? null : cs.getMaChiSo());
                    bill.setMaNVLap(maNV);
                    bill.setKyHoaDon(ky.trim());
                    bill.setNgayLap(LocalDate.now());
                    bill.setHanNop(hanNop);
                    bill.setTienPhong(tp);
                    bill.setTienDien(c.tienDienSV);
                    bill.setTienNuoc(c.tienNuocSV);
                    bill.setTienDenBu(Math.round(tienDenBu));
                    hdDao.them(conn, bill);
                    n++;
                }
                conn.commit();
                return n;
            } catch (RuntimeException | SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    private Chia chia(String maPhong, ChiSoDienNuoc cs, int soSV) throws SQLException {
        Chia c = new Chia();
        c.soSV = soSV;
        if (cs == null) return c;
        if (soSV <= 0) throw new IllegalStateException("Phòng không có sinh viên đang ở, không tính được điện nước.");
        if (nhoHon(cs.getChiSoDienMoi(), cs.getChiSoDienCu()) || nhoHon(cs.getChiSoNuocMoi(), cs.getChiSoNuocCu())) {
            throw new IllegalStateException("Chỉ số mới nhỏ hơn chỉ số cũ.");
        }
        Phong p = phongDao.timTheoMa(maPhong);
        LoaiPhong lp = p == null ? null : loaiDao.timTheoMa(p.getMaLoaiPhong());
        double dmDien = lp == null ? 0 : dinhdang.so(lp.getDinhMucDien());
        double dmNuoc = lp == null ? 0 : dinhdang.so(lp.getDinhMucNuoc());
        c.dienTieuThu = cs.getDienTieuThu();
        c.nuocTieuThu = cs.getNuocTieuThu();
        c.dienVuot = Math.max(0, c.dienTieuThu - soSV * dmDien);
        c.nuocVuot = Math.max(0, c.nuocTieuThu - soSV * dmNuoc);
        c.tienDienPhong = c.dienVuot * dinhdang.so(cs.getDonGiaDien());
        c.tienNuocPhong = c.nuocVuot * dinhdang.so(cs.getDonGiaNuoc());
        c.tienDienSV = Math.round(c.tienDienPhong / soSV);
        c.tienNuocSV = Math.round(c.tienNuocPhong / soSV);
        return c;
    }

    private static boolean nhoHon(BigDecimal a, BigDecimal b) {
        if (a == null || b == null) return false;
        return a.compareTo(b) < 0;
    }
}
