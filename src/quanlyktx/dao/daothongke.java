package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.util.dinhdang;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class daothongke {
    public ArrayList<String[]> doanhThuTheoKy() throws SQLException {
        String sql = "SELECT kyhoadon, " +
                "SUM(CASE WHEN REPLACE(trangthaithanhtoan, '\\n', ' ') LIKE 'Đã thanh%' THEN tienphong+tiendien+tiennuoc+tiendenbu ELSE 0 END), " +
                "SUM(CASE WHEN REPLACE(trangthaithanhtoan, '\\n', ' ') LIKE 'Chưa thanh%' THEN tienphong+tiendien+tiennuoc+tiendenbu ELSE 0 END) " +
                "FROM HaoDon GROUP BY kyhoadon ORDER BY kyhoadon";
        ArrayList<String[]> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                ds.add(new String[]{rs.getString(1), String.valueOf(rs.getDouble(2)), String.valueOf(rs.getDouble(3))});
            }
        }
        return ds;
    }

    public ArrayList<String[]> dienNuocTheoThang() throws SQLException {
        String sql = "SELECT thang, nam, SUM(chisodienmoi-chisodiencu), SUM(chisonuocmoi-chisonuoccu) " +
                "FROM ChiSoDienNuoc GROUP BY nam, thang ORDER BY nam, thang";
        ArrayList<String[]> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                ds.add(new String[]{rs.getInt(1) + "/" + rs.getInt(2), String.valueOf(rs.getDouble(3)), String.valueOf(rs.getDouble(4))});
            }
        }
        return ds;
    }

    public Map<String, Integer> demDangKy() throws SQLException {
        Map<String, Integer> map = new LinkedHashMap<>();
        try (Connection conn = DBconnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT trangthaiduyet FROM DangKy")) {
            while (rs.next()) {
                String tt = dinhdang.chuan(rs.getString(1));
                map.put(tt, map.getOrDefault(tt, 0) + 1);
            }
        }
        return map;
    }
}
