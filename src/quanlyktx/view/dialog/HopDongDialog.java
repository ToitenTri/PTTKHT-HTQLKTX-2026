package quanlyktx.view.dialog;

import quanlyktx.model.Phong;
import quanlyktx.model.SinhVien;
import quanlyktx.service.qlhopdong;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class HopDongDialog extends JDialog {
    private boolean xong;
    private final JComboBox<SinhVien> sv = new JComboBox<>();
    private final JComboBox<Phong> phong = new JComboBox<>();
    private final JTextField batDau = new JTextField(dinhdang.dinhdangngay(LocalDate.now()));
    private final JTextField ketThuc = new JTextField(dinhdang.dinhdangngay(LocalDate.now().plusMonths(5)));
    private final JTextField coc = new JTextField();

    private final List<Phong> tatCaPhong;

    public HopDongDialog(Window owner, List<SinhVien> sinhViens, List<Phong> phongs) {
        super(owner, "Lập hợp đồng mới", ModalityType.APPLICATION_MODAL);
        this.tatCaPhong = phongs;
        for (SinhVien s : sinhViens) sv.addItem(s);
        sv.addActionListener(e -> locPhongTheoGioiTinh());
        sv.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel lb = new JLabel(value == null ? "" : value.getMaSV() + " - " + value.getHoTen() + " (" + value.getGioiTinh() + ")");
            if (isSelected) lb.setBackground(list.getSelectionBackground());
            lb.setOpaque(true);
            return lb;
        });
        locPhongTheoGioiTinh();
        phong.addActionListener(e -> {
            Phong p = (Phong) phong.getSelectedItem();
            if (p != null) coc.setText(String.valueOf((long) p.getDonGiaPhong()));
        });
        if (phong.getItemCount() > 0) phong.setSelectedIndex(0);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        form.add(new JLabel("Sinh viên")); form.add(sv);
        form.add(new JLabel("Phòng")); form.add(phong);
        form.add(new JLabel("Ngày bắt đầu")); form.add(batDau);
        form.add(new JLabel("Ngày kết thúc")); form.add(ketThuc);
        form.add(new JLabel("Tiền cọc")); form.add(coc);
        JButton luu = new JButton("Lập hợp đồng");
        JButton huy = new JButton("Hủy");
        luu.addActionListener(e -> luu());
        huy.addActionListener(e -> dispose());
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        nut.add(huy);
        nut.add(luu);
        add(form, BorderLayout.CENTER);
        add(nut, BorderLayout.SOUTH);
        pack();
        setMinimumSize(new Dimension(520, 280));
        setLocationRelativeTo(owner);
    }

    private void locPhongTheoGioiTinh() {
        SinhVien s = (SinhVien) sv.getSelectedItem();
        Object dangChon = phong.getSelectedItem();
        phong.removeAllItems();
        for (Phong p : tatCaPhong) {
            if (s != null && p.getGioiTinhKhu() != null && !p.getGioiTinhKhu().equalsIgnoreCase(s.getGioiTinh())) continue;
            phong.addItem(p);
        }
        if (dangChon != null) phong.setSelectedItem(dangChon);
        if (phong.getSelectedItem() == null && phong.getItemCount() > 0) phong.setSelectedIndex(0);
        Phong chon = (Phong) phong.getSelectedItem();
        if (chon != null) coc.setText(String.valueOf((long) chon.getDonGiaPhong()));
    }

    private void luu() {
        SinhVien s = (SinhVien) sv.getSelectedItem();
        Phong p = (Phong) phong.getSelectedItem();
        if (s == null || p == null) {
            JOptionPane.showMessageDialog(this, "Chọn sinh viên và phòng.");
            return;
        }
        LocalDate bd = dinhdang.chuanngay(batDau.getText());
        LocalDate kt = dinhdang.chuanngay(ketThuc.getText());
        double tien;
        try {
            tien = Double.parseDouble(coc.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Tiền cọc không hợp lệ.");
            return;
        }
        if (!giaodien.xacNhan(this, "Lập hợp đồng cho " + s.getHoTen() + " tại " + p.getMaPhong() + "?")) return;
        try {
            new qlhopdong().lapMoi(s.getMaSV(), p.getMaPhong(), bd, kt, tien);
            xong = true;
            dispose();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    public boolean isXong() { return xong; }
}
