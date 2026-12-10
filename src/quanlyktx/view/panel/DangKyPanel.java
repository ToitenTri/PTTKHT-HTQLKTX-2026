package quanlyktx.view.panel;

import quanlyktx.dao.daodangky;
import quanlyktx.model.DangKy;
import quanlyktx.service.xetduyet;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;
import quanlyktx.view.dialog.PhanPhongDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class DangKyPanel extends JPanel implements LamMoi {
    private final daodangky dao = new daodangky();
    private final xetduyet service = new xetduyet();
    private final JComboBox<String> cb = new JComboBox<>(new String[]{"Tất cả", "Chờ duyệt", "Chờ bổ sung", "Được duyệt", "Từ chối"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Mã ĐK", "Mã SV", "Họ tên", "GT", "Loại phòng", "Ngày nộp", "% MG", "Trạng thái", "Vi phạm", "Lý do"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final ArrayList<DangKy> ds = new ArrayList<>();

    public DangKyPanel() {
        setLayout(new BorderLayout(0, 8));
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel t = new JLabel("Đăng ký và phân phòng");
        t.setFont(giaodien.FONT_TIEU_DE);
        JPanel loc = new JPanel(new FlowLayout(FlowLayout.LEFT));
        loc.setOpaque(false);
        loc.add(new JLabel("Trạng thái"));
        loc.add(cb);
        JButton locBtn = new JButton("Lọc");
        locBtn.addActionListener(e -> lamMoi());
        loc.add(locBtn);
        JPanel tren = new JPanel(new BorderLayout());
        tren.setOpaque(false);
        tren.add(t, BorderLayout.NORTH);
        tren.add(loc, BorderLayout.SOUTH);
        giaodien.bang(table);
        giaodien.toMauCot(table, 7);
        giaodien.toMauCot(table, 8);
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nut.setOpaque(false);
        nut.add(nút("Duyệt & phân phòng", this::duyet));
        nut.add(nút("Chờ bổ sung", () -> capNhat(false)));
        nut.add(nút("Từ chối", () -> capNhat(true)));
        nut.add(nút("Làm mới", this::lamMoi));
        add(tren, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(nut, BorderLayout.SOUTH);
    }

    private JButton nút(String ten, Runnable r) {
        JButton b = new JButton(ten);
        b.addActionListener(e -> r.run());
        return b;
    }

    @Override
    public void lamMoi() {
        try {
            ds.clear();
            ds.addAll(dao.layDanhSach(cb.getSelectedItem().toString()));
            model.setRowCount(0);
            for (DangKy d : ds) {
                model.addRow(new Object[]{d.getMaDK(), d.getMaSV(), d.getHoTenSV(), d.getGioiTinhSV(), d.getTenLoaiPhong(),
                        dinhdang.dinhdangngay(d.getNgayNop()), d.getTyLeMienGiam(), d.getTrangThaiDuyet(),
                        d.isBiCamKTX() ? "Cấm ở KTX" : "", d.getLyDo() == null ? "" : d.getLyDo()});
            }
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private DangKy chon() {
        int v = table.getSelectedRow();
        if (v < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một đơn.");
            return null;
        }
        DangKy d = ds.get(table.convertRowIndexToModel(v));
        if (!"Chờ duyệt".equals(d.getTrangThaiDuyet()) && !"Chờ bổ sung".equals(d.getTrangThaiDuyet())) {
            JOptionPane.showMessageDialog(this, "Chỉ xử lý đơn đang chờ duyệt hoặc chờ bổ sung.");
            return null;
        }
        return d;
    }

    private void duyet() {
        DangKy d = chon();
        if (d == null) return;
        if (d.isBiCamKTX()) {
            JOptionPane.showMessageDialog(this, "Sinh viên có vi phạm Cấm ở KTX. Hãy từ chối đơn.");
            return;
        }
        PhanPhongDialog dlg = new PhanPhongDialog(SwingUtilities.getWindowAncestor(this), d);
        dlg.setVisible(true);
        if (dlg.isXong()) {
            giaodien.baoOk(this, "Đã duyệt và lập hợp đồng.");
            lamMoi();
        }
    }

    private void capNhat(boolean tuChoi) {
        DangKy d = chon();
        if (d == null) return;
        String lyDo = JOptionPane.showInputDialog(this, tuChoi ? "Lý do từ chối" : "Lý do cần bổ sung");
        if (lyDo == null) return;
        try {
            if (tuChoi) service.tuChoi(d.getMaDK(), lyDo);
            else service.choBoSung(d.getMaDK(), lyDo);
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
