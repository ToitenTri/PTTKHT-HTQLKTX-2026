package quanlyktx.view.dialog;

import quanlyktx.dao.daochiso;
import quanlyktx.model.ChiSoDienNuoc;
import quanlyktx.model.Phong;
import quanlyktx.service.tinhphi;
import quanlyktx.util.giaodien;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class ChiSoDienNuocDialog extends JDialog {
    private boolean xong;
    private final JComboBox<Phong> phong = new JComboBox<>();
    private final JTextField thang = new JTextField(String.valueOf(LocalDate.now().getMonthValue()));
    private final JTextField nam = new JTextField(String.valueOf(LocalDate.now().getYear()));
    private final JTextField dienCu = new JTextField("0");
    private final JTextField dienMoi = new JTextField();
    private final JTextField nuocCu = new JTextField("0");
    private final JTextField nuocMoi = new JTextField();
    private final JTextField giaDien = new JTextField("3000");
    private final JTextField giaNuoc = new JTextField("10000");

    public ChiSoDienNuocDialog(Window owner, List<Phong> ds) {
        super(owner, "Ghi chỉ số điện nước", ModalityType.APPLICATION_MODAL);
        for (Phong p : ds) phong.addItem(p);
        phong.addActionListener(e -> dienChiSoCu());
        dienChiSoCu();
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        form.add(new JLabel("Phòng")); form.add(phong);
        form.add(new JLabel("Tháng")); form.add(thang);
        form.add(new JLabel("Năm")); form.add(nam);
        form.add(new JLabel("Chỉ số điện cũ")); form.add(dienCu);
        form.add(new JLabel("Chỉ số điện mới")); form.add(dienMoi);
        form.add(new JLabel("Chỉ số nước cũ")); form.add(nuocCu);
        form.add(new JLabel("Chỉ số nước mới")); form.add(nuocMoi);
        form.add(new JLabel("Đơn giá điện (đ/kWh)")); form.add(giaDien);
        form.add(new JLabel("Đơn giá nước (đ/m³)")); form.add(giaNuoc);
        JButton luu = new JButton("Lưu");
        JButton huy = new JButton("Hủy");
        luu.addActionListener(e -> luu());
        huy.addActionListener(e -> dispose());
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        nut.add(huy);
        nut.add(luu);
        add(form, BorderLayout.CENTER);
        add(nut, BorderLayout.SOUTH);
        pack();
        setMinimumSize(new Dimension(460, 380));
        setLocationRelativeTo(owner);
    }

    private void dienChiSoCu() {
        Phong p = (Phong) phong.getSelectedItem();
        if (p == null) return;
        try {
            ChiSoDienNuoc cu = new daochiso().moiNhat(p.getMaPhong());
            if (cu != null) {
                dienCu.setText(so(cu.getChiSoDienMoi()));
                nuocCu.setText(so(cu.getChiSoNuocMoi()));
                int t = cu.getThang() == 12 ? 1 : cu.getThang() + 1;
                int n = cu.getThang() == 12 ? cu.getNam() + 1 : cu.getNam();
                thang.setText(String.valueOf(t));
                nam.setText(String.valueOf(n));
            }
        } catch (Exception ignored) {
        }
    }

    private String so(Number v) {
        if (v == null) return "";
        double n = v.doubleValue();
        return n == Math.rint(n) ? String.valueOf((long) n) : String.valueOf(n);
    }

    private void luu() {
        Phong p = (Phong) phong.getSelectedItem();
        if (p == null) return;
        try {
            ChiSoDienNuoc cs = new ChiSoDienNuoc();
            cs.setMaPhong(p.getMaPhong());
            cs.setThang(Integer.parseInt(thang.getText().trim()));
            cs.setNam(Integer.parseInt(nam.getText().trim()));
            cs.setChiSoDienCu(Double.parseDouble(dienCu.getText().trim()));
            cs.setChiSoDienMoi(Double.parseDouble(dienMoi.getText().trim()));
            cs.setChiSoNuocCu(Double.parseDouble(nuocCu.getText().trim()));
            cs.setChiSoNuocMoi(Double.parseDouble(nuocMoi.getText().trim()));
            cs.setDonGiaDien(Double.parseDouble(giaDien.getText().trim()));
            cs.setDonGiaNuoc(Double.parseDouble(giaNuoc.getText().trim()));
            new tinhphi().ghiChiSo(cs);
            xong = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Các chỉ số và đơn giá phải là số.");
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    public boolean isXong() { return xong; }
}
