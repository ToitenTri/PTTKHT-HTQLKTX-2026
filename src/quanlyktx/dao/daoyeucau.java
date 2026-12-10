package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.YeuCauPhong;
import quanlyktx.util.capma;
import quanlyktx.util.dinhdang;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class daoyeucau {
    private static final String COT = "SELECT y.*, h.masv, CONCAT(s.hodem, ' ', s.ten) hoten, h.maphong " +
            "FROM YeuCauPhong y JOIN HopDong h ON y.mahd = h.mahd JOIN SinhVien s ON h.masv = s.masv ";

    public ArrayList<YeuCauPhong> layDanhSach(String ketQua) throws SQLException {
        ArrayList<YeuCauPhong> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(COT + " ORDER BY y.ngaygui DESC")) {
            while (rs.next()) {
                YeuCauPhong y = map(rs);
                if (ketQua == null || ketQua.equals("Tất cả") || ketQua.equals(y.getKetQuaXuLy())) ds.add(y);
            }
        }
        return ds;
    }

    public ArrayList<YeuCauPhong> theoSV(String maSV) throws SQLException {
        ArrayList<YeuCauPhong> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(COT + " WHERE h.masv = ? ORDER BY y.ngaygui DESC")) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public boolean dangXuLy(Connection conn, String maHD, String loai) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT COUNT(*) FROM YeuCauPhong WHERE mahd=? AND loaiyeucau=? AND ketquaxuly='Đang xử lý'")) {
            ps.setString(1, maHD);
            ps.setString(2, loai);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public void them(Connection conn, YeuCauPhong y) throws SQLException {
        if (y.getMaYC() == null || y.getMaYC().isBlank()) {
            y.setMaYC(capma.tiep(conn, "YeuCauPhong", "mayc", "YC", 3));
        }
        String sql = "INSERT INTO YeuCauPhong (mayc, mahd, maphongmoi, loaiyeucau, ngaygui, lydo, ketquaxuly) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, y.getMaYC());
            ps.setString(2, y.getMaHD());
            ps.setString(3, y.getMaPhongMoi());
            ps.setString(4, y.getLoaiYeuCau());
            ps.setDate(5, dinhdang.sql(y.getNgayGui() != null ? y.getNgayGui() : java.sql.Date.valueOf(LocalDate.now())));
            ps.setString(6, y.getLyDo());
            ps.setString(7, y.getKetQuaXuLy());
            ps.executeUpdate();
        }
    }

    public void capNhatKetQua(Connection conn, String maYC, String ketQua) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE YeuCauPhong SET ketquaxuly=? WHERE mayc=?")) {
            ps.setString(1, ketQua);
            ps.setString(2, maYC);
            ps.executeUpdate();
        }
    }

    private YeuCauPhong map(ResultSet rs) throws SQLException {
        YeuCauPhong y = new YeuCauPhong();
        y.setMaYC(rs.getString("mayc"));
        y.setMaHD(rs.getString("mahd"));
        y.setMaPhongMoi(rs.getString("maphongmoi"));
        y.setLoaiYeuCau(rs.getString("loaiyeucau"));
        Date d = rs.getDate("ngaygui");
        y.setNgayGui(d == null ? null : d.toLocalDate());
        y.setLyDo(rs.getString("lydo"));
        y.setKetQuaXuLy(dinhdang.chuan(rs.getString("ketquaxuly")));
        y.setMaSV(rs.getString("masv"));
        y.setHoTenSV(rs.getString("hoten"));
        y.setMaPhongHienTai(rs.getString("maphong"));
        return y;
    }
}
