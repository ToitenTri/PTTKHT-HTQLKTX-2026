package quanlyktx.service;

import quanlyktx.config.DBconnection;
import quanlyktx.config.Session;
import quanlyktx.dao.daohopdong;
import quanlyktx.dao.daophong;
import quanlyktx.dao.daosinhvien;
import quanlyktx.dao.daoyeucau;
import quanlyktx.model.HopDong;
import quanlyktx.model.Phong;
import quanlyktx.model.SinhVien;
import quanlyktx.model.YeuCauPhong;
import quanlyktx.util.dinhdang;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

public class qlhopdong {
    private final daohopdong hdDao = new daohopdong();
    private final daophong phongDao = new daophong();
    private final daosinhvien svDao = new daosinhvien();
    private final daoyeucau ycDao = new daoyeucau();

    public HopDong lapMoi(String maSV, String maPhong, LocalDate batDau, LocalDate ketThuc, double tienCoc) throws SQLException {
        if (batDau == null || ketThuc == null) throw new IllegalStateException("Nhập đủ ngày bắt đầu và ngày kết thúc.");
        if (ketThuc.isBefore(batDau)) throw new IllegalStateException("Ngày kết thúc phải sau ngày bắt đầu.");
        try (Connection conn = DBconnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                if (hdDao.hieuLuc(conn, maSV) != null) {
                    throw new IllegalStateException("Sinh viên đã có hợp đồng hiệu lực.");
                }
                SinhVien sv = svDao.timTheoMa(maSV);
                Phong phong = phongDao.timTheoMa(maPhong);
                if (sv == null || phong == null) throw new IllegalStateException("Không tìm thấy sinh viên hoặc phòng.");
                xetduyet.kiemTraPhong(phong, sv.getGioiTinh());
                HopDong hd = tao(conn, sv, phong, batDau, ketThuc, tienCoc);
                hdDao.them(conn, hd);
                ghiYeuCau(conn, hd.getMaHD(), null, "Lập mới", "Hợp đồng lập trực tiếp", "Được chấp nhận");
                phongDao.capNhatTinhTrang(conn, phong.getMaPhong());
                conn.commit();
                return hd;
            } catch (RuntimeException | SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void giaHan(String maHD, String maYC) throws SQLException {
        try (Connection conn = DBconnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                HopDong hd = canHieuLuc(conn, maHD);
                LocalDate moi = dinhdang.local(hd.getNgayKetThuc()).plusMonths(5);
                hdDao.doiNgayKetThuc(conn, maHD, moi);
                xongYeuCau(conn, maYC, maHD, null, "Gia hạn", "Gia hạn đến " + dinhdang.dinhdangngay(moi));
                conn.commit();
            } catch (RuntimeException | SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void chuyenPhong(String maHD, String maPhongMoi, String lyDo, String maYC) throws SQLException {
        if (maPhongMoi == null || maPhongMoi.isBlank()) throw new IllegalStateException("Chọn phòng mới.");
        try (Connection conn = DBconnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                HopDong hd = canHieuLuc(conn, maHD);
                if (maPhongMoi.equals(hd.getMaPhong())) throw new IllegalStateException("Phòng mới trùng phòng hiện tại.");
                SinhVien sv = svDao.timTheoMa(hd.getMaSV());
                Phong moi = phongDao.timTheoMa(maPhongMoi);
                if (sv == null || moi == null) throw new IllegalStateException("Không tìm thấy phòng mới.");
                xetduyet.kiemTraPhong(moi, sv.getGioiTinh());
                String cu = hd.getMaPhong();
                hdDao.doiPhong(conn, maHD, maPhongMoi);
                xongYeuCau(conn, maYC, maHD, maPhongMoi, "Chuyển phòng", lyDo == null ? "Chuyển phòng" : lyDo);
                phongDao.capNhatTinhTrang(conn, cu);
                phongDao.capNhatTinhTrang(conn, maPhongMoi);
                conn.commit();
            } catch (RuntimeException | SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void thanhLy(String maHD, String lyDo, String maYC) throws SQLException {
        try (Connection conn = DBconnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                HopDong hd = canHieuLuc(conn, maHD);
                double no = hdDao.congNo(conn, maHD);
                if (no > 0) {
                    throw new IllegalStateException("Còn công nợ " + dinhdang.tien(no) + ". Thanh toán hóa đơn trước khi thanh lý.");
                }
                hdDao.doiTrangThai(conn, maHD, "Đã thanh lý");
                xongYeuCau(conn, maYC, maHD, null, "Trả phòng", lyDo == null ? "Thanh lý hợp đồng" : lyDo);
                phongDao.capNhatTinhTrang(conn, hd.getMaPhong());
                conn.commit();
            } catch (RuntimeException | SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void guiYeuCau(String maSV, String loai, String maPhongMoi, String lyDo) throws SQLException {
        if (Session.isSinhVien()) maSV = Session.getMaSV();
        if (lyDo == null || lyDo.isBlank()) throw new IllegalStateException("Nhập lý do.");
        try (Connection conn = DBconnection.getConnection()) {
            HopDong hd = hdDao.hieuLuc(conn, maSV);
            if (hd == null) throw new IllegalStateException("Bạn chưa có hợp đồng đang hiệu lực.");
            if (ycDao.dangXuLy(conn, hd.getMaHD(), loai)) {
                throw new IllegalStateException("Đã có yêu cầu " + loai + " đang chờ xử lý.");
            }
            if ("Chuyển phòng".equals(loai)) {
                if (maPhongMoi == null || maPhongMoi.isBlank()) throw new IllegalStateException("Chọn phòng muốn chuyển tới.");
                SinhVien sv = svDao.timTheoMa(maSV);
                Phong moi = phongDao.timTheoMa(maPhongMoi);
                if (sv == null || moi == null) throw new IllegalStateException("Không tìm thấy phòng.");
                xetduyet.kiemTraPhong(moi, sv.getGioiTinh());
            }
            ghiYeuCau(conn, hd.getMaHD(), "Chuyển phòng".equals(loai) ? maPhongMoi : null, loai, lyDo.trim(), "Đang xử lý");
        }
    }

    public void tuChoiYeuCau(String maYC) throws SQLException {
        try (Connection conn = DBconnection.getConnection()) {
            ycDao.capNhatKetQua(conn, maYC, "Từ chối");
        }
    }

    private HopDong canHieuLuc(Connection conn, String maHD) throws SQLException {
        HopDong hd = hdDao.timTheoMa(conn, maHD);
        if (hd == null) throw new IllegalStateException("Không tìm thấy hợp đồng.");
        if (!"Hiệu lực".equals(hd.getTrangThai())) throw new IllegalStateException("Chỉ thao tác trên hợp đồng đang hiệu lực.");
        return hd;
    }

    private HopDong tao(Connection conn, SinhVien sv, Phong phong, LocalDate batDau, LocalDate ketThuc, double tienCoc) throws SQLException {
        HopDong hd = new HopDong();
        hd.setMaHD(hdDao.maMoi(conn));
        hd.setMaSV(sv.getMaSV());
        hd.setMaPhong(phong.getMaPhong());
        hd.setMaNV(xetduyet.maNhanVien());
        hd.setNgayLap(LocalDate.now());
        hd.setNgayBatDau(batDau);
        hd.setNgayKetThuc(ketThuc);
        hd.setTienCoc(tienCoc);
        hd.setDonGiaApDung(phong.getDonGiaPhong());
        hd.setTyLeMienGiamApDung(sv.getTyLeMienGiam());
        hd.setTrangThai("Hiệu lực");
        return hd;
    }

    private void xongYeuCau(Connection conn, String maYC, String maHD, String maPhongMoi, String loai, String lyDo) throws SQLException {
        if (maYC != null && !maYC.isBlank()) ycDao.capNhatKetQua(conn, maYC, "Được chấp nhận");
        else ghiYeuCau(conn, maHD, maPhongMoi, loai, lyDo, "Được chấp nhận");
    }

    private void ghiYeuCau(Connection conn, String maHD, String maPhongMoi, String loai, String lyDo, String ketQua) throws SQLException {
        YeuCauPhong y = new YeuCauPhong();
        y.setMaHD(maHD);
        y.setMaPhongMoi(maPhongMoi);
        y.setLoaiYeuCau(loai);
        y.setNgayGui(LocalDate.now());
        y.setLyDo(lyDo);
        y.setKetQuaXuLy(ketQua);
        ycDao.them(conn, y);
    }
}
