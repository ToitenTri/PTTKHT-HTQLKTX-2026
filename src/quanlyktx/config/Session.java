package quanlyktx.config;
import quanlyktx.model.TaiKhoan;
//ng dungf đang được đăng nhập
public class Session {
    private static TaiKhoan tkht;
    private static String ten;

    public static void login(TaiKhoan tk, String hoTen) {
        tkht = tk;
        ten = hoTen;
    }

    public static void logout() {
        tkht = null;
        ten = null;
    }

    public static TaiKhoan getTkht() { return tkht;
    }
    public static String getTen() { return ten; }

    public static boolean isAdmin() {
        return tkht != null &&
                "ADMIN".equalsIgnoreCase(tkht.getVaiTro());
    }
    public static boolean isHoSo() {
        return tkht != null &&
                "HOSO".equalsIgnoreCase(tkht.getVaiTro());
    }
    public static boolean isThuNgan() {
        return tkht != null &&
                "THUNGAN".equalsIgnoreCase(tkht.getVaiTro());
    }
    public static boolean isSinhVien() {
        return tkht != null &&
                "SINHVIEN".equalsIgnoreCase(tkht.getVaiTro());
    }

    public static String getMaNV() { return tkht != null ?
            tkht.getMaNV() : null; }
    public static String getMaSV() { return tkht != null ?
            tkht.getMaSV() : null; }
}
