package quanlyktx.config;
import quanlyktx.dao.daotaikhoan;

import java.sql.*;
public class testkn {
    public static void main(String[] args) throws SQLException {
        String sql = "SELECT maloaiphong, tenloaiphong, succhua, dongiaphong FROM loaiphong";
        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Kết nối CSDL hau thành công!");
            while (rs.next()) {
                System.out.printf("%-6s | %-22s | %d người | %,.0f đ%n",
                        rs.getString("maloaiphong"),
                        rs.getString("tenloaiphong"),
                        rs.getInt("succhua"),
                        rs.getDouble("dongiaphong"));
            }
        }
        daotaikhoan dao = new daotaikhoan();
        var tk = dao.dangnhap("admin", "123456", "ADMIN");
        if (tk == null) {
            System.out.println("Đăng nhập admin thất bại!");
        } else {
            System.out.println("Đăng nhập thành công: " + tk.getTenDangNhap()
                    + " | vai trò: " + tk.getVaiTro()
                    + " | mã NV: " + tk.getMaNV()
                    + " | người: " + dao.tenht(tk));
        }
    }
}
