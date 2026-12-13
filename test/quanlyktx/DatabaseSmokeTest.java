package quanlyktx;

import junit.framework.TestCase;
import quanlyktx.config.DBconnection;
import quanlyktx.dao.daophong;
import quanlyktx.dao.daotaikhoan;
import quanlyktx.model.ChiSoDienNuoc;
import quanlyktx.model.Phong;
import quanlyktx.model.TaiKhoan;
import quanlyktx.service.tinhphi;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.ArrayList;

public class DatabaseSmokeTest extends TestCase {

    public void testKetNoiCSDL() throws Exception {
        try (Connection conn = DBconnection.getConnection()) {
            assertNotNull("Ket noi CSDL hau khong duoc null", conn);
            assertFalse(conn.isClosed());
        }
    }

    public void testDangNhapAdminThanhCongVaThatBai() throws Exception {
        daotaikhoan dao = new daotaikhoan();
        TaiKhoan tk = dao.dangnhap("admin", "123456", "ADMIN");
        assertNotNull("Dang nhap admin phai thanh cong", tk);
        assertEquals("ADMIN", tk.getVaiTro());
        assertEquals("NV01", tk.getMaNV());
        assertFalse(dao.tenht(tk).isBlank());

        TaiKhoan sai = dao.dangnhap("admin", "sai_mat_khau", "ADMIN");
        assertNull("Dang nhap sai mat khau phai tra ve null", sai);
    }

    public void testDanhSachPhongVaTimTheoMa() throws Exception {
        daophong dao = new daophong();
        ArrayList<Phong> ds = dao.layTatCa();
        assertNotNull(ds);
        assertTrue("Danh sach phong phai co du lieu", ds.size() > 0);

        Phong dau = ds.get(0);
        Phong tim = dao.timTheoMa(dau.getMaPhong());
        assertNotNull(tim);
        assertEquals(dau.getMaPhong(), tim.getMaPhong());
    }

    public void testValidateTinhPhi() throws Exception {
        tinhphi svc = new tinhphi();

        ChiSoDienNuoc cs = new ChiSoDienNuoc();
        cs.setMaPhong("P101");
        cs.setThang(13);
        cs.setNam(2026);
        try {
            svc.ghiChiSo(cs);
            fail("Thang = 13 phai nem IllegalStateException");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("Tháng"));
        }

        try {
            svc.lapTheoPhong("P101", "", null, 1, 0, LocalDate.now().plusDays(7));
            fail("Ky hoa don rong phai nem IllegalStateException");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("kỳ"));
        }
    }
}
