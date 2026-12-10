package quanlyktx.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class capma {
    public static String tiep(Connection conn, String bang, String cot, String prefix, int width) throws SQLException {
        String sql = "SELECT " + cot + " FROM " + bang + " WHERE " + cot + " LIKE ? ORDER BY " + cot + " DESC LIMIT 1";
        int n = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, prefix + "%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String ma = rs.getString(1);
                    String so = ma == null ? "" : ma.substring(Math.min(prefix.length(), ma.length())).replaceAll("\\D", "");
                    if (!so.isEmpty()) n = Integer.parseInt(so);
                }
            }
        }
        return prefix + String.format("%0" + width + "d", n + 1);
    }
}
