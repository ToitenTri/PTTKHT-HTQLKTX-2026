package quanlyktx.view.dialog;

import quanlyktx.model.KhuNha;
import quanlyktx.model.LoaiPhong;
import quanlyktx.model.Phong;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PhongDialog extends JDialog {
    private Phong ketQua;
    private final JTextField ma = new JTextField();
    private final JComboBox<KhuNha> khu = new JComboBox<>();
    private final JComboBox<LoaiPhong> loai = new JComboBox<>();
    private final JTextField ten = new JTextField();
    private final JTextField tang = new JTextField("1");
    private final JComboBox<String> tt = new JComboBox<>(new String[]{"Còn chỗ", "Đầy", "Đang sửa chữa", "Ngừng sử dụng"});

    public PhongDialog(Window owner, Phong cu, List<KhuNha> khus, List<LoaiPhong> loais) {
        super(owner, cu == null ? "Thêm phòng" : "Sửa phòng", ModalityType.APPLICATION_MODAL);
        for (KhuNha k : khus) khu.addItem(k);
        for (LoaiPhong l : loais) loai.addItem(l);
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        form.add(new JLabel("Mã phòng")); form.add(ma);
        form.add(new JLabel("Khu nhà")); form.add(khu);
        form.add(new JLabel("Loại phòng")); form.add(loai);
        form.add(new JLabel("Tên phòng")); form.add(ten);
        form.add(new JLabel("Tầng")); form.add(tang);
        form.add(new JLabel("Tình trạng")); form.add(tt);
        if (cu != null) {
            ma.setText(cu.getMaPhong());
            ma.setEditable(false);
            ten.setText(cu.getTenPhong());
            tang.setText(String.valueOf(cu.getTang()));
            tt.setSelectedItem(cu.getTinhTrangPhong());
            chonKhu(cu.getMaKhu());
            chonLoai(cu.getMaLoaiPhong());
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
        setMinimumSize(new Dimension(420, 280));
        setLocationRelativeTo(owner);
    }

    private void chonKhu(String maKhu) {
        for (int i = 0; i < khu.getItemCount(); i++) {
            if (khu.getItemAt(i).getMaKhu().equals(maKhu)) khu.setSelectedIndex(i);
        }
    }

    private void chonLoai(String maLoai) {
        for (int i = 0; i < loai.getItemCount(); i++) {
            if (loai.getItemAt(i).getMaLoaiPhong().equals(maLoai)) loai.setSelectedIndex(i);
        }
    }

    private void luu() {
        if (ma.getText().isBlank() || ten.getText().isBlank() || khu.getSelectedItem() == null || loai.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Nhập đủ mã, tên, khu và loại phòng.");
            return;
        }
        int t;
        try {
            t = Integer.parseInt(tang.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Tầng phải là số nguyên.");
            return;
        }
        if (t < 1) {
            JOptionPane.showMessageDialog(this, "Tầng phải lớn hơn 0.");
            return;
        }
        Phong p = new Phong(ma.getText().trim(), ((KhuNha) khu.getSelectedItem()).getMaKhu(),
                ((LoaiPhong) loai.getSelectedItem()).getMaLoaiPhong(), ten.getText().trim(),
                tt.getSelectedItem().toString(), t);
        ketQua = p;
        dispose();
    }

    public Phong getKetQua() { return ketQua; }
}
