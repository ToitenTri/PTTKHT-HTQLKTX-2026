package quanlyktx;

import junit.framework.TestCase;
import quanlyktx.util.dinhdang;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DinhDangTest extends TestCase {

    public void testSoDienThoaiHopLe() {
        assertTrue(dinhdang.sodienthoai("0912345678"));
        assertTrue(dinhdang.sodienthoai(" 0387654321 "));
    }

    public void testSoDienThoaiKhongHopLe() {
        assertFalse(dinhdang.sodienthoai("1234567890"));
        assertFalse(dinhdang.sodienthoai("091234567"));
        assertFalse(dinhdang.sodienthoai("09123456789"));
        assertFalse(dinhdang.sodienthoai("09123abc78"));
        assertFalse(dinhdang.sodienthoai(null));
    }

    public void testEmailHopLeVaKhongHopLe() {
        assertTrue(dinhdang.dcemail("sinhvien@hau.edu.vn"));
        assertTrue(dinhdang.dcemail("test.user_1@gmail.com"));
        assertFalse(dinhdang.dcemail("khong-co-a-cong.com"));
        assertFalse(dinhdang.dcemail("user@domain"));
        assertFalse(dinhdang.dcemail(null));
    }

    public void testSoCccd() {
        assertTrue(dinhdang.socccd("012345678901"));
        assertTrue(dinhdang.socccd("123456789"));
        assertFalse(dinhdang.socccd("12345678"));
        assertFalse(dinhdang.socccd("01234567890a"));
        assertFalse(dinhdang.socccd(null));
    }

    public void testChuanNgayVaDinhDangNgay() {
        LocalDate d = dinhdang.chuanngay("15/08/2026");
        assertNotNull(d);
        assertEquals(LocalDate.of(2026, 8, 15), d);
        assertEquals("15/08/2026", dinhdang.dinhdangngay(d));

        assertNull(dinhdang.chuanngay("2026-08-15"));
        assertNull(dinhdang.chuanngay(""));
        assertNull(dinhdang.chuanngay(null));
        assertEquals("", dinhdang.dinhdangngay((LocalDate) null));
    }

    public void testChuanChuoi() {
        assertEquals("Phong A1 01", dinhdang.chuan("  Phong\nA1\r\n  01  "));
        assertEquals("", dinhdang.chuan(null));
    }

    public void testSoBigDecimal() {
        assertEquals(0.0, dinhdang.so(null), 0.0001);
        assertEquals(175000.0, dinhdang.so(new BigDecimal("175000")), 0.0001);
        assertTrue(dinhdang.tien(150000).endsWith("đ"));
    }
}
