package quanlyktx.view.panel;

import quanlyktx.dao.daochiso;
import quanlyktx.dao.daoloaiphong;
import quanlyktx.dao.daophong;
import quanlyktx.model.ChiSoDienNuoc;
import quanlyktx.model.LoaiPhong;
import quanlyktx.model.Phong;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;
import quanlyktx.view.dialog.ChiSoDienNuocDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class DienNuocPanel extends JPanel implements LamMoi {
    private final daochiso dao = new daochiso();
    private final JComboBox<String> cbPhong = new JComboBox<>(new String[]{"Tất cả"});
    private final JComboBox<String> cbThang = new JComboBox<>(new String[]{"Tất cả", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"});
    private final JTextField nam = new JTextField(6);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Mã", "Phòng", "Tháng", "Điện cũ", "Điện mới", "Tiêu thụ", "Vượt ĐM", "Nước cũ", "Nước mới", "Tiêu thụ nước", "Vượt nước"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final ArrayList<ChiSoDienNuoc> ds = new ArrayList<>();
    private boolean daNap;

    public DienNuocPanel() {
        setLayout(new BorderLayout(0, 8));
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel t = new JLabel("Chỉ số điện nước");
        t.setFont(giaodien.FONT_TIEU_DE);
        JPanel loc = new JPanel(new FlowLayout(FlowLayout.LEFT));
        loc.setOpaque(false);
        loc.add(new JLabel("Phòng")); loc.add(cbPhong);
        loc.add(new JLabel("Tháng")); loc.add(cbThang);
        loc.add(new JLabel("Năm")); loc.add(nam);
        JButton locBtn = new JButton("Lọc");
        locBtn.addActionListener(e -> lamMoi());
        loc.add(locBtn);
        JPanel tren = new JPanel(new BorderLayout());
        tren.setOpaque(false);
        tren.add(t, BorderLayout.NORTH);
        tren.add(loc, BorderLayout.SOUTH);
        giaodien.bang(table);
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nut.setOpaque(false);
        nut.add(nút("Ghi chỉ số", this::them));
        nut.add(nút("Xóa", this::xoa));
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
            ArrayList<Phong> phongs = new daophong().layTatCa();
            if (!daNap) {
                for (Phong p : phongs) cbPhong.addItem(p.getMaPhong());
                daNap = true;
            }
            HashMap<String, Phong> mapP = new HashMap<>();
            HashMap<String, LoaiPhong> mapL = new HashMap<>();
            for (Phong p : phongs) mapP.put(p.getMaPhong(), p);
            for (LoaiPhong l : new daoloaiphong().layTatCa()) mapL.put(l.getMaLoaiPhong(), l);
            Integer thang = "Tất cả".equals(cbThang.getSelectedItem()) ? 0 : Integer.parseInt(cbThang.getSelectedItem().toString());
            Integer y = nam.getText().isBlank() ? 0 : Integer.parseInt(nam.getText().trim());
            ds.clear();
            ds.addAll(dao.timKiem(cbPhong.getSelectedItem().toString(), thang, y));
            model.setRowCount(0);
            for (ChiSoDienNuoc cs : ds) {
                double vuotD = 0;
                double vuotN = 0;
                Phong p = mapP.get(cs.getMaPhong());
                if (p != null && p.getSoDangO() > 0) {
                    LoaiPhong l = mapL.get(p.getMaLoaiPhong());
                    if (l != null) {
                        vuotD = Math.max(0, cs.getDienTieuThu() - p.getSoDangO() * dinhdang.so(l.getDinhMucDien()));
                        vuotN = Math.max(0, cs.getNuocTieuThu() - p.getSoDangO() * dinhdang.so(l.getDinhMucNuoc()));
                    }
                }
                model.addRow(new Object[]{cs.getMaChiSo(), cs.getMaPhong(), cs.getThang() + "/" + cs.getNam(),
                        cs.getChiSoDienCu(), cs.getChiSoDienMoi(), cs.getDienTieuThu(), vuotD,
                        cs.getChiSoNuocCu(), cs.getChiSoNuocMoi(), cs.getNuocTieuThu(), vuotN});
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Năm phải là số.");
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void them() {
        try {
            ChiSoDienNuocDialog d = new ChiSoDienNuocDialog(SwingUtilities.getWindowAncestor(this), new daophong().layTatCa());
            d.setVisible(true);
            if (d.isXong()) lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void xoa() {
        int v = table.getSelectedRow();
        if (v < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một chỉ số.");
            return;
        }
        ChiSoDienNuoc cs = ds.get(table.convertRowIndexToModel(v));
        try {
            if (dao.biHoaDon(cs.getMaChiSo())) {
                JOptionPane.showMessageDialog(this, "Chỉ số đã được dùng để lập hóa đơn, không xóa được.");
                return;
            }
            if (!giaodien.xacNhan(this, "Xóa chỉ số " + cs.getMaChiSo() + "?")) return;
            dao.xoa(cs.getMaChiSo());
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
