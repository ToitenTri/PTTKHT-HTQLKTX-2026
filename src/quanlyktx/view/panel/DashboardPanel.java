package quanlyktx.view.panel;

import quanlyktx.dao.daohoadon;
import quanlyktx.dao.daohopdong;
import quanlyktx.dao.daophong;
import quanlyktx.dao.daosinhvien;
import quanlyktx.model.HoaDon;
import quanlyktx.model.HopDong;
import quanlyktx.model.Phong;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel implements LamMoi {
    private final JPanel luoi = new JPanel(new GridLayout(2, 3, 12, 12));
    private final DefaultTableModel hdModel = bang("Mã HĐ", "Sinh viên", "Phòng", "Hết hạn");
    private final DefaultTableModel billModel = bang("Mã HĐơn", "Sinh viên", "Kỳ", "Tổng", "Trạng thái");

    public DashboardPanel() {
        setLayout(new BorderLayout(0, 12));
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel t = new JLabel("Trang chủ");
        t.setFont(giaodien.FONT_TIEU_DE);
        add(t, BorderLayout.NORTH);
        luoi.setOpaque(false);

        JTable t1 = new JTable(hdModel);
        JTable t2 = new JTable(billModel);
        giaodien.bang(t1);
        giaodien.bang(t2);
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, khung("Hợp đồng sắp hết hạn (30 ngày)", t1), khung("Hóa đơn chưa thanh toán / quá hạn", t2));
        split.setResizeWeight(0.5);
        split.setOpaque(false);

        JPanel giua = new JPanel(new BorderLayout(0, 12));
        giua.setOpaque(false);
        giua.add(luoi, BorderLayout.NORTH);
        giua.add(split, BorderLayout.CENTER);
        add(giua, BorderLayout.CENTER);
    }

    @Override
    public void lamMoi() {
        try {
            int sv = new daosinhvien().timKiem("", "Tất cả", "Tất cả", "Tất cả").size();
            List<Phong> phongs = new daophong().layTatCa();
            int trong = 0;
            int day = 0;
            for (Phong p : phongs) {
                String tt = p.getTinhTrangHienThi();
                if ("Còn chỗ".equals(tt) || "Gần đầy".equals(tt)) trong++;
                if ("Đầy".equals(tt)) day++;
            }
            List<HopDong> hetHan = new daohopdong().sapHetHan(30);
            List<HoaDon> bills = new daohoadon().timKiem("", "Tất cả", "Tất cả");
            int no = 0;
            hdModel.setRowCount(0);
            billModel.setRowCount(0);
            for (HopDong h : hetHan) {
                hdModel.addRow(new Object[]{h.getMaHD(), h.getHoTenSV(), h.getMaPhong(), dinhdang.dinhdangngay(h.getNgayKetThuc())});
            }
            for (HoaDon b : bills) {
                String tt = b.getTrangThaiThanhToan();
                if ("Chưa thanh toán".equals(tt) || "Quá hạn".equals(tt)) {
                    no++;
                    billModel.addRow(new Object[]{b.getMaHoaDon(), b.getHoTenSV(), b.getKyHoaDon(), dinhdang.tien(b.getTongTien()), tt});
                }
            }
            luoi.removeAll();
            luoi.add(giaodien.theSo("Tổng sinh viên", String.valueOf(sv), giaodien.PRIMARY));
            luoi.add(giaodien.theSo("Tổng phòng", String.valueOf(phongs.size()), giaodien.PRIMARY));
            luoi.add(giaodien.theSo("Phòng còn chỗ", String.valueOf(trong), giaodien.XANH));
            luoi.add(giaodien.theSo("Phòng đã đầy", String.valueOf(day), giaodien.DO));
            luoi.add(giaodien.theSo("HĐ sắp hết hạn", String.valueOf(hetHan.size()), giaodien.VANG));
            luoi.add(giaodien.theSo("Khoản chưa thu", String.valueOf(no), giaodien.DO));
            luoi.revalidate();
            luoi.repaint();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private DefaultTableModel bang(String... cot) {
        return new DefaultTableModel(cot, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
    }

    private JPanel khung(String tieuDe, JTable table) {
        JPanel p = new JPanel(new BorderLayout(0, 6));
        p.setOpaque(false);
        JLabel lb = new JLabel(tieuDe);
        lb.setFont(giaodien.FONT_DAM);
        p.add(lb, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }
}
