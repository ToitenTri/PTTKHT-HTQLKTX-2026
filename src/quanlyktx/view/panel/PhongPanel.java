package quanlyktx.view.panel;

import quanlyktx.dao.daokhunha;
import quanlyktx.dao.daoloaiphong;
import quanlyktx.dao.daophong;
import quanlyktx.model.KhuNha;
import quanlyktx.model.LoaiPhong;
import quanlyktx.model.Phong;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;
import quanlyktx.view.dialog.PhongDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PhongPanel extends JPanel implements LamMoi {
    private final daophong dao = new daophong();
    private final JTextField tuKhoa = new JTextField(12);
    private final JComboBox<String> cbKhu = new JComboBox<>(new String[]{"Tất cả"});
    private final JComboBox<String> cbTang = new JComboBox<>(new String[]{"Tất cả", "1", "2", "3", "4", "5"});
    private final JComboBox<String> cbLoai = new JComboBox<>(new String[]{"Tất cả"});
    private final JComboBox<String> cbGioi = new JComboBox<>(new String[]{"Tất cả", "Nam", "Nữ"});
    private final JComboBox<String> cbTT = new JComboBox<>(new String[]{"Tất cả", "Còn chỗ", "Gần đầy", "Đầy", "Đang sửa chữa", "Ngừng sử dụng"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Mã", "Tên", "Khu", "Giới tính", "Tầng", "Loại", "Ở/Sức chứa", "Đơn giá", "Tình trạng"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final ArrayList<Phong> ds = new ArrayList<>();
    private ArrayList<KhuNha> khus = new ArrayList<>();
    private ArrayList<LoaiPhong> loais = new ArrayList<>();

    public PhongPanel() {
        setLayout(new BorderLayout(0, 8));
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JPanel loc = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        loc.setOpaque(false);
        loc.add(new JLabel("Tìm")); loc.add(tuKhoa);
        loc.add(new JLabel("Khu")); loc.add(cbKhu);
        loc.add(new JLabel("Tầng")); loc.add(cbTang);
        loc.add(new JLabel("Loại")); loc.add(cbLoai);
        loc.add(new JLabel("Giới tính")); loc.add(cbGioi);
        loc.add(new JLabel("Trạng thái")); loc.add(cbTT);
        JButton tim = new JButton("Lọc");
        tim.addActionListener(e -> lamMoi());
        loc.add(tim);
        JLabel t = new JLabel("Quản lý phòng ở");
        t.setFont(giaodien.FONT_TIEU_DE);
        JPanel tren = new JPanel(new BorderLayout());
        tren.setOpaque(false);
        tren.add(t, BorderLayout.NORTH);
        tren.add(loc, BorderLayout.SOUTH);
        giaodien.bang(table);
        giaodien.toMauCot(table, 8);

        JPanel chuThich = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        chuThich.setOpaque(false);
        chuThich.add(mau("Còn chỗ", giaodien.XANH));
        chuThich.add(mau("Gần đầy (≥ 75%)", giaodien.VANG));
        chuThich.add(mau("Đầy", giaodien.DO));
        chuThich.add(mau("Sửa chữa / ngừng", giaodien.XAM));

        JPanel nut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nut.setOpaque(false);
        nut.add(nút("Thêm", this::them));
        nut.add(nút("Sửa", this::sua));
        nut.add(nút("Xóa", this::xoa));
        nut.add(nút("Làm mới", this::lamMoi));
        JPanel duoi = new JPanel(new BorderLayout());
        duoi.setOpaque(false);
        duoi.add(chuThich, BorderLayout.NORTH);
        duoi.add(nut, BorderLayout.SOUTH);
        add(tren, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(duoi, BorderLayout.SOUTH);
    }

    private JLabel mau(String ten, Color c) {
        JLabel lb = new JLabel(ten);
        lb.setForeground(c);
        lb.setFont(giaodien.FONT_DAM);
        return lb;
    }

    private JButton nút(String ten, Runnable r) {
        JButton b = new JButton(ten);
        b.addActionListener(e -> r.run());
        return b;
    }

    @Override
    public void lamMoi() {
        try {
            if (khus.isEmpty()) {
                khus = new daokhunha().layTatCa();
                loais = new daoloaiphong().layTatCa();
                for (KhuNha k : khus) cbKhu.addItem(k.getMaKhu());
                for (LoaiPhong l : loais) cbLoai.addItem(l.getMaLoaiPhong());
            }
            int tang = "Tất cả".equals(cbTang.getSelectedItem()) ? 0 : Integer.parseInt(cbTang.getSelectedItem().toString());
            ds.clear();
            ds.addAll(dao.timKiem(tuKhoa.getText(), cbKhu.getSelectedItem().toString(), tang,
                    cbLoai.getSelectedItem().toString(), cbGioi.getSelectedItem().toString(), cbTT.getSelectedItem().toString()));
            model.setRowCount(0);
            for (Phong p : ds) {
                model.addRow(new Object[]{p.getMaPhong(), p.getTenPhong(), p.getTenKhu(), p.getGioiTinhKhu(), p.getTang(),
                        p.getTenLoaiPhong(), p.getSoDangO() + "/" + p.getSucChua(), dinhdang.tien(p.getDonGiaPhong()), p.getTinhTrangHienThi()});
            }
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private Phong dangChon() {
        int v = table.getSelectedRow();
        if (v < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một phòng.");
            return null;
        }
        return ds.get(table.convertRowIndexToModel(v));
    }

    private void them() {
        mo(null);
    }

    private void sua() {
        Phong p = dangChon();
        if (p != null) mo(p);
    }

    private void mo(Phong cu) {
        try {
            if (khus.isEmpty()) lamMoi();
            PhongDialog d = new PhongDialog(SwingUtilities.getWindowAncestor(this), cu, khus, loais);
            d.setVisible(true);
            Phong p = d.getKetQua();
            if (p == null) return;
            if (cu == null) dao.them(p);
            else dao.sua(p);
            giaodien.baoOk(this, cu == null ? "Đã thêm phòng." : "Đã cập nhật phòng.");
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void xoa() {
        Phong p = dangChon();
        if (p == null) return;
        try {
            if (dao.coGiaoDich(p.getMaPhong())) {
                JOptionPane.showMessageDialog(this, "Phòng đã phát sinh hợp đồng, chỉ số hoặc vi phạm, không xóa được.");
                return;
            }
            if (!giaodien.xacNhan(this, "Xóa phòng " + p.getMaPhong() + "?")) return;
            dao.xoa(p.getMaPhong());
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
