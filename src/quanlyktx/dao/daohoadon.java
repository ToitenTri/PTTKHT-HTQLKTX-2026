package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.HoaDon;
import quanlyktx.util.capma;
import quanlyktx.util.dinhdang;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class daohoadon {
    private static final String COT = "SELECT hd.*, h.masv, CONCAT(s.hodem, ' ', s.ten) hoten, h.maphong " +
            "FROM HaoDon hd JOIN HopDong h ON hd.mahd = h.mahd JOIN SinhVien s ON h.masv = s.masv ";

    public ArrayList<HoaDon> timKiem(String tuKhoa, String ky, String trangThai) throws SQLException {
        String sql = COT + " WHERE (hd.mahoadon LIKE ? OR h.masv LIKE ? OR CONCAT(s.hodem, ' ', s.ten) LIKE ? OR h.maphong LIKE ?) " +
                "AND (? = 'Tất cả' OR hd.kyhoadon = ?) ORDER BY hd.ngaylap DESC";
        String key = "%" + (tuKhoa == null ? "" : tuKhoa.trim()) + "%";
        String locKy = (ky == null || ky.isBlank()) ? "Tất cả" : ky;
        ArrayList<HoaDon> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ps.setString(4, key);
            ps.setString(5, locKy);
            ps.setString(6, locKy);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HoaDon hd = map(rs);
                    if (trangThai == null || trangThai.equals("Tất cả") || trangThai.equals(hd.getTrangThaiThanhToan())) {
                        ds.add(hd);
                    }
                }
            }
        }
        return ds;
    }

    public ArrayList<HoaDon> theoSV(String maSV) throws SQLException {
        ArrayList<HoaDon> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(COT + " WHERE h.masv = ? ORDER BY hd.ngaylap DESC")) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public ArrayList<String> danhSachKy() throws SQLException {
        ArrayList<String> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT DISTINCT kyhoadon FROM HaoDon ORDER BY kyhoadon")) {
            while (rs.next()) ds.add(rs.getString(1));
        }
        return ds;
    }

    public boolean trungKy(Connection conn, String maHD, String ky) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM HaoDon WHERE mahd=? AND kyhoadon=?")) {
            ps.setString(1, maHD);
            ps.setString(2, ky);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public boolean trungChiSo(Connection conn, String maHD, String maChiSo) throws SQLException {
        if (maChiSo == null || maChiSo.isBlank()) return false;
        try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM HaoDon WHERE mahd=? AND machiso=?")) {
            ps.setString(1, maHD);
            ps.setString(2, maChiSo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public void them(Connection conn, HoaDon hd) throws SQLException {
        if (hd.getMaHoaDon() == null || hd.getMaHoaDon().isBlank()) {
            hd.setMaHoaDon(capma.tiep(conn, "HaoDon", "mahoadon", "HDon", 3));
        }
        String sql = "INSERT INTO HaoDon (mahoadon, mahd, machiso, manvlap, kyhoadon, ngaylap, hannop, tienphong, tiendien, tiennuoc, tiendenbu, trangthaithanhtoan) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'Chưa thanh toán')";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hd.getMaHoaDon());
            ps.setString(2, hd.getMaHD());
            ps.setString(3, hd.getMaChiSo());
            ps.setString(4, hd.getMaNVLap());
            ps.setString(5, hd.getKyHoaDon());
            ps.setDate(6, dinhdang.sql(hd.getNgayLap()));
            ps.setDate(7, dinhdang.sql(hd.getHanNop()));
            ps.setBigDecimal(8, hd.getTienPhong());
            ps.setBigDecimal(9, hd.getTienDien());
            ps.setBigDecimal(10, hd.getTienNuoc());
            ps.setBigDecimal(11, hd.getTienDenBu());
            ps.executeUpdate();
        }
    }

    public boolean xacNhan(String maHoaDon, String hinhThuc, String maNV) throws SQLException {
        String sql = "UPDATE HaoDon SET trangthaithanhtoan='Đã thanh toán', hinhthucthanhtoan=?, ngaythanhtoan=?, manvthu=? " +
                "WHERE mahoadon=? AND REPLACE(trangthaithanhtoan, '\\n', ' ') LIKE 'Chưa thanh%'";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hinhThuc);
            ps.setDate(2, Date.valueOf(LocalDate.now()));
            ps.setString(3, maNV);
            ps.setString(4, maHoaDon);
            return ps.executeUpdate() > 0;
        }
    }

    private HoaDon map(ResultSet rs) throws SQLException {
        HoaDon hd = new HoaDon();
        hd.setMaHoaDon(rs.getString("mahoadon"));
        hd.setMaHD(rs.getString("mahd"));
        hd.setMaChiSo(rs.getString("machiso"));
        hd.setMaNVLap(rs.getString("manvlap"));
        hd.setMaNVThu(rs.getString("manvthu"));
        hd.setKyHoaDon(rs.getString("kyhoadon"));
        Date lap = rs.getDate("ngaylap");
        Date han = rs.getDate("hannop");
        Date tt = rs.getDate("ngaythanhtoan");
        hd.setNgayLap(lap == null ? null : lap.toLocalDate());
        hd.setHanNop(han == null ? null : han.toLocalDate());
        hd.setNgayThanhToan(tt == null ? null : tt.toLocalDate());
        hd.setTienPhong(rs.getDouble("tienphong"));
        hd.setTienDien(rs.getDouble("tiendien"));
        hd.setTienNuoc(rs.getDouble("tiennuoc"));
        hd.setTienDenBu(rs.getDouble("tiendenbu"));
        String trang = dinhdang.chuan(rs.getString("trangthaithanhtoan"));
        if (trang.startsWith("Chưa") && hd.getHanNop() != null && dinhdang.local(hd.getHanNop()).isBefore(LocalDate.now())) {
            trang = "Quá hạn";
        }
        hd.setTrangThaiThanhToan(trang);
        hd.setHinhThucThanhToan(rs.getString("hinhthucthanhtoan"));
        hd.setMaSV(rs.getString("masv"));
        hd.setHoTenSV(rs.getString("hoten"));
        hd.setMaPhong(rs.getString("maphong"));
        return hd;
    }
}
