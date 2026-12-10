package quanlyktx.view.panel;

import quanlyktx.dao.daohopdong;
import quanlyktx.dao.daophong;
import quanlyktx.dao.daosinhvien;
import quanlyktx.dao.daoyeucau;
import quanlyktx.model.HopDong;
import quanlyktx.model.Phong;
import quanlyktx.model.YeuCauPhong;
import quanlyktx.service.qlhopdong;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;
import quanlyktx.view.dialog.HopDongDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class HopDongPanel extends JPanel implements LamMoi {
    private final daohopdong hdDao = new daohopdong();
    private final daoyeucau ycDao = new daoyeucau();
    private final qlhopdong service = new qlhopdong();
    private final JTextField tuKhoa = new JTextField(14);
    private final JComboBox<String> cbTT = new JComboBox<>(new String[]{"Tất cả", "Hiệu lực", "Đã thanh lý"});
    private final JComboBox<String> cbYC = new JComboBox<>(new String[]{"Đang xử lý", "Tất cả", "Được chấp nhận", "Từ chối"});
    private final DefaultTableModel hdModel = model("Mã HĐ", "Mã SV", "Họ tên", "Phòng", "Bắt đầu", "Kết thúc", "Cọc", "Đơn giá", "% MG", "Trạng thái");
    private final DefaultTableModel ycModel = model("Mã YC", "Mã HĐ", "Sinh viên", "Phòng hiện tại", "Loại", "Phòng mới", "Ngày gửi", "Lý do", "Kết quả");
    private final JTable hdTable = new JTable(hdModel);
    private final JTable ycTable = new JTable(ycModel);
    private final ArrayList<HopDong> hopDongs = new ArrayList<>();
    private final ArrayList<YeuCauPhong> yeuCaus = new ArrayList<>();

    public HopDongPanel() {
        setLayout(new BorderLayout());
        setBackground(giaodien.NEN);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        giaodien.bang(hdTable);
        giaodien.bang(ycTable);
        giaodien.toMauCot(hdTable, 9);
        giaodien.toMauCot(ycTable, 8);

        JPanel loc = new JPanel(new FlowLayout(FlowLayout.LEFT));
        loc.setOpaque(false);
        loc.add(new JLabel("Tìm")); loc.add(tuKhoa);
        loc.add(cbTT);
        JButton locBtn = new JButton("Lọc");
        locBtn.addActionListener(e -> taiHopDong());
        loc.add(locBtn);
        JPanel nut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nut.setOpaque(false);
        nut.add(nút("Lập hợp đồng mới", this::lapMoi));
        nut.add(nút("Gia hạn +5 tháng", this::giaHan));
        nut.add(nút("Chuyển phòng", this::chuyen));
        nut.add(nút("Thanh lý", this::thanhLy));
        JPanel tab1 = new JPanel(new BorderLayout(0, 8));
        tab1.setOpaque(false);
        tab1.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        tab1.add(loc, BorderLayout.NORTH);
        tab1.add(new JScrollPane(hdTable), BorderLayout.CENTER);
        tab1.add(nut, BorderLayout.SOUTH);

        JPanel loc2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        loc2.setOpaque(false);
        loc2.add(new JLabel("Kết quả"));
        loc2.add(cbYC);
        JButton locYc = new JButton("Lọc");
        locYc.addActionListener(e -> taiYeuCau());
        loc2.add(locYc);
        JPanel nut2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nut2.setOpaque(false);
        nut2.add(nút("Chấp nhận", this::chapNhan));
        nut2.add(nút("Từ chối", this::tuChoi));
        JPanel tab2 = new JPanel(new BorderLayout(0, 8));
        tab2.setOpaque(false);
        tab2.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        tab2.add(loc2, BorderLayout.NORTH);
        tab2.add(new JScrollPane(ycTable), BorderLayout.CENTER);
        tab2.add(nut2, BorderLayout.SOUTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Danh sách hợp đồng", tab1);
        tabs.addTab("Yêu cầu từ sinh viên", tab2);
        JLabel t = new JLabel("Hợp đồng và yêu cầu phòng");
        t.setFont(giaodien.FONT_TIEU_DE);
        add(t, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    private DefaultTableModel model(String... cot) {
        return new DefaultTableModel(cot, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
    }

    private JButton nút(String ten, Runnable r) {
        JButton b = new JButton(ten);
        b.addActionListener(e -> r.run());
        return b;
    }

    @Override
    public void lamMoi() {
        taiHopDong();
        taiYeuCau();
    }

    private void taiHopDong() {
        try {
            hopDongs.clear();
            hopDongs.addAll(hdDao.timKiem(tuKhoa.getText(), cbTT.getSelectedItem().toString()));
            hdModel.setRowCount(0);
            for (HopDong h : hopDongs) {
                hdModel.addRow(new Object[]{h.getMaHD(), h.getMaSV(), h.getHoTenSV(), h.getMaPhong(),
                        dinhdang.dinhdangngay(h.getNgayBatDau()), dinhdang.dinhdangngay(h.getNgayKetThuc()),
                        dinhdang.tien(h.getTienCoc()), dinhdang.tien(h.getDonGiaApDung()), h.getTyLeMienGiamApDung(), h.getTrangThai()});
            }
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void taiYeuCau() {
        try {
            yeuCaus.clear();
            yeuCaus.addAll(ycDao.layDanhSach(cbYC.getSelectedItem().toString()));
            ycModel.setRowCount(0);
            for (YeuCauPhong y : yeuCaus) {
                ycModel.addRow(new Object[]{y.getMaYC(), y.getMaHD(), y.getHoTenSV(), y.getMaPhongHienTai(), y.getLoaiYeuCau(),
                        y.getMaPhongMoi() == null ? "" : y.getMaPhongMoi(), dinhdang.dinhdangngay(y.getNgayGui()),
                        y.getLyDo() == null ? "" : y.getLyDo(), y.getKetQuaXuLy()});
            }
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private HopDong chonHD() {
        int v = hdTable.getSelectedRow();
        if (v < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một hợp đồng.");
            return null;
        }
        return hopDongs.get(hdTable.convertRowIndexToModel(v));
    }

    private void lapMoi() {
        try {
            HopDongDialog d = new HopDongDialog(SwingUtilities.getWindowAncestor(this),
                    new daosinhvien().timKiem("", "Tất cả", "Tất cả", "Tất cả"),
                    new daophong().phongConCho(null));
            d.setVisible(true);
            if (d.isXong()) lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void giaHan() {
        HopDong h = chonHD();
        if (h == null) return;
        if (!giaodien.xacNhan(this, "Gia hạn hợp đồng " + h.getMaHD() + " thêm 5 tháng?")) return;
        try {
            service.giaHan(h.getMaHD(), null);
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void chuyen() {
        HopDong h = chonHD();
        if (h == null) return;
        try {
            ArrayList<Phong> ps = new daophong().phongConCho(null);
            JComboBox<Phong> cb = new JComboBox<>();
            for (Phong p : ps) if (!p.getMaPhong().equals(h.getMaPhong())) cb.addItem(p);
            int ok = JOptionPane.showConfirmDialog(this, cb, "Chọn phòng mới", JOptionPane.OK_CANCEL_OPTION);
            if (ok != JOptionPane.OK_OPTION || cb.getSelectedItem() == null) return;
            service.chuyenPhong(h.getMaHD(), ((Phong) cb.getSelectedItem()).getMaPhong(), "Chuyển phòng", null);
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void thanhLy() {
        HopDong h = chonHD();
        if (h == null) return;
        if (!giaodien.xacNhan(this, "Thanh lý hợp đồng " + h.getMaHD() + "?")) return;
        try {
            service.thanhLy(h.getMaHD(), "Thanh lý", null);
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void chapNhan() {
        YeuCauPhong y = chonYC();
        if (y == null) return;
        if (!giaodien.xacNhan(this, "Chấp nhận yêu cầu " + y.getMaYC() + "?")) return;
        try {
            switch (y.getLoaiYeuCau()) {
                case "Gia hạn" -> service.giaHan(y.getMaHD(), y.getMaYC());
                case "Trả phòng" -> service.thanhLy(y.getMaHD(), y.getLyDo(), y.getMaYC());
                case "Chuyển phòng" -> service.chuyenPhong(y.getMaHD(), y.getMaPhongMoi(), y.getLyDo(), y.getMaYC());
                default -> throw new IllegalStateException("Không xử lý được loại yêu cầu này.");
            }
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void tuChoi() {
        YeuCauPhong y = chonYC();
        if (y == null) return;
        if (!giaodien.xacNhan(this, "Từ chối yêu cầu " + y.getMaYC() + "?")) return;
        try {
            service.tuChoiYeuCau(y.getMaYC());
            lamMoi();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private YeuCauPhong chonYC() {
        int v = ycTable.getSelectedRow();
        if (v < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một yêu cầu.");
            return null;
        }
        YeuCauPhong y = yeuCaus.get(ycTable.convertRowIndexToModel(v));
        if (!"Đang xử lý".equals(y.getKetQuaXuLy())) {
            JOptionPane.showMessageDialog(this, "Yêu cầu này đã được xử lý.");
            return null;
        }
        return y;
    }
}
