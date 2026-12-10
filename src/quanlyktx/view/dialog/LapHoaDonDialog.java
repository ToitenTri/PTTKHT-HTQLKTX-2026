package quanlyktx.view.dialog;

import quanlyktx.dao.daochiso;
import quanlyktx.model.ChiSoDienNuoc;
import quanlyktx.model.Phong;
import quanlyktx.service.tinhphi;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LapHoaDonDialog extends JDialog {
    private boolean xong;
    private final JComboBox<Phong> phong = new JComboBox<>();
    private final JTextField ky = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("MM/yyyy")));
    private final JComboBox<String> soThang = new JComboBox<>(new String[]{"0 - chỉ điện nước", "1 - một tháng tiền phòng", "5 - cả học kỳ"});
    private final JComboBox<String> chiSo = new JComboBox<>();
    private final JTextField denBu = new JTextField("0");
    private final JTextField han = new JTextField(dinhdang.dinhdangngay(LocalDate.now().plusDays(7)));
    private final JTextArea xem = new JTextArea(6, 28);
    private final ArrayList<ChiSoDienNuoc> tatCa = new ArrayList<>();

    public LapHoaDonDialog(Window owner, List<Phong> phongs) {
        super(owner, "Lập hóa đơn theo phòng", ModalityType.APPLICATION_MODAL);
        for (Phong p : phongs) phong.addItem(p);
        try {
            tatCa.addAll(new daochiso().timKiem("Tất cả", 0, 0));
        } catch (Exception ex) {
            giaodien.baoLoi(owner, ex);
        }
        phong.addActionListener(e -> napChiSo());
        napChiSo();
        xem.setEditable(false);
        xem.setFont(giaodien.FONT);
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        form.add(new JLabel("Phòng")); form.add(phong);
        form.add(new JLabel("Kỳ hóa đơn")); form.add(ky);
        form.add(new JLabel("Số tháng tiền phòng")); form.add(soThang);
        form.add(new JLabel("Chỉ số")); form.add(chiSo);
        form.add(new JLabel("Tiền đền bù / SV")); form.add(denBu);
        form.add(new JLabel("Hạn nộp")); form.add(han);
        JButton truoc = new JButton("Xem trước");
        JButton lap = new JButton("Lập hóa đơn");
        JButton huy = new JButton("Đóng");
        truoc.addActionListener(e -> xemTruoc());
        lap.addActionListener(e -> lap());
        huy.addActionListener(e -> dispose());
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        nut.add(truoc);
        nut.add(huy);
        nut.add(lap);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(xem), BorderLayout.CENTER);
        add(nut, BorderLayout.SOUTH);
        setSize(560, 420);
        setLocationRelativeTo(owner);
    }

    private void napChiSo() {
        chiSo.removeAllItems();
        chiSo.addItem("(Không thu điện nước)");
        Phong p = (Phong) phong.getSelectedItem();
        if (p == null) return;
        for (ChiSoDienNuoc cs : tatCa) {
            if (p.getMaPhong().equals(cs.getMaPhong())) {
                chiSo.addItem(cs.getMaChiSo() + " - " + cs.getThang() + "/" + cs.getNam());
            }
        }
        if (chiSo.getItemCount() > 1) chiSo.setSelectedIndex(1);
    }

    private String maChiSo() {
        String s = chiSo.getSelectedItem() == null ? "" : chiSo.getSelectedItem().toString();
        if (s.startsWith("(")) return null;
        return s.split(" ")[0];
    }

    private int thang() {
        return Integer.parseInt(soThang.getSelectedItem().toString().substring(0, 1));
    }

    private void xemTruoc() {
        Phong p = (Phong) phong.getSelectedItem();
        if (p == null) return;
        try {
            tinhphi.Chia c = new tinhphi().xemTruoc(p.getMaPhong(), maChiSo());
            xem.setText("Số sinh viên đang ở: " + c.soSV
                    + "\nĐiện tiêu thụ: " + c.dienTieuThu + " kWh, vượt định mức: " + c.dienVuot
                    + " kWh\nTiền điện phòng: " + dinhdang.tien(c.tienDienPhong) + "  →  " + dinhdang.tien(c.tienDienSV) + "/SV"
                    + "\nNước tiêu thụ: " + c.nuocTieuThu + " m³, vượt định mức: " + c.nuocVuot
                    + " m³\nTiền nước phòng: " + dinhdang.tien(c.tienNuocPhong) + "  →  " + dinhdang.tien(c.tienNuocSV) + "/SV"
                    + "\nTiền phòng = đơn giá áp dụng × " + thang() + " tháng × (1 - % miễn giảm).");
        } catch (Exception ex) {
            xem.setText(ex.getMessage() == null ? "Không xem trước được." : ex.getMessage());
        }
    }

    private void lap() {
        Phong p = (Phong) phong.getSelectedItem();
        if (p == null) return;
        LocalDate hanNop = dinhdang.chuanngay(han.getText());
        double bu;
        try {
            bu = Double.parseDouble(denBu.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Tiền đền bù không hợp lệ.");
            return;
        }
        if (!giaodien.xacNhan(this, "Lập hóa đơn cho mọi hợp đồng hiệu lực của phòng " + p.getMaPhong() + "?")) return;
        try {
            int n = new tinhphi().lapTheoPhong(p.getMaPhong(), ky.getText(), maChiSo(), thang(), bu, hanNop);
            xong = true;
            giaodien.baoOk(this, "Đã lập " + n + " hóa đơn.");
            dispose();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    public boolean isXong() { return xong; }
}
