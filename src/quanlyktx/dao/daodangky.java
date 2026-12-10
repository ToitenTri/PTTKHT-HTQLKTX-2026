package quanlyktx.dao;

import quanlyktx.config.DBconnection;
import quanlyktx.model.DangKy;
import quanlyktx.util.capma;
import quanlyktx.util.dinhdang;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class daodangky {
    private static final String COT = "SELECT dk.*, CONCAT(sv.hodem, ' ', sv.ten) hoten, sv.gioitinh, sv.doituonguutien, sv.tylemiengiam, lp.tenloaiphong, " +
            "EXISTS (SELECT 1 FROM ViPham v WHERE v.masv = sv.masv AND v.hinhthucxuly LIKE 'Cấm ở%') bicam " +
            "FROM DangKy dk JOIN SinhVien sv ON dk.masv = sv.masv JOIN LoaiPhong lp ON dk.maloaiphong = lp.maloaiphong ";

    public ArrayList<DangKy> layDanhSach(String trangThai) throws SQLException {
        String sql = COT + " ORDER BY sv.tylemiengiam DESC, dk.ngaynop ASC";
        ArrayList<DangKy> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                DangKy dk = map(rs);
                if (trangThai == null || trangThai.equals("Tất cả") || trangThai.equals(dk.getTrangThaiDuyet())) {
                    ds.add(dk);
                }
            }
        }
        return ds;
    }

    public ArrayList<DangKy> theoSV(String maSV) throws SQLException {
        ArrayList<DangKy> ds = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(COT + " WHERE dk.masv = ? ORDER BY dk.ngaynop DESC")) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public DangKy timTheoMa(Connection conn, String maDK) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(COT + " WHERE dk.madk = ?")) {
            ps.setString(1, maDK);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public void nopDon(String maSV, String maLoai, String hocKy, String namHoc) throws SQLException {
        try (Connection conn = DBconnection.getConnection()) {
            String ma = capma.tiep(conn, "DangKy", "madk", "DK", 3);
            String sql = "INSERT INTO DangKy (madk, masv, maloaiphong, ngaynop, hocky, namhoc, trangthaiduyet) VALUES (?, ?, ?, ?, ?, ?, 'Chờ duyệt')";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, ma);
                ps.setString(2, maSV);
                ps.setString(3, maLoai);
                ps.setDate(4, Date.valueOf(LocalDate.now()));
                ps.setString(5, hocKy);
                ps.setString(6, namHoc);
                ps.executeUpdate();
            }
        }
    }

    public void capNhatTrangThai(Connection conn, String maDK, String trangThai, String lyDo) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE DangKy SET trangthaiduyet=?, lydo=? WHERE madk=?")) {
            ps.setString(1, trangThai);
            ps.setString(2, lyDo);
            ps.setString(3, maDK);
            ps.executeUpdate();
        }
    }

    private DangKy map(ResultSet rs) throws SQLException {
        DangKy dk = new DangKy();
        dk.setMaDK(rs.getString("madk"));
        dk.setMaSV(rs.getString("masv"));
        dk.setMaLoaiPhong(rs.getString("maloaiphong"));
        Date d = rs.getDate("ngaynop");
        dk.setNgayNop(d == null ? null : d.toLocalDate());
        dk.setHocKy(rs.getString("hocky"));
        dk.setNamHoc(rs.getString("namhoc"));
        dk.setTrangThaiDuyet(dinhdang.chuan(rs.getString("trangthaiduyet")));
        dk.setLyDo(rs.getString("lydo"));
        dk.setHoTenSV(rs.getString("hoten"));
        dk.setGioiTinhSV(rs.getString("gioitinh"));
        dk.setTenLoaiPhong(rs.getString("tenloaiphong"));
        dk.setDoiTuongUuTien(rs.getString("doituonguutien"));
        dk.setTyLeMienGiam(rs.getDouble("tylemiengiam"));
        dk.setBiCamKTX(rs.getInt("bicam") == 1);
        return dk;
    }
}
