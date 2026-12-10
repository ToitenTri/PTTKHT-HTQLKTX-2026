package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.SinhVien;
import quanlyktx.util.dinhdang;
import java.sql.*;
import java.util.ArrayList;

public class daosinhvien {

    public ArrayList<SinhVien> timKiem(String tuKhoa, String khoa, String lop, String trangThai) throws SQLException {
        ArrayList<SinhVien> ds = new ArrayList<>();
        String sql = "SELECT sv.*, " +
                "CASE " +
                "WHEN EXISTS (SELECT 1 FROM HopDong hd WHERE hd.masv = sv.masv AND hd.trangthai = 'Hiệu lực') THEN 'Đang ở' " +
                "WHEN EXISTS (SELECT 1 FROM HopDong hd WHERE hd.masv = sv.masv) THEN 'Đã trả' " +
                "ELSE 'Chưa ở' END AS trangthainoitru " +
                "FROM SinhVien sv " +
                "WHERE (sv.masv LIKE ? OR CONCAT(sv.hodem, ' ', sv.ten) LIKE ?) " +
                "AND (? = 'Tất cả' OR sv.khoa = ?) " +
                "AND (? = 'Tất cả' OR sv.lop = ?) " +
                "ORDER BY sv.ten, sv.hodem";
        String key = "%" + (tuKhoa == null ? "" : tuKhoa.trim()) + "%";
        String locKhoa = (khoa == null || khoa.isBlank()) ? "Tất cả" : khoa;
        String locLop = (lop == null || lop.isBlank()) ? "Tất cả" : lop;

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, locKhoa);
            ps.setString(4, locKhoa);
            ps.setString(5, locLop);
            ps.setString(6, locLop);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SinhVien sv = mapRow(rs);
                    String tt = dinhdang.chuan(rs.getString("trangthainoitru"));
                    sv.setTrangThaiNoiTru(tt);
                    if (trangThai == null || trangThai.equals("Tất cả") || trangThai.equals(tt)) {
                        ds.add(sv);
                    }
                }
            }
        }
        return ds;
    }

    public SinhVien timTheoMa(String maSV) throws SQLException {
        String sql = "SELECT * FROM sinhvien WHERE masv = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public boolean them(SinhVien sv) throws SQLException {
        String sql = """
                    INSERT INTO sinhvien (masv, hodem, ten, ngaysinh,
                    gioitinh, cccd,
                        sodienthoai, email, lop, khoa, diachi,
                        doituonguutien, tylemiengiam)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getMaSV());
            ps.setString(2, sv.getHoDem());
            ps.setString(3, sv.getTen());
            ps.setDate(4, dinhdang.sql(sv.getNgaySinh()));
            ps.setString(5, sv.getGioiTinh());
            ps.setString(6, sv.getCccd());
            ps.setString(7, sv.getSoDienThoai());
            ps.setString(8, sv.getEmail());
            ps.setString(9, sv.getLop());
            ps.setString(10, sv.getKhoa());
            ps.setString(11, sv.getDiaChi());
            ps.setString(12, sv.getDoiTuongUuTien());
            ps.setBigDecimal(13, sv.getTyLeMienGiam());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sua(SinhVien sv) throws SQLException {
        String sql = """
                    UPDATE sinhvien
                    SET hodem = ?, ten = ?, ngaysinh = ?, gioitinh = ?, cccd = ?,
                        sodienthoai = ?, email = ?, lop = ?, khoa = ?, diachi = ?,
                        doituonguutien = ?, tylemiengiam = ?
                    WHERE masv = ?
                    """;
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getHoDem());
            ps.setString(2, sv.getTen());
            ps.setDate(3, dinhdang.sql(sv.getNgaySinh()));
            ps.setString(4, sv.getGioiTinh());
            ps.setString(5, sv.getCccd());
            ps.setString(6, sv.getSoDienThoai());
            ps.setString(7, sv.getEmail());
            ps.setString(8, sv.getLop());
            ps.setString(9, sv.getKhoa());
            ps.setString(10, sv.getDiaChi());
            ps.setString(11, sv.getDoiTuongUuTien());
            ps.setBigDecimal(12, sv.getTyLeMienGiam());
            ps.setString(13, sv.getMaSV());
            return ps.executeUpdate() > 0;
        }
    }

    // Mục 3.3 báo cáo: không cho xóa sinh viên đã phát sinh giaodịch
    public boolean daCoGiaoDich(String maSV) throws SQLException
    {
        String sql = """
                    SELECT (SELECT COUNT(*) FROM hopdong WHERE masv =
                    ?)
                         + (SELECT COUNT(*) FROM dangky WHERE masv =
                         ?)
                         + (SELECT COUNT(*) FROM vipham WHERE masv =
                         ?)
                    """;
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ps.setString(2, maSV);
            ps.setString(3, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public boolean xoa(String maSV) throws SQLException {
        String sql = "DELETE FROM sinhvien WHERE masv = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            return ps.executeUpdate() > 0;
        }
    }

    public ArrayList<String> layDanhSachKhoa() throws
            SQLException {
        ArrayList<String> ds = new ArrayList<>();
        String sql = "SELECT DISTINCT khoa FROM sinhvien WHERE khoa IS NOT NULL ORDER BY khoa";
        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) ds.add(rs.getString("khoa"));
        }
        return ds;
    }

    public ArrayList<String> layDanhSachLop() throws SQLException {
        ArrayList<String> ds = new ArrayList<>();
        String sql = "SELECT DISTINCT lop FROM SinhVien WHERE lop IS NOT NULL ORDER BY lop";
        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) ds.add(rs.getString("lop"));
        }
        return ds;
    }

    private SinhVien mapRow(ResultSet rs) throws SQLException {
        return new SinhVien(
                rs.getString("masv"),
                rs.getString("hodem"),
                rs.getString("ten"),
                rs.getDate("ngaysinh"),
                rs.getString("gioitinh"),
                rs.getString("cccd"),
                rs.getString("sodienthoai"),
                rs.getString("email"),
                rs.getString("lop"),
                rs.getString("khoa"),
                rs.getString("diachi"),
                rs.getString("doituonguutien"),
                rs.getBigDecimal("tylemiengiam")
        );
    }
}