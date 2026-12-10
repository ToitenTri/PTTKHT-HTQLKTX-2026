package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.HopDong;
import quanlyktx.util.capma;
import quanlyktx.util.dinhdang;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class daohopdong {
    private static final String COT = "SELECT h.*, CONCAT(s.hodem, ' ', s.ten) hoten, p.tenphong " +
            "FROM HopDong h JOIN SinhVien s ON h.masv = s.masv JOIN Phong p ON h.maphong = p.maphong ";

    public ArrayList<HopDong> timKiem(String tuKhoa, String trangThai) throws SQLException {
        String sql = COT + " WHERE (h.mahd LIKE ? OR h.masv LIKE ? OR h.maphong LIKE ? OR CONCAT(s.hodem, ' ', s.ten) LIKE ?) " +
                "ORDER BY h.ngayketthuc";
        String key = "%" + (tuKhoa == null ? "" : tuKhoa.trim()) + "%";
        ArrayList<HopDong> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ps.setString(4, key);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HopDong hd = map(rs);
                    if (trangThai == null || trangThai.equals("Tất cả") || trangThai.equals(hd.getTrangThai())) {
                        ds.add(hd);
                    }
                }
            }
        }
        return ds;
    }

    public ArrayList<HopDong> theoSV(String maSV) throws SQLException {
        ArrayList<HopDong> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(COT + " WHERE h.masv = ? ORDER BY h.ngaylap DESC")) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public ArrayList<HopDong> sapHetHan(int soNgay) throws SQLException {
        String sql = COT + " WHERE h.trangthai = 'Hiệu lực' AND h.ngayketthuc >= CURDATE() AND h.ngayketthuc <= DATE_ADD(CURDATE(), INTERVAL ? DAY) ORDER BY h.ngayketthuc";
        ArrayList<HopDong> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, soNgay);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public HopDong hieuLuc(Connection conn, String maSV) throws SQLException {
        boolean tuMo = conn == null;
        if (tuMo) conn = DBconnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(COT + " WHERE h.masv = ? AND h.trangthai = 'Hiệu lực'")) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } finally {
            if (tuMo) conn.close();
        }
        return null;
    }

    public ArrayList<HopDong> hieuLucTheoPhong(Connection conn, String maPhong) throws SQLException {
        ArrayList<HopDong> ds = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(COT + " WHERE h.maphong = ? AND h.trangthai = 'Hiệu lực'")) {
            ps.setString(1, maPhong);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public String maMoi(Connection conn) throws SQLException {
        return capma.tiep(conn, "HopDong", "mahd", "HD", 3);
    }

    public void them(Connection conn, HopDong hd) throws SQLException {
        String sql = "INSERT INTO HopDong (mahd, masv, maphong, manv, ngaylap, ngaybatdau, ngayketthuc, tiencoc, dongiaapdung, tylemiengiamapdung, trangthai) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hd.getMaHD());
            ps.setString(2, hd.getMaSV());
            ps.setString(3, hd.getMaPhong());
            ps.setString(4, hd.getMaNV());
            ps.setDate(5, dinhdang.sql(hd.getNgayLap()));
            ps.setDate(6, dinhdang.sql(hd.getNgayBatDau()));
            ps.setDate(7, dinhdang.sql(hd.getNgayKetThuc()));
            ps.setBigDecimal(8, hd.getTienCoc());
            ps.setBigDecimal(9, hd.getDonGiaApDung());
            ps.setBigDecimal(10, hd.getTyLeMienGiamApDung());
            ps.setString(11, hd.getTrangThai());
            ps.executeUpdate();
        }
    }

    public void doiNgayKetThuc(Connection conn, String maHD, LocalDate ngay) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE HopDong SET ngayketthuc=? WHERE mahd=?")) {
            ps.setDate(1, Date.valueOf(ngay));
            ps.setString(2, maHD);
            ps.executeUpdate();
        }
    }

    public void doiPhong(Connection conn, String maHD, String maPhong) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE HopDong SET maphong=? WHERE mahd=?")) {
            ps.setString(1, maPhong);
            ps.setString(2, maHD);
            ps.executeUpdate();
        }
    }

    public void doiTrangThai(Connection conn, String maHD, String trangThai) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE HopDong SET trangthai=? WHERE mahd=?")) {
            ps.setString(1, trangThai);
            ps.setString(2, maHD);
            ps.executeUpdate();
        }
    }

    public double congNo(Connection conn, String maHD) throws SQLException {
        String sql = "SELECT COALESCE(SUM(tienphong + tiendien + tiennuoc + tiendenbu), 0) FROM HaoDon " +
                "WHERE mahd = ? AND REPLACE(trangthaithanhtoan, '\\n', ' ') LIKE 'Chưa thanh%'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maHD);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getDouble(1) : 0;
            }
        }
    }

    public HopDong timTheoMa(Connection conn, String maHD) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(COT + " WHERE h.mahd = ?")) {
            ps.setString(1, maHD);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    private HopDong map(ResultSet rs) throws SQLException {
        HopDong hd = new HopDong();
        hd.setMaHD(rs.getString("mahd"));
        hd.setMaSV(rs.getString("masv"));
        hd.setMaPhong(rs.getString("maphong"));
        hd.setMaNV(rs.getString("manv"));
        hd.setNgayLap(ngay(rs, "ngaylap"));
        hd.setNgayBatDau(ngay(rs, "ngaybatdau"));
        hd.setNgayKetThuc(ngay(rs, "ngayketthuc"));
        hd.setTienCoc(rs.getDouble("tiencoc"));
        hd.setDonGiaApDung(rs.getDouble("dongiaapdung"));
        hd.setTyLeMienGiamApDung(rs.getDouble("tylemiengiamapdung"));
        hd.setTrangThai(dinhdang.chuan(rs.getString("trangthai")));
        hd.setHoTenSV(rs.getString("hoten"));
        hd.setTenPhong(rs.getString("tenphong"));
        return hd;
    }

    private LocalDate ngay(ResultSet rs, String cot) throws SQLException {
        Date d = rs.getDate(cot);
        return d == null ? null : d.toLocalDate();
    }
}
