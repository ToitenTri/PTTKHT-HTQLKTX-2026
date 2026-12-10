package quanlyktx.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;

public class dinhdang {
    private static final DateTimeFormatter thoigian = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static String tien(double soluong){
        return String.format("%,.0f đ", soluong);
    }

    public static String tien(Number soluong) {
        return tien(soluong == null ? 0 : soluong.doubleValue());
    }

    public static String dinhdangngay(LocalDate ngay) {
        return ngay == null ? "" : ngay.format(thoigian);
    }

    public static String dinhdangngay(Date ngay) {
        return dinhdangngay(local(ngay));
    }

    public static java.sql.Date sql(Date ngay) {
        if (ngay == null) return null;
        if (ngay instanceof java.sql.Date d) return d;
        return new java.sql.Date(ngay.getTime());
    }

    public static LocalDate local(Date ngay) {
        if (ngay == null) return null;
        if (ngay instanceof java.sql.Date d) return d.toLocalDate();
        return new java.sql.Date(ngay.getTime()).toLocalDate();
    }

    public static double so(BigDecimal n) {
        return n == null ? 0 : n.doubleValue();
    }

    public static LocalDate chuanngay(String ng) {
        if (ng == null || ng.isBlank()) return null;
        try {
            return LocalDate.parse(ng.trim(), thoigian);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static boolean sodienthoai(String sdt) {
        return sdt != null && sdt.trim().matches("^0\\d{9}$");
    }

    public static boolean dcemail(String email) {
        return email != null &&
                email.trim().matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$"
                );
    }

    public static boolean socccd(String cccd) {
        return cccd != null &&
                cccd.trim().matches("^(\\d{9}|\\d{12})$");
    }

    /** Gộp khoảng trắng và xuống dòng thừa (dữ liệu SQL bị ngắt dòng khi chèn). */
    public static String chuan(String s) {
        if (s == null) return "";
        return s.replace('\n', ' ').replace('\r', ' ').replaceAll(" +", " ").trim();
    }
}
