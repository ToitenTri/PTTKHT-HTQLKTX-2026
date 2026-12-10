package quanlyktx.view.dialog;

import quanlyktx.model.SinhVien;
import quanlyktx.util.dinhdang;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class SinhVienDialog extends JDialog {
    private SinhVien ketQua;
    private final JTextField ma = new JTextField();
    private final JTextField ho = new JTextField();
    private final JTextField ten = new JTextField();
    private final JTextField ngay = new JTextField();
    private final JComboBox<String> gioi = new JComboBox<>(new String[]{"Nam", "Nữ"});
    private final JTextField cccd = new JTextField();
    private final JTextField sdt = new JTextField();
    private final JTextField email = new JTextField();
    private final JTextField lop = new JTextField();
    private final JTextField khoa = new JTextField();
    private final JTextField diachi = new JTextField();
    private final JTextField uutien = new JTextField();
    private final JTextField tyle = new JTextField("0");

    public SinhVienDialog(Window owner, SinhVien cu) {
        super(owner, cu == null ? "Thêm sinh viên" : "Sửa sinh viên", ModalityType.APPLICATION_MODAL);
        boolean sua = cu != null;
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        form.add(new JLabel("Mã SV")); form.add(ma);
        form.add(new JLabel("Họ đệm")); form.add(ho);
        form.add(new JLabel("Tên")); form.add(ten);
        form.add(new JLabel("Ngày sinh (dd/MM/yyyy)")); form.add(ngay);
        form.add(new JLabel("Giới tính")); form.add(gioi);
        form.add(new JLabel("CCCD")); form.add(cccd);
        form.add(new JLabel("Số điện thoại")); form.add(sdt);
        form.add(new JLabel("Email")); form.add(email);
        form.add(new JLabel("Lớp")); form.add(lop);
        form.add(new JLabel("Khoa")); form.add(khoa);
        form.add(new JLabel("Địa chỉ")); form.add(diachi);
        form.add(new JLabel("Đối tượng ưu tiên")); form.add(uutien);
        form.add(new JLabel("% miễn giảm")); form.add(tyle);
        if (sua) {
            ma.setText(cu.getMaSV());
            ma.setEditable(false);
            ho.setText(cu.getHoDem());
            ten.setText(cu.getTen());
            ngay.setText(dinhdang.dinhdangngay(cu.getNgaySinh()));
            gioi.setSelectedItem(cu.getGioiTinh());
            cccd.setText(cu.getCccd());
            sdt.setText(cu.getSoDienThoai());
            email.setText(cu.getEmail());
            lop.setText(cu.getLop());
            khoa.setText(cu.getKhoa());
            diachi.setText(cu.getDiaChi());
            uutien.setText(cu.getDoiTuongUuTien() == null ? "" : cu.getDoiTuongUuTien());
            tyle.setText(String.valueOf(cu.getTyLeMienGiam()));
        }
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
        setLocationRelativeTo(owner);
    }

    private void luu() {
        if (ma.getText().isBlank() || ho.getText().isBlank() || ten.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Nhập mã, họ đệm và tên.");
            return;
        }
        LocalDate ns = null;
        if (!ngay.getText().isBlank()) {
            ns = dinhdang.chuanngay(ngay.getText());
            if (ns == null) {
                JOptionPane.showMessageDialog(this, "Ngày sinh không đúng định dạng dd/MM/yyyy.");
                return;
            }
        }
        if (!dinhdang.socccd(cccd.getText())) {
            JOptionPane.showMessageDialog(this, "CCCD phải gồm 9 hoặc 12 chữ số.");
            return;
        }
        if (!dinhdang.sodienthoai(sdt.getText())) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải gồm 10 số, bắt đầu bằng 0.");
            return;
        }
        if (!dinhdang.dcemail(email.getText())) {
            JOptionPane.showMessageDialog(this, "Email không hợp lệ.");
            return;
        }
        double mg;
        try {
            mg = Double.parseDouble(tyle.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "% miễn giảm phải là số.");
            return;
        }
        if (mg < 0 || mg > 100) {
            JOptionPane.showMessageDialog(this, "% miễn giảm phải từ 0 đến 100.");
            return;
        }
        SinhVien sv = new SinhVien(ma.getText().trim(), ho.getText().trim(), ten.getText().trim(),
                ns == null ? null : java.sql.Date.valueOf(ns),
                gioi.getSelectedItem().toString(), cccd.getText().trim(), sdt.getText().trim(), email.getText().trim(),
                lop.getText().trim(), khoa.getText().trim(), diachi.getText().trim(),
                uutien.getText().isBlank() ? null : uutien.getText().trim(), BigDecimal.valueOf(mg));
        ketQua = sv;
        dispose();
    }

    public SinhVien getKetQua() { return ketQua; }
}
