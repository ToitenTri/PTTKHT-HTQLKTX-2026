package quanlyktx.view.panel;

import quanlyktx.dao.daosinhvien;
import quanlyktx.model.SinhVien;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;
import quanlyktx.view.dialog.SinhVienDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class SinhVienPanel extends JPanel implements LamMoi {
    private final daosinhvien dao = new daosinhvien();
    private final JTextField tuKhoa = new JTextField(16);
    private final JComboBox<String> cbKhoa = new JComboBox<>(new String[]{"Tất cả"});
    private final JComboBox<String> cbLop = new JComboBox<>(new String[]{"Tất cả"});
    private final JComboBox<String> cbTT = new JComboBox<>(new String[]{"Tất cả", "Đang ở", "Đã trả", "Chưa ở"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Mã SV", "Họ tên", "Giới tính", "Lớp", "Khoa", "SĐT", "% MG", "Nội trú"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final ArrayList<SinhVien> ds = new ArrayList<>();

    public SinhVienPanel() {
        setLayout(new BorderLayout(0, 8));
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel t = new JLabel("Quản lý sinh viên");
        t.setFont(giaodien.FONT_TIEU_DE);

        JPanel loc = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        loc.setOpaque(false);
        loc.add(new JLabel("Tìm"));
        loc.add(tuKhoa);
        loc.add(new JLabel("Khoa"));
        loc.add(cbKhoa);
        loc.add(new JLabel("Lớp"));
        loc.add(cbLop);
        loc.add(new JLabel("Nội trú"));
        loc.add(cbTT);
        JButton tim = new JButton("Lọc");
        tim.addActionListener(e -> lamMoi());
        loc.add(tim);

        JPanel tren = new JPanel(new BorderLayout());
        tren.setOpaque(false);
        tren.add(t, BorderLayout.NORTH);
        tren.add(loc, BorderLayout.SOUTH);

        giaodien.bang(table);
        giaodien.toMauCot(table, 7);
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nut.setOpaque(false);
        nut.add(nút("Thêm", this::them));
        nut.add(nút("Sửa", this::sua));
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
            if (cbKhoa.getItemCount() == 1) {
                for (String k : dao.layDanhSachKhoa()) cbKhoa.addItem(k);
                for (String l : dao.layDanhSachLop()) cbLop.addItem(l);
            }
            ds.clear();
            ds.addAll(dao.timKiem(tuKhoa.getText(), cbKhoa.getSelectedItem().toString(),
                    cbLop.getSelectedItem().toString(), cbTT.getSelectedItem().toString()));
            model.setRowCount(0);
            for (SinhVien sv : ds) {
                model.addRow(new Object[]{sv.getMaSV(), sv.getHoTen(), sv.getGioiTinh(), sv.getLop(), sv.getKhoa(),
                        sv.getSoDienThoai(), sv.getTyLeMienGiam(), sv.getTrangThaiNoiTru()});
            }
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private SinhVien dangChon() {
        int v = table.getSelectedRow();
        if (v < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một sinh viên.");
            return null;
        }
        return ds.get(table.convertRowIndexToModel(v));
    }

    private void them() {
        SinhVienDialog d = new SinhVienDialog(SwingUtilities.getWindowAncestor(this), null);
        d.setVisible(true);
        SinhVien sv = d.getKetQua();
        if (sv == null) return;
        try {
            dao.them(sv);
            cbKhoa.removeAllItems();
            cbKhoa.addItem("Tất cả");
            cbLop.removeAllItems();
            cbLop.addItem("Tất cả");
            giaodien.baoOk(this, "Đã thêm sinh viên.");
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void sua() {
        SinhVien cu = dangChon();
        if (cu == null) return;
        SinhVienDialog d = new SinhVienDialog(SwingUtilities.getWindowAncestor(this), cu);
        d.setVisible(true);
        SinhVien sv = d.getKetQua();
        if (sv == null) return;
        try {
            dao.sua(sv);
            giaodien.baoOk(this, "Đã cập nhật sinh viên.");
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void xoa() {
        SinhVien sv = dangChon();
        if (sv == null) return;
        try {
            if (dao.daCoGiaoDich(sv.getMaSV())) {
                JOptionPane.showMessageDialog(this, "Sinh viên đã có đăng ký, hợp đồng hoặc vi phạm, không xóa được.");
                return;
            }
            if (!giaodien.xacNhan(this, "Xóa sinh viên " + sv.getMaSV() + "?")) return;
            dao.xoa(sv.getMaSV());
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
