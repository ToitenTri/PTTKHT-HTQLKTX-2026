package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.ChiSoDienNuoc;
import quanlyktx.util.capma;
import quanlyktx.util.dinhdang;

import java.sql.*;
import java.util.ArrayList;

public class daochiso {
    public ArrayList<ChiSoDienNuoc> timKiem(String maPhong, Integer thang, Integer nam) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM ChiSoDienNuoc WHERE 1=1 ");
        ArrayList<Object> prm = new ArrayList<>();
        if (maPhong != null && !maPhong.isBlank() && !maPhong.equals("Tất cả")) {
            sql.append(" AND maphong = ? ");
            prm.add(maPhong);
        }
        if (thang != null && thang > 0) {
            sql.append(" AND thang = ? ");
            prm.add(thang);
        }
        if (nam != null && nam > 0) {
            sql.append(" AND nam = ? ");
            prm.add(nam);
        }
        sql.append(" ORDER BY nam DESC, thang DESC, maphong ");
        ArrayList<ChiSoDienNuoc> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < prm.size(); i++) {
                Object o = prm.get(i);
                if (o instanceof Integer n) ps.setInt(i + 1, n);
                else ps.setString(i + 1, o.toString());
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public ChiSoDienNuoc timTheoMa(Connection conn, String ma) throws SQLException {
        boolean tuMo = conn == null;
        if (tuMo) conn = DBconnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM ChiSoDienNuoc WHERE machiso=?")) {
            ps.setString(1, ma);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } finally {
            if (tuMo) conn.close();
        }
        return null;
    }

    public ChiSoDienNuoc moiNhat(String maPhong) throws SQLException {
        String sql = "SELECT * FROM ChiSoDienNuoc WHERE maphong=? ORDER BY nam DESC, thang DESC LIMIT 1";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public boolean daCoKy(String maPhong, int thang, int nam) throws SQLException {
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM ChiSoDienNuoc WHERE maphong=? AND thang=? AND nam=?")) {
            ps.setString(1, maPhong);
            ps.setInt(2, thang);
            ps.setInt(3, nam);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public void them(ChiSoDienNuoc cs) throws SQLException {
        try (Connection conn = DBconnection.getConnection()) {
            if (cs.getMaChiSo() == null || cs.getMaChiSo().isBlank()) {
                cs.setMaChiSo(capma.tiep(conn, "ChiSoDienNuoc", "machiso", "CS", 3));
            }
            String sql = "INSERT INTO ChiSoDienNuoc (machiso, maphong, manv, thang, nam, chisodiencu, chisodienmoi, chisonuoccu, chisonuocmoi, ngaychot, ngayapdung, dongiadien, dongianuoc) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                gan(ps, cs);
                ps.executeUpdate();
            }
        }
    }

    public boolean biHoaDon(String maChiSo) throws SQLException {
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM HaoDon WHERE machiso=?")) {
            ps.setString(1, maChiSo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public boolean xoa(String maChiSo) throws SQLException {
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM ChiSoDienNuoc WHERE machiso=?")) {
            ps.setString(1, maChiSo);
            return ps.executeUpdate() > 0;
        }
    }

    private void gan(PreparedStatement ps, ChiSoDienNuoc cs) throws SQLException {
        ps.setString(1, cs.getMaChiSo());
        ps.setString(2, cs.getMaPhong());
        ps.setString(3, cs.getMaNV());
        ps.setInt(4, cs.getThang());
        ps.setInt(5, cs.getNam());
        ps.setBigDecimal(6, cs.getChiSoDienCu());
        ps.setBigDecimal(7, cs.getChiSoDienMoi());
        ps.setBigDecimal(8, cs.getChiSoNuocCu());
        ps.setBigDecimal(9, cs.getChiSoNuocMoi());
        ps.setDate(10, dinhdang.sql(cs.getNgayChot()));
        ps.setDate(11, dinhdang.sql(cs.getNgayApDung()));
        ps.setBigDecimal(12, cs.getDonGiaDien());
        ps.setBigDecimal(13, cs.getDonGiaNuoc());
    }

    private ChiSoDienNuoc map(ResultSet rs) throws SQLException {
        ChiSoDienNuoc cs = new ChiSoDienNuoc();
        cs.setMaChiSo(rs.getString("machiso"));
        cs.setMaPhong(rs.getString("maphong"));
        cs.setMaNV(rs.getString("manv"));
        cs.setThang(rs.getInt("thang"));
        cs.setNam(rs.getInt("nam"));
        cs.setChiSoDienCu(rs.getDouble("chisodiencu"));
        cs.setChiSoDienMoi(rs.getDouble("chisodienmoi"));
        cs.setChiSoNuocCu(rs.getDouble("chisonuoccu"));
        cs.setChiSoNuocMoi(rs.getDouble("chisonuocmoi"));
        Date chot = rs.getDate("ngaychot");
        Date ap = rs.getDate("ngayapdung");
        cs.setNgayChot(chot == null ? null : chot.toLocalDate());
        cs.setNgayApDung(ap == null ? null : ap.toLocalDate());
        cs.setDonGiaDien(rs.getDouble("dongiadien"));
        cs.setDonGiaNuoc(rs.getDouble("dongianuoc"));
        return cs;
    }
}
