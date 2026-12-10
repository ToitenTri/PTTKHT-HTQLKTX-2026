package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.Phong;
import quanlyktx.util.dinhdang;

import java.sql.*;
import java.util.ArrayList;

public class daophong {
    private static final String COT = "SELECT p.maphong, p.makhu, p.maloaiphong, p.tenphong, p.tinhtrangphong, p.tang, " +
            "k.tenkhu, k.gioitinhkhu, l.tenloaiphong, l.succhua, l.dongiaphong, " +
            "(SELECT COUNT(*) FROM HopDong h WHERE h.maphong = p.maphong AND h.trangthai = 'Hiệu lực') AS sodango " +
            "FROM Phong p JOIN KhuNha k ON p.makhu = k.makhu JOIN LoaiPhong l ON p.maloaiphong = l.maloaiphong ";

    public ArrayList<Phong> layTatCa() throws SQLException {
        return timKiem("", "Tất cả", 0, "Tất cả", "Tất cả", "Tất cả");
    }

    public ArrayList<Phong> timKiem(String tuKhoa, String maKhu, int tang, String maLoai, String gioiTinh, String tinhTrang) throws SQLException {
        StringBuilder sql = new StringBuilder(COT).append(" WHERE 1=1 ");
        ArrayList<Object> prm = new ArrayList<>();
        if (tuKhoa != null && !tuKhoa.isBlank()) {
            sql.append(" AND (p.maphong LIKE ? OR p.tenphong LIKE ?) ");
            String key = "%" + tuKhoa.trim() + "%";
            prm.add(key);
            prm.add(key);
        }
        if (maKhu != null && !maKhu.isBlank() && !maKhu.equals("Tất cả")) {
            sql.append(" AND p.makhu = ? ");
            prm.add(maKhu);
        }
        if (tang > 0) {
            sql.append(" AND p.tang = ? ");
            prm.add(tang);
        }
        if (maLoai != null && !maLoai.isBlank() && !maLoai.equals("Tất cả")) {
            sql.append(" AND p.maloaiphong = ? ");
            prm.add(maLoai);
        }
        if (gioiTinh != null && !gioiTinh.isBlank() && !gioiTinh.equals("Tất cả")) {
            sql.append(" AND k.gioitinhkhu = ? ");
            prm.add(gioiTinh);
        }
        sql.append(" ORDER BY p.makhu, p.tang, p.maphong ");

        ArrayList<Phong> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < prm.size(); i++) {
                Object o = prm.get(i);
                if (o instanceof Integer n) ps.setInt(i + 1, n);
                else ps.setString(i + 1, o.toString());
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Phong p = map(rs);
                    if (tinhTrang == null || tinhTrang.equals("Tất cả") || tinhTrang.equals(p.getTinhTrangHienThi())
                            || tinhTrang.equals(p.getTinhTrangPhong())) {
                        ds.add(p);
                    }
                }
            }
        }
        return ds;
    }

    public Phong timTheoMa(String maPhong) throws SQLException {
        String sql = COT + " WHERE p.maphong = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public ArrayList<Phong> phongConCho(String gioiTinh) throws SQLException {
        ArrayList<Phong> ds = new ArrayList<>();
        for (Phong p : timKiem("", "Tất cả", 0, "Tất cả", gioiTinh, "Tất cả")) {
            String tt = p.getTinhTrangPhong();
            if ("Đang sửa chữa".equals(tt) || "Ngừng sử dụng".equals(tt)) continue;
            if (p.getSoDangO() < p.getSucChua()) ds.add(p);
        }
        return ds;
    }

    public boolean them(Phong p) throws SQLException {
        String sql = "INSERT INTO Phong (maphong, makhu, maloaiphong, tenphong, tinhtrangphong, tang) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            gan(ps, p);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sua(Phong p) throws SQLException {
        String sql = "UPDATE Phong SET makhu=?, maloaiphong=?, tenphong=?, tinhtrangphong=?, tang=? WHERE maphong=?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getMaKhu());
            ps.setString(2, p.getMaLoaiPhong());
            ps.setString(3, p.getTenPhong());
            ps.setString(4, p.getTinhTrangPhong());
            ps.setInt(5, p.getTang());
            ps.setString(6, p.getMaPhong());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean coGiaoDich(String maPhong) throws SQLException {
        String sql = "SELECT (SELECT COUNT(*) FROM HopDong WHERE maphong=?) + (SELECT COUNT(*) FROM ChiSoDienNuoc WHERE maphong=?) + (SELECT COUNT(*) FROM ViPham WHERE maphong=?)";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            ps.setString(2, maPhong);
            ps.setString(3, maPhong);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public boolean xoa(String maPhong) throws SQLException {
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Phong WHERE maphong=?")) {
            ps.setString(1, maPhong);
            return ps.executeUpdate() > 0;
        }
    }

    public void capNhatTinhTrang(Connection conn, String maPhong) throws SQLException {
        String sql = "SELECT p.tinhtrangphong, l.succhua, " +
                "(SELECT COUNT(*) FROM HopDong h WHERE h.maphong=p.maphong AND h.trangthai='Hiệu lực') sodango " +
                "FROM Phong p JOIN LoaiPhong l ON p.maloaiphong=l.maloaiphong WHERE p.maphong=?";
        String hienTai;
        int suc;
        int dangO;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return;
                hienTai = dinhdang.chuan(rs.getString("tinhtrangphong"));
                suc = rs.getInt("succhua");
                dangO = rs.getInt("sodango");
            }
        }
        if ("Đang sửa chữa".equals(hienTai) || "Ngừng sử dụng".equals(hienTai)) return;
        String moi = dangO >= suc ? "Đầy" : "Còn chỗ";
        if (!moi.equals(hienTai)) {
            try (PreparedStatement ps = conn.prepareStatement("UPDATE Phong SET tinhtrangphong=? WHERE maphong=?")) {
                ps.setString(1, moi);
                ps.setString(2, maPhong);
                ps.executeUpdate();
            }
        }
    }

    private void gan(PreparedStatement ps, Phong p) throws SQLException {
        ps.setString(1, p.getMaPhong());
        ps.setString(2, p.getMaKhu());
        ps.setString(3, p.getMaLoaiPhong());
        ps.setString(4, p.getTenPhong());
        ps.setString(5, p.getTinhTrangPhong());
        ps.setInt(6, p.getTang());
    }

    private Phong map(ResultSet rs) throws SQLException {
        Phong p = new Phong(
                rs.getString("maphong"),
                rs.getString("makhu"),
                rs.getString("maloaiphong"),
                rs.getString("tenphong"),
                dinhdang.chuan(rs.getString("tinhtrangphong")),
                rs.getInt("tang"));
        p.setTenKhu(rs.getString("tenkhu"));
        p.setGioiTinhKhu(rs.getString("gioitinhkhu"));
        p.setTenLoaiPhong(rs.getString("tenloaiphong"));
        p.setSucChua(rs.getInt("succhua"));
        p.setDonGiaPhong(rs.getDouble("dongiaphong"));
        p.setSoDangO(rs.getInt("sodango"));
        return p;
    }
}
