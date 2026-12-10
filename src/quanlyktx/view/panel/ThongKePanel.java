package quanlyktx.view.panel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import quanlyktx.dao.daophong;
import quanlyktx.dao.daothongke;
import quanlyktx.model.Phong;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;
import quanlyktx.util.xuatcsv;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

public class ThongKePanel extends JPanel implements LamMoi {
    private final daothongke dao = new daothongke();
    private final JTabbedPane tabs = new JTabbedPane();
    private final DefaultTableModel doanhThu = new DefaultTableModel(new String[]{"Kỳ", "Đã thu", "Còn nợ"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    public ThongKePanel() {
        setLayout(new BorderLayout(0, 8));
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel t = new JLabel("Thống kê và báo cáo");
        t.setFont(giaodien.FONT_TIEU_DE);
        JButton xuat = new JButton("Xuất doanh thu CSV");
        xuat.addActionListener(e -> xuat());
        JPanel tren = new JPanel(new BorderLayout());
        tren.setOpaque(false);
        tren.add(t, BorderLayout.WEST);
        tren.add(xuat, BorderLayout.EAST);
        add(tren, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    @Override
    public void lamMoi() {
        try {
            tabs.removeAll();
            tabs.addTab("Phòng theo khu", bieuDo(bieuPhong()));
            tabs.addTab("Doanh thu", doanhThuPanel());
            tabs.addTab("Điện nước", bieuDo(bieuDienNuoc()));
            tabs.addTab("Đơn đăng ký", bieuDo(bieuDon()));
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private JFreeChart bieuPhong() throws Exception {
        Map<String, int[]> map = new LinkedHashMap<>();
        for (Phong p : new daophong().layTatCa()) {
            int[] so = map.computeIfAbsent(p.getTenKhu(), k -> new int[2]);
            if ("Đang sửa chữa".equals(p.getTinhTrangPhong()) || "Ngừng sử dụng".equals(p.getTinhTrangPhong())) continue;
            if (p.getSoDangO() == 0) so[0]++;
            else so[1]++;
        }
        DefaultCategoryDataset data = new DefaultCategoryDataset();
        for (var e : map.entrySet()) {
            data.addValue(e.getValue()[0], "Phòng trống", e.getKey());
            data.addValue(e.getValue()[1], "Đang có sinh viên", e.getKey());
        }
        return chart("Phòng trống và phòng đang ở theo khu", "Khu nhà", "Số phòng", data);
    }

    private JPanel doanhThuPanel() throws Exception {
        DefaultCategoryDataset data = new DefaultCategoryDataset();
        doanhThu.setRowCount(0);
        for (String[] d : dao.doanhThuTheoKy()) {
            double thu = Double.parseDouble(d[1]);
            double no = Double.parseDouble(d[2]);
            data.addValue(thu, "Đã thu", d[0]);
            data.addValue(no, "Còn nợ", d[0]);
            doanhThu.addRow(new Object[]{d[0], dinhdang.tien(thu), dinhdang.tien(no)});
        }
        JTable table = new JTable(doanhThu);
        giaodien.bang(table);
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.add(bieuDo(chart("Doanh thu đã thu và công nợ theo kỳ", "Kỳ", "Số tiền", data)), BorderLayout.CENTER);
        p.add(new JScrollPane(table), BorderLayout.SOUTH);
        table.setPreferredScrollableViewportSize(new Dimension(400, 80));
        return p;
    }

    private JFreeChart bieuDienNuoc() throws Exception {
        DefaultCategoryDataset data = new DefaultCategoryDataset();
        for (String[] d : dao.dienNuocTheoThang()) {
            data.addValue(Double.parseDouble(d[1]), "Điện (kWh)", d[0]);
            data.addValue(Double.parseDouble(d[2]), "Nước (m³)", d[0]);
        }
        return chart("Tiêu thụ điện nước theo tháng", "Tháng", "Sản lượng", data);
    }

    private JFreeChart bieuDon() throws Exception {
        DefaultCategoryDataset data = new DefaultCategoryDataset();
        for (var e : dao.demDangKy().entrySet()) {
            data.addValue(e.getValue(), "Số đơn", e.getKey());
        }
        return chart("Đơn đăng ký theo trạng thái", "Trạng thái", "Số đơn", data);
    }

    private JFreeChart chart(String title, String x, String y, DefaultCategoryDataset data) {
        JFreeChart chart = ChartFactory.createBarChart(title, x, y, data, PlotOrientation.VERTICAL, true, true, false);
        chart.getTitle().setFont(giaodien.FONT_DAM);
        if (chart.getLegend() != null) chart.getLegend().setItemFont(giaodien.FONT);
        if (chart.getPlot() instanceof CategoryPlot plot) {
            plot.getDomainAxis().setTickLabelFont(giaodien.FONT);
            plot.getDomainAxis().setLabelFont(giaodien.FONT);
            plot.getRangeAxis().setTickLabelFont(giaodien.FONT);
            plot.getRangeAxis().setLabelFont(giaodien.FONT);
        }
        return chart;
    }

    private ChartPanel bieuDo(JFreeChart chart) {
        ChartPanel cp = new ChartPanel(chart);
        cp.setPreferredSize(new Dimension(700, 380));
        return cp;
    }

    private void xuat() {
        JTable table = new JTable(doanhThu);
        JFileChooser ch = new JFileChooser();
        ch.setSelectedFile(new File("doanh-thu.csv"));
        if (ch.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            xuatcsv.xuatbang(table, ch.getSelectedFile());
            giaodien.baoOk(this, "Đã xuất báo cáo CSV.");
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
