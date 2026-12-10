package quanlyktx.service;

import quanlyktx.config.DBconnection;
import quanlyktx.config.Session;
import quanlyktx.dao.daodangky;
import quanlyktx.dao.daohopdong;
import quanlyktx.dao.daophong;
import quanlyktx.dao.daosinhvien;
import quanlyktx.dao.daovipham;
import quanlyktx.model.DangKy;
import quanlyktx.model.HopDong;
import quanlyktx.model.Phong;
import quanlyktx.model.SinhVien;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

/** P-Spec 1.1: duyệt đơn và phân phòng trong một giao dịch. */
public class xetduyet {
    private final daodangky dkDao = new daodangky();
    private final daohopdong hdDao = new daohopdong();
    private final daophong phongDao = new daophong();
    private final daosinhvien svDao = new daosinhvien();
    private final daovipham vpDao = new daovipham();

    public void nopDon(String maSV, String maLoai, String hocKy, String namHoc) throws SQLException {
        if (Session.isSinhVien()) maSV = Session.getMaSV();
        if (maSV == null || maSV.isBlank()) throw new IllegalStateException("Thiếu mã sinh viên.");
        if (maLoai == null || maLoai.isBlank()) throw new IllegalStateException("Chọn loại phòng mong muốn.");
        if (hocKy == null || hocKy.isBlank() || namHoc == null || namHoc.isBlank()) {
            throw new IllegalStateException("Nhập học kỳ và năm học.");
        }
        for (DangKy d : dkDao.theoSV(maSV)) {
            if ("Chờ duyệt".equals(d.getTrangThaiDuyet()) || "Chờ bổ sung".equals(d.getTrangThaiDuyet())) {
                throw new IllegalStateException("Bạn đang có đơn chưa được xử lý.");
            }
        }
        dkDao.nopDon(maSV, maLoai, hocKy.trim(), namHoc.trim());
    }

    public void tuChoi(String maDK, String lyDo) throws SQLException {
        if (lyDo == null || lyDo.isBlank()) throw new IllegalStateException("Nhập lý do từ chối.");
        try (Connection conn = DBconnection.getConnection()) {
            dkDao.capNhatTrangThai(conn, maDK, "Từ chối", lyDo.trim());
        }
    }

    public void choBoSung(String maDK, String lyDo) throws SQLException {
        if (lyDo == null || lyDo.isBlank()) throw new IllegalStateException("Nhập lý do cần bổ sung.");
        try (Connection conn = DBconnection.getConnection()) {
            dkDao.capNhatTrangThai(conn, maDK, "Chờ bổ sung", lyDo.trim());
        }
    }

    public HopDong duyet(String maDK, String maPhong, LocalDate batDau, LocalDate ketThuc, double tienCoc) throws SQLException {
        if (batDau == null || ketThuc == null) throw new IllegalStateException("Nhập ngày bắt đầu và ngày kết thúc.");
        if (ketThuc.isBefore(batDau)) throw new IllegalStateException("Ngày kết thúc phải sau ngày bắt đầu.");
        String maNV = maNhanVien();

        try (Connection conn = DBconnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                DangKy dk = dkDao.timTheoMa(conn, maDK);
                if (dk == null) throw new IllegalStateException("Không tìm thấy đơn đăng ký.");
                if (!"Chờ duyệt".equals(dk.getTrangThaiDuyet()) && !"Chờ bổ sung".equals(dk.getTrangThaiDuyet())) {
                    throw new IllegalStateException("Đơn không còn ở trạng thái chờ xử lý.");
                }
                if (vpDao.bicam(dk.getMaSV()) || dk.isBiCamKTX()) {
                    throw new IllegalStateException("Sinh viên có vi phạm \"Cấm ở KTX\", không được phân phòng.");
                }
                if (hdDao.hieuLuc(conn, dk.getMaSV()) != null) {
                    throw new IllegalStateException("Sinh viên đã có hợp đồng hiệu lực.");
                }
                SinhVien sv = svDao.timTheoMa(dk.getMaSV());
                Phong phong = phongDao.timTheoMa(maPhong);
                if (sv == null || phong == null) throw new IllegalStateException("Không tìm thấy sinh viên hoặc phòng.");
                kiemTraPhong(phong, sv.getGioiTinh());

                HopDong hd = new HopDong();
                hd.setMaHD(hdDao.maMoi(conn));
                hd.setMaSV(sv.getMaSV());
                hd.setMaPhong(phong.getMaPhong());
                hd.setMaNV(maNV);
                hd.setNgayLap(LocalDate.now());
                hd.setNgayBatDau(batDau);
                hd.setNgayKetThuc(ketThuc);
                hd.setTienCoc(tienCoc);
                hd.setDonGiaApDung(phong.getDonGiaPhong());
                hd.setTyLeMienGiamApDung(sv.getTyLeMienGiam());
                hd.setTrangThai("Hiệu lực");
                hdDao.them(conn, hd);
                dkDao.capNhatTrangThai(conn, maDK, "Được duyệt", "Đã phân phòng " + phong.getMaPhong());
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

    static void kiemTraPhong(Phong phong, String gioiTinhSV) {
        if (phong.getGioiTinhKhu() != null && !phong.getGioiTinhKhu().equalsIgnoreCase(gioiTinhSV)) {
            throw new IllegalStateException("Phòng thuộc khu " + phong.getGioiTinhKhu() + ", không khớp giới tính sinh viên.");
        }
        String tt = phong.getTinhTrangPhong();
        if ("Đang sửa chữa".equals(tt) || "Ngừng sử dụng".equals(tt)) {
            throw new IllegalStateException("Phòng đang " + tt.toLowerCase() + ", không thể xếp ở.");
        }
        if (phong.getSoDangO() >= phong.getSucChua()) {
            throw new IllegalStateException("Phòng đã đủ sức chứa (" + phong.getSoDangO() + "/" + phong.getSucChua() + ").");
        }
    }

    static String maNhanVien() {
        String ma = Session.getMaNV();
        if (ma == null || ma.isBlank()) throw new IllegalStateException("Tài khoản không gắn mã nhân viên.");
        return ma;
    }
}
