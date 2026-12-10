package quanlyktx.view.panel;

import quanlyktx.dao.daohoadon;
import quanlyktx.dao.daophong;
import quanlyktx.model.HoaDon;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;
import quanlyktx.util.xuatcsv;
import quanlyktx.view.dialog.LapHoaDonDialog;
import quanlyktx.config.Session;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class ThuPhiPanel extends JPanel implements LamMoi {
    private final daohoadon dao = new daohoadon();
    private final JTextField tuKhoa = new JTextField(14);
    private final JComboBox<String> cbKy = new JComboBox<>(new String[]{"Tất cả"});
    private final JComboBox<String> cbTT = new JComboBox<>(new String[]{"Tất cả", "Chưa thanh toán", "Quá hạn", "Đã thanh toán"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Mã HĐơn", "Kỳ", "Mã SV", "Họ tên", "Phòng", "Tiền phòng", "Điện", "Nước", "Đền bù", "Tổng", "Hạn nộp", "Trạng thái"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final ArrayList<HoaDon> ds = new ArrayList<>();
    private boolean daNapKy;

    public ThuPhiPanel() {
        setLayout(new BorderLayout(0, 8));
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel t = new JLabel("Hóa đơn và thu phí");
        t.setFont(giaodien.FONT_TIEU_DE);
        JPanel loc = new JPanel(new FlowLayout(FlowLayout.LEFT));
        loc.setOpaque(false);
        loc.add(new JLabel("Tìm")); loc.add(tuKhoa);
        loc.add(new JLabel("Kỳ")); loc.add(cbKy);
        loc.add(new JLabel("Trạng thái")); loc.add(cbTT);
        JButton locBtn = new JButton("Lọc");
        locBtn.addActionListener(e -> lamMoi());
        loc.add(locBtn);
        JPanel tren = new JPanel(new BorderLayout());
        tren.setOpaque(false);
        tren.add(t, BorderLayout.NORTH);
        tren.add(loc, BorderLayout.SOUTH);
        giaodien.bang(table);
        giaodien.toMauCot(table, 11);
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nut.setOpaque(false);
        nut.add(nút("Lập hóa đơn phòng", this::lap));
        nut.add(nút("Xác nhận thanh toán", this::thu));
        nut.add(nút("Xuất CSV", this::xuat));
        nut.add(nút("Làm mới", this::lamMoi));
        add(tren, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(nut, BorderLayout.SOUTH);
    }

    private JButton nút(String ten, Runnable r) {
        JButton b = new JButton(ten);
        b.addActionListener(e -> r.run());
        return b;
    }

    @Override
    public void lamMoi() {
        try {
            if (!daNapKy) {
                for (String k : dao.danhSachKy()) cbKy.addItem(k);
                daNapKy = true;
            }
            ds.clear();
            ds.addAll(dao.timKiem(tuKhoa.getText(), cbKy.getSelectedItem().toString(), cbTT.getSelectedItem().toString()));
            model.setRowCount(0);
            for (HoaDon h : ds) {
                model.addRow(new Object[]{h.getMaHoaDon(), h.getKyHoaDon(), h.getMaSV(), h.getHoTenSV(), h.getMaPhong(),
                        dinhdang.tien(h.getTienPhong()), dinhdang.tien(h.getTienDien()), dinhdang.tien(h.getTienNuoc()),
                        dinhdang.tien(h.getTienDenBu()), dinhdang.tien(h.getTongTien()),
                        dinhdang.dinhdangngay(h.getHanNop()), h.getTrangThaiThanhToan()});
            }
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void lap() {
        try {
            LapHoaDonDialog d = new LapHoaDonDialog(SwingUtilities.getWindowAncestor(this), new daophong().layTatCa());
            d.setVisible(true);
            if (d.isXong()) {
                daNapKy = false;
                cbKy.removeAllItems();
                cbKy.addItem("Tất cả");
                lamMoi();
            }
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void thu() {
        int v = table.getSelectedRow();
        if (v < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một hóa đơn.");
            return;
        }
        HoaDon h = ds.get(table.convertRowIndexToModel(v));
        if ("Đã thanh toán".equals(h.getTrangThaiThanhToan())) {
            JOptionPane.showMessageDialog(this, "Hóa đơn đã thanh toán.");
            return;
        }
        JComboBox<String> ht = new JComboBox<>(new String[]{"Tiền mặt", "Chuyển khoản BIDV", "Chuyển khoản Vietcombank", "Viettel Money"});
        if (JOptionPane.showConfirmDialog(this, ht, "Hình thức thanh toán", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        try {
            String maNV = Session.getMaNV() == null ? "NV04" : Session.getMaNV();
            if (!dao.xacNhan(h.getMaHoaDon(), ht.getSelectedItem().toString(), maNV)) {
                JOptionPane.showMessageDialog(this, "Không cập nhật được hóa đơn.");
                return;
            }
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void xuat() {
        JFileChooser ch = new JFileChooser();
        ch.setSelectedFile(new File("hoa-don.csv"));
        if (ch.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            xuatcsv.xuatbang(table, ch.getSelectedFile());
            giaodien.baoOk(this, "Đã xuất file CSV.");
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
