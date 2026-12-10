package quanlyktx.dao;
import quanlyktx.config.DBconnection;
import quanlyktx.model.KhuNha;
import java.sql.*;
import java.util.ArrayList;

public class daokhunha {
    public ArrayList<KhuNha> layTatCa() throws SQLException {
        ArrayList<KhuNha> ds = new ArrayList<>();
        String sql = "SELECT * FROM KhuNha ORDER BY makhu";
        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                ds.add(new KhuNha(
                        rs.getString("makhu"),
                        rs.getString("tenkhu"),
                        rs.getString("gioitinhkhu"),
                        rs.getString("mota")
                ));
            }
        }
        return ds;
    }
}
