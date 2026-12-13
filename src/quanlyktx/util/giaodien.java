package quanlyktx.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.io.File;
import java.net.URL;

public class giaodien {
    public static final Color NEN = new Color(0xF8FAFC);
    public static final Color SIDEBAR = new Color(0x1E293B);
    public static final Color SIDEBAR_CHON = new Color(0x334155);
    public static final Color THE = Color.WHITE;
    public static final Color CHU = new Color(0x0F172A);
    public static final Color XANH = new Color(0x2E7D32);
    public static final Color VANG = new Color(0xED6C02);
    public static final Color DO = new Color(0xD32F2F);
    public static final Color XAM = new Color(0x757575);
    public static final Color PRIMARY = new Color(0x1D4ED8);

    public static final Font FONT = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FONT_DAM = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FONT_TIEU_DE = new Font("SansSerif", Font.BOLD, 18);

    public static void apDung(Component c) {
        if (c instanceof JComponent jc && !(c instanceof JButton)) {
            jc.setFont(FONT);
        }
    }

    public static ImageIcon taiIcon(String tenFile, int w, int h) {
        if (tenFile == null || tenFile.isBlank()) return null;
        ImageIcon goc = null;
        URL url = giaodien.class.getResource("/quanlyktx/images/assets/" + tenFile);
        if (url != null) {
            goc = new ImageIcon(url);
        } else {
            File f = new File("src/quanlyktx/images/assets/" + tenFile);
            if (f.exists()) goc = new ImageIcon(f.getAbsolutePath());
        }
        if (goc == null || goc.getIconWidth() <= 0) return null;
        Image img = goc.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    public static JButton nutMenu(String text) {
        return nutMenu(text, null);
    }

    public static JButton nutMenu(String text, String iconFile) {
        JButton b = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(getBackground());
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        ImageIcon icon = taiIcon(iconFile, 18, 18);
        if (icon != null) {
            b.setIcon(icon);
            b.setIconTextGap(10);
        }
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(Color.WHITE);
        b.setFont(FONT);
        b.setBackground(SIDEBAR);
        b.setBorder(new EmptyBorder(12, 16, 12, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        return b;
    }

    public static void bang(JTable table) {
        table.setFont(FONT);
        table.setRowHeight(28);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(new Color(0xDBEAFE));
        table.setSelectionForeground(CHU);
        table.getTableHeader().setFont(FONT_DAM);
        table.getTableHeader().setReorderingAllowed(false);
    }

    public static void toMauCot(JTable table, int cot) {
        table.getColumnModel().getColumn(cot).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, focus, row, col);
                if (!sel) {
                    String v = val == null ? "" : val.toString();
                    if (v.contains("Quá hạn") || v.contains("Đầy") || v.contains("Cấm") || v.contains("Từ chối")) {
                        c.setForeground(DO);
                    } else if (v.contains("Gần đầy") || v.contains("Chờ") || v.contains("Chưa") || v.contains("Đang xử lý")) {
                        c.setForeground(VANG);
                    } else if (v.contains("Còn chỗ") || v.contains("Đã") || v.contains("Được") || v.contains("Hiệu lực")) {
                        c.setForeground(XANH);
                    } else if (v.contains("sửa") || v.contains("Ngừng")) {
                        c.setForeground(XAM);
                    } else {
                        c.setForeground(CHU);
                    }
                }
                return c;
            }
        });
    }

    public static JPanel theSo(String tieuDe, String giaTri, Color mau) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(THE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, mau),
                new EmptyBorder(12, 14, 12, 14)));
        JLabel lb = new JLabel(tieuDe);
        lb.setFont(FONT);
        lb.setForeground(XAM);
        JLabel gt = new JLabel(giaTri);
        gt.setFont(new Font("SansSerif", Font.BOLD, 22));
        gt.setForeground(CHU);
        p.add(lb, BorderLayout.NORTH);
        p.add(gt, BorderLayout.CENTER);
        return p;
    }

    public static void baoLoi(Component c, Exception ex) {
        String m = ex.getMessage();
        if (m == null || m.isBlank()) m = "Có lỗi xảy ra.";
        String low = m.toLowerCase();
        if (low.contains("communications") || low.contains("connection refused") || low.contains("connect")) {
            m = "Không kết nối được MySQL. Hãy bật XAMPP rồi import file sql/ktx_hau.sql (database hau).";
        }
        JOptionPane.showMessageDialog(c, m, "Thông báo", JOptionPane.WARNING_MESSAGE);
    }

    public static void baoOk(Component c, String m) {
        JOptionPane.showMessageDialog(c, m, "Thành công", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean xacNhan(Component c, String m) {
        return JOptionPane.showConfirmDialog(c, m, "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
