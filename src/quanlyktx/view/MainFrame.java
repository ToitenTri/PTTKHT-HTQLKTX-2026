package quanlyktx.view;

import quanlyktx.config.Session;
import quanlyktx.util.giaodien;
import quanlyktx.view.panel.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel center = new JPanel(cards);
    private final ArrayList<JButton> menus = new ArrayList<>();

    public MainFrame() {
        setTitle("Hệ thống quản lý ký túc xá sinh viên - KTX HAU");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1280, 760);
        setMinimumSize(new Dimension(1100, 680));
        setLocationRelativeTo(null);
        ImageIcon appIcon = giaodien.taiIcon("logo.png", 64, 64);
        if (appIcon != null) setIconImage(appIcon.getImage());

        boolean admin = Session.isAdmin();
        boolean hoSo = admin || Session.isHoSo();
        boolean thu = admin || Session.isThuNgan();

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(giaodien.SIDEBAR);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.add(Box.createVerticalStrut(12));

        them(sidebar, "Trang chủ", "home.png", new DashboardPanel(), true);
        them(sidebar, "Sinh viên", "student.png", new SinhVienPanel(), hoSo);
        them(sidebar, "Phòng ở", "room.png", new PhongPanel(), hoSo);
        them(sidebar, "Đăng ký", "building.png", new DangKyPanel(), hoSo);
        them(sidebar, "Hợp đồng", "document.png", new HopDongPanel(), hoSo);
        them(sidebar, "Điện nước", "building.png", new DienNuocPanel(), thu);
        them(sidebar, "Hóa đơn", "invoice.png", new ThuPhiPanel(), thu);
        them(sidebar, "Thống kê", "analytics.png", new ThongKePanel(), true);

        center.setBackground(giaodien.NEN);
        add(sidebar, BorderLayout.WEST);
        add(dauTrang(), BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        if (!menus.isEmpty()) menus.get(0).doClick();
    }

    private void them(JPanel sidebar, String ten, String iconFile, JPanel panel, boolean hien) {
        if (!hien) return;
        center.add(panel, ten);
        JButton nut = giaodien.nutMenu(ten, iconFile);
        nut.addActionListener(e -> {
            for (JButton b : menus) b.setBackground(giaodien.SIDEBAR);
            nut.setBackground(giaodien.SIDEBAR_CHON);
            cards.show(center, ten);
            if (panel instanceof LamMoi lm) lm.lamMoi();
        });
        menus.add(nut);
        sidebar.add(nut);
    }

    private JPanel dauTrang() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0xE2E8F0)),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        JLabel title = new JLabel("HỆ THỐNG QUẢN LÝ KÝ TÚC XÁ SINH VIÊN - KTX HAU");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        ImageIcon logoSmall = giaodien.taiIcon("logo.png", 28, 28);
        if (logoSmall != null) {
            title.setIcon(logoSmall);
            title.setIconTextGap(10);
        }
        String vai = Session.getTkht() == null ? "" : Session.getTkht().getVaiTro();
        String tenVai = switch (vai) {
            case "ADMIN" -> "Lãnh đạo";
            case "HOSO" -> "Tổ hồ sơ";
            case "THUNGAN" -> "Thu ngân";
            default -> vai;
        };
        JLabel user = new JLabel((Session.getTen() == null ? "" : Session.getTen()) + "  ·  " + tenVai);
        user.setFont(giaodien.FONT);
        JButton thoat = new JButton("Đăng xuất");
        ImageIcon logoutIcon = giaodien.taiIcon("logout.png", 16, 16);
        if (logoutIcon != null) {
            thoat.setIcon(logoutIcon);
            thoat.setIconTextGap(6);
        }
        thoat.addActionListener(e -> {
            dispose();
            Session.logout();
            new LoginFrame().setVisible(true);
        });
        JPanel phai = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        phai.setOpaque(false);
        phai.add(user);
        phai.add(thoat);
        p.add(title, BorderLayout.WEST);
        p.add(phai, BorderLayout.EAST);
        return p;
    }
}
