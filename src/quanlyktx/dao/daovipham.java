package quanlyktx.dao;

import quanlyktx.config.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class daovipham {
    public boolean bicam(String maSV) throws SQLException {
        String sql = "SELECT COUNT(*) FROM ViPham WHERE masv = ? AND hinhthucxuly LIKE 'Cấm ở%'";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }return false;
    }
}
