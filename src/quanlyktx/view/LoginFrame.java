package quanlyktx.view;

import quanlyktx.config.Session;
import quanlyktx.dao.daotaikhoan;
import quanlyktx.model.TaiKhoan;
import quanlyktx.util.giaodien;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField txtUser = new JTextField(18);
    private final JPasswordField txtPass = new JPasswordField(18);
    private final JComboBox<String> cbVai = new JComboBox<>(new String[]{
            "ADMIN — Lãnh đạo",
            "HOSO — Tổ hồ sơ",
            "THUNGAN — Thu ngân",
            "SINHVIEN — Sinh viên"
    });

    public LoginFrame() {
        setTitle("Đăng nhập - KTX HAU");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(460, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        ImageIcon appIcon = giaodien.taiIcon("logo.png", 64, 64);
        if (appIcon != null) setIconImage(appIcon.getImage());

        JPanel nen = new JPanel(new GridBagLayout());
        nen.setBackground(giaodien.SIDEBAR);

        JPanel the = new JPanel();
        the.setLayout(new BoxLayout(the, BoxLayout.Y_AXIS));
        the.setBackground(Color.WHITE);
        the.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        the.setPreferredSize(new Dimension(380, 520));

        JLabel logoLabel = new JLabel();
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        ImageIcon logo = giaodien.taiIcon("logo.png", 72, 72);
        if (logo != null) logoLabel.setIcon(logo);
        logoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));

        JLabel tieuDe = new JLabel("<html><div style='text-align:center'>HỆ THỐNG QUẢN LÝ<br>KÝ TÚC XÁ SINH VIÊN<br>KTX HAU</div></html>", SwingConstants.CENTER);
        tieuDe.setFont(giaodien.FONT_TIEU_DE);
        tieuDe.setAlignmentX(Component.LEFT_ALIGNMENT);
        tieuDe.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        JLabel goiY = new JLabel("<html><div style='text-align:center;color:#64748B'>Tài khoản phải là mã sinh viên, sinh viên chọn phần sinh viên để đăng nhập</div></html>", SwingConstants.CENTER);
        goiY.setFont(giaodien.FONT);
        goiY.setAlignmentX(Component.LEFT_ALIGNMENT);
        goiY.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));

        txtUser.setFont(giaodien.FONT);
        txtPass.setFont(giaodien.FONT);
        cbVai.setFont(giaodien.FONT);
        txtUser.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        txtPass.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        cbVai.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        txtUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbVai.setAlignmentX(Component.LEFT_ALIGNMENT);

        JCheckBox hien = new JCheckBox("Hiện mật khẩu");
        hien.setFont(giaodien.FONT);
        hien.setOpaque(false);
        hien.setAlignmentX(Component.LEFT_ALIGNMENT);
        hien.addActionListener(e -> txtPass.setEchoChar(hien.isSelected() ? (char) 0 : '•'));

        JButton dangNhap = new JButton("Đăng nhập");
        dangNhap.setFont(giaodien.FONT_DAM);
        dangNhap.setAlignmentX(Component.LEFT_ALIGNMENT);
        dangNhap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        dangNhap.addActionListener(e -> xuLy());
        getRootPane().setDefaultButton(dangNhap);

        if (logo != null) {
            the.add(logoLabel);
            the.add(Box.createVerticalStrut(10));
        }
        the.add(tieuDe);
        the.add(Box.createVerticalStrut(4));
        the.add(goiY);
        the.add(Box.createVerticalStrut(8));
        the.add(nhan("Tên đăng nhập"));
        the.add(txtUser);
        the.add(Box.createVerticalStrut(8));
        the.add(nhan("Mật khẩu"));
        the.add(txtPass);
        the.add(hien);
        the.add(Box.createVerticalStrut(8));
        the.add(nhan("Vai trò"));
        the.add(cbVai);
        the.add(Box.createVerticalStrut(10));
        the.add(dangNhap);

        nen.add(the);
        setContentPane(nen);
    }

    private JLabel nhan(String s) {
        JLabel lb = new JLabel(s);
        lb.setFont(giaodien.FONT);
        lb.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lb;
    }

    private void xuLy() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword());
        String vai = cbVai.getSelectedItem().toString().split(" ")[0];
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nhập tên đăng nhập và mật khẩu.");
            return;
        }
        try {
            daotaikhoan dao = new daotaikhoan();
            TaiKhoan tk = dao.dangnhap(user, pass, vai);
            if (tk == null) {
                JOptionPane.showMessageDialog(this, "Sai tài khoản, mật khẩu hoặc vai trò.");
                return;
            }
            Session.login(tk, dao.tenht(tk));
            dispose();
            if (Session.isSinhVien()) new CuaSoSinhVien().setVisible(true);
            else new MainFrame().setVisible(true);
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
