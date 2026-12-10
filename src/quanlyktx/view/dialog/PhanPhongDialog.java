package quanlyktx.view.dialog;

import quanlyktx.dao.daophong;
import quanlyktx.model.DangKy;
import quanlyktx.model.Phong;
import quanlyktx.service.xetduyet;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class PhanPhongDialog extends JDialog {
    private boolean xong;
    private final JComboBox<Phong> phong = new JComboBox<>();
    private final JTextField batDau = new JTextField(dinhdang.dinhdangngay(LocalDate.now()));
    private final JTextField ketThuc = new JTextField(dinhdang.dinhdangngay(LocalDate.now().plusMonths(5)));
    private final JTextField coc = new JTextField();

    public PhanPhongDialog(Window owner, DangKy dk) {
        super(owner, "Duyệt và phân phòng", ModalityType.APPLICATION_MODAL);
        try {
            for (Phong p : new daophong().phongConCho(dk.getGioiTinhSV())) phong.addItem(p);
        } catch (Exception ex) {
            giaodien.baoLoi(owner, ex);
        }
        phong.addActionListener(e -> dienCoc());
        dienCoc();

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        form.add(new JLabel("Sinh viên"));
        form.add(new JLabel(dk.getMaSV() + " - " + dk.getHoTenSV() + " (" + dk.getGioiTinhSV() + ")"));
        form.add(new JLabel("Phòng cùng giới tính"));
        form.add(phong);
        form.add(new JLabel("Ngày bắt đầu"));
        form.add(batDau);
        form.add(new JLabel("Ngày kết thúc"));
        form.add(ketThuc);
        form.add(new JLabel("Tiền cọc"));
        form.add(coc);
        if (phong.getItemCount() == 0) {
            form.add(new JLabel(""));
            form.add(new JLabel("Không còn phòng trống phù hợp."));
        }
        JButton luu = new JButton("Duyệt");
        JButton huy = new JButton("Hủy");
        luu.addActionListener(e -> {
            if (phong.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Không có phòng để phân.");
                return;
            }
            LocalDate bd = dinhdang.chuanngay(batDau.getText());
            LocalDate kt = dinhdang.chuanngay(ketThuc.getText());
            double tien;
            try {
                tien = Double.parseDouble(coc.getText().trim().replace(".", "").replace(",", ""));
            } catch (NumberFormatException ex) {
                try {
                    tien = Double.parseDouble(coc.getText().trim().replace(",", "."));
                } catch (NumberFormatException ex2) {
                    JOptionPane.showMessageDialog(this, "Tiền cọc không hợp lệ.");
                    return;
                }
            }
            if (!giaodien.xacNhan(this, "Duyệt đơn và lập hợp đồng cho " + dk.getHoTenSV() + "?")) return;
            try {
                new xetduyet().duyet(dk.getMaDK(), ((Phong) phong.getSelectedItem()).getMaPhong(), bd, kt, tien);
                xong = true;
                dispose();
            } catch (Exception ex) {
                giaodien.baoLoi(this, ex);
            }
        });
        huy.addActionListener(e -> dispose());
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        nut.add(huy);
        nut.add(luu);
        add(form, BorderLayout.CENTER);
        add(nut, BorderLayout.SOUTH);
        pack();
        setMinimumSize(new Dimension(480, 280));
        setLocationRelativeTo(owner);
    }

    private void dienCoc() {
        Phong p = (Phong) phong.getSelectedItem();
        if (p != null) coc.setText(String.valueOf((long) p.getDonGiaPhong()));
    }

    public boolean isXong() { return xong; }
}
