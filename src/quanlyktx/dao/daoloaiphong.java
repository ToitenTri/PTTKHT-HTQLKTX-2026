package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.LoaiPhong;
import java.sql.*;
import java.util.ArrayList;

public class daoloaiphong {
    public ArrayList<LoaiPhong> layTatCa() throws SQLException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        String sql = "SELECT * FROM loaiphong ORDER BY dongiaphong";
        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                ds.add(mapRow(rs));
            }
        }
        return ds;
    }

    public LoaiPhong timTheoMa(String maLoaiPhong) throws
            SQLException {
        String sql = "SELECT * FROM loaiphong WHERE maloaiphong = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLoaiPhong);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    private LoaiPhong mapRow(ResultSet rs) throws SQLException {
        return new LoaiPhong(
                rs.getString("maloaiphong"),
                rs.getString("tenloaiphong"),
                rs.getInt("succhua"),
                rs.getBigDecimal("dongiaphong"),
                rs.getBigDecimal("dinhmucdien"),
                rs.getBigDecimal("dinhmucnuoc")
        );
    }
}
