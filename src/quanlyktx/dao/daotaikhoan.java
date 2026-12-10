package quanlyktx.dao;
import java.sql.*;

import quanlyktx.config.DBconnection;
import quanlyktx.model.TaiKhoan;

public class daotaikhoan {
    public TaiKhoan dangnhap(String tenDangNhap, String matKhau, String vaiTro) throws SQLException {
        String sql = "SELECT * FROM TaiKhoan WHERE vaitro = ? AND tendangnhap = ? AND matkhau = ? AND trangthai LIKE 'Hoạt%'";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, vaiTro);
            ps.setString(2, tenDangNhap.trim());
            ps.setString(3, matKhau);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TaiKhoan(
                            rs.getString("tendangnhap"),
                            rs.getString("matkhau"),
                            rs.getString("vaitro"),
                            rs.getString("manv"),
                            rs.getString("masv"),
                            rs.getString("trangthai"));
                }
            }
        }
        return null;
    }

    public String tenht(TaiKhoan tk) throws SQLException {
        if (tk == null) return "";
        String sql;
        String ma;
        if (tk.getMaNV() != null) {
            sql = "select hoten as tenht from NhanVien where manv = ?";
            ma = tk.getMaNV();
        } else {
            sql = "select concat (hodem, ' ', ten) as tenht from SinhVien where masv = ?";
            ma = tk.getMaSV();
        }
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ma);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("tenht");
            }
        }
        return tk.getTenDangNhap();
    }
}

