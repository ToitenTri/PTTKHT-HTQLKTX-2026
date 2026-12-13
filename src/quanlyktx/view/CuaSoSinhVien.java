package quanlyktx.view;

import quanlyktx.config.Session;
import quanlyktx.dao.daodangky;
import quanlyktx.dao.daohoadon;
import quanlyktx.dao.daohopdong;
import quanlyktx.dao.daoloaiphong;
import quanlyktx.dao.daophong;
import quanlyktx.dao.daosinhvien;
import quanlyktx.dao.daoyeucau;
import quanlyktx.model.DangKy;
import quanlyktx.model.HoaDon;
import quanlyktx.model.HopDong;
import quanlyktx.model.LoaiPhong;
import quanlyktx.model.Phong;
import quanlyktx.model.SinhVien;
import quanlyktx.model.YeuCauPhong;
import quanlyktx.service.qlhopdong;
import quanlyktx.service.xetduyet;
import quanlyktx.util.dinhdang;
import quanlyktx.util.giaodien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CuaSoSinhVien extends JFrame {
    private final String maSV = Session.getMaSV();
    private final JPanel hoSo = new JPanel(new GridLayout(0, 1, 4, 4));
    private final JComboBox<LoaiPhong> loai = new JComboBox<>();
    private final JTextField hocKy = new JTextField("HK1");
    private final JTextField namHoc = new JTextField("2026-2027");
    private final DefaultTableModel donModel = bang("Mã ĐK", "Loại phòng", "Ngày nộp", "Học kỳ", "Năm học", "Trạng thái", "Lý do");
    private final DefaultTableModel hdModel = bang("Mã HĐ", "Phòng", "Bắt đầu", "Kết thúc", "Đơn giá", "% MG", "Trạng thái");
    private final DefaultTableModel ycModel = bang("Mã YC", "Loại", "Phòng mới", "Ngày gửi", "Lý do", "Kết quả");
    private final DefaultTableModel billModel = bang("Mã", "Kỳ", "Tiền phòng", "Điện", "Nước", "Tổng", "Hạn nộp", "Trạng thái");
    private final JComboBox<String> loaiYC = new JComboBox<>(new String[]{"Gia hạn", "Chuyển phòng", "Trả phòng"});
    private final JComboBox<Phong> phongMoi = new JComboBox<>();
    private final JTextField lyDo = new JTextField(20);
    private final JLabel congNo = new JLabel(" ");

    public CuaSoSinhVien() {
        setTitle("Cổng sinh viên - KTX HAU");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(980, 640);
        setLocationRelativeTo(null);
        ImageIcon appIcon = giaodien.taiIcon("logo.png", 64, 64);
        if (appIcon != null) setIconImage(appIcon.getImage());
        hoSo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        hoSo.setBackground(Color.WHITE);

        JPanel dangKy = new JPanel(new BorderLayout(0, 8));
        dangKy.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        dangKy.setBackground(giaodien.NEN);
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.setOpaque(false);
        form.add(new JLabel("Loại phòng"));
        form.add(loai);
        form.add(new JLabel("Học kỳ"));
        form.add(hocKy);
        form.add(new JLabel("Năm học"));
        form.add(namHoc);
        JButton gui = new JButton("Nộp đơn");
        gui.addActionListener(e -> nopDon());
        form.add(gui);
        dangKy.add(form, BorderLayout.NORTH);
        dangKy.add(new JScrollPane(new JTable(donModel)), BorderLayout.CENTER);

        JPanel hopDong = new JPanel(new BorderLayout(0, 8));
        hopDong.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        hopDong.setBackground(giaodien.NEN);
        JPanel ycForm = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ycForm.setOpaque(false);
        ycForm.add(new JLabel("Yêu cầu"));
        ycForm.add(loaiYC);
        ycForm.add(new JLabel("Phòng mới"));
        ycForm.add(phongMoi);
        ycForm.add(new JLabel("Lý do"));
        ycForm.add(lyDo);
        JButton guiYC = new JButton("Gửi yêu cầu");
        guiYC.addActionListener(e -> guiYeuCau());
        ycForm.add(guiYC);
        JPanel giua = new JPanel(new GridLayout(2, 1, 0, 8));
        giua.setOpaque(false);
        giua.add(khung("Hợp đồng của tôi", hdModel));
        giua.add(khung("Yêu cầu đã gửi", ycModel));
        hopDong.add(giua, BorderLayout.CENTER);
        hopDong.add(ycForm, BorderLayout.SOUTH);

        JPanel hoaDon = new JPanel(new BorderLayout(0, 8));
        hoaDon.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        hoaDon.setBackground(giaodien.NEN);
        congNo.setFont(giaodien.FONT_DAM);
        JLabel huongDan = new JLabel("<html>Nộp tiền mặt tại văn phòng KTX hoặc chuyển khoản BIDV, Vietcombank, Viettel Money<br>theo hướng dẫn của Ban quản lý KTX HAU, km 10 nguyễn trãi.</html>");
        JPanel trenHD = new JPanel(new BorderLayout());
        trenHD.setOpaque(false);
        trenHD.add(congNo, BorderLayout.NORTH);
        trenHD.add(huongDan, BorderLayout.SOUTH);
        hoaDon.add(trenHD, BorderLayout.NORTH);
        hoaDon.add(new JScrollPane(new JTable(billModel)), BorderLayout.CENTER);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Thông tin cá nhân", hoSo);
        tabs.addTab("Đăng ký nội trú", dangKy);
        tabs.addTab("Hợp đồng và yêu cầu", hopDong);
        tabs.addTab("Hóa đơn và công nợ", hoaDon);

        JPanel dau = new JPanel(new BorderLayout());
        dau.setBackground(Color.WHITE);
        dau.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        JLabel title = new JLabel("Xin chào, " + (Session.getTen() == null ? maSV : Session.getTen()));
        title.setFont(giaodien.FONT_TIEU_DE);
        JButton thoat = new JButton("Đăng xuất");
        thoat.addActionListener(e -> {
            dispose();
            Session.logout();
            new LoginFrame().setVisible(true);
        });
        dau.add(title, BorderLayout.WEST);
        dau.add(thoat, BorderLayout.EAST);
        add(dau, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        nap();
    }

    private DefaultTableModel bang(String... cot) {
        DefaultTableModel m = new DefaultTableModel(cot, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        return m;
    }

    private JPanel khung(String tieuDe, DefaultTableModel m) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel lb = new JLabel(tieuDe);
        lb.setFont(giaodien.FONT_DAM);
        p.add(lb, BorderLayout.NORTH);
        p.add(new JScrollPane(new JTable(m)), BorderLayout.CENTER);
        return p;
    }

    private void nap() {
        try {
            SinhVien sv = new daosinhvien().timTheoMa(maSV);
            hoSo.removeAll();
            if (sv != null) {
                dong("Mã sinh viên: " + sv.getMaSV());
                dong("Họ tên: " + sv.getHoTen());
                dong("Ngày sinh: " + dinhdang.dinhdangngay(sv.getNgaySinh()));
                dong("Giới tính: " + sv.getGioiTinh());
                dong("Lớp / Khoa: " + sv.getLop() + " / " + sv.getKhoa());
                dong("Điện thoại: " + sv.getSoDienThoai() + "    Email: " + sv.getEmail());
                dong("Đối tượng ưu tiên: " + (sv.getDoiTuongUuTien() == null ? "Không" : sv.getDoiTuongUuTien()));
                dong("Mức miễn giảm: " + sv.getTyLeMienGiam() + "%");
                phongMoi.removeAllItems();
                for (Phong p : new daophong().phongConCho(sv.getGioiTinh())) phongMoi.addItem(p);
            }
            loai.removeAllItems();
            for (LoaiPhong l : new daoloaiphong().layTatCa()) loai.addItem(l);

            donModel.setRowCount(0);
            for (DangKy d : new daodangky().theoSV(maSV)) {
                donModel.addRow(new Object[]{d.getMaDK(), d.getTenLoaiPhong(), dinhdang.dinhdangngay(d.getNgayNop()),
                        d.getHocKy(), d.getNamHoc(), d.getTrangThaiDuyet(), d.getLyDo() == null ? "" : d.getLyDo()});
            }
            hdModel.setRowCount(0);
            for (HopDong h : new daohopdong().theoSV(maSV)) {
                hdModel.addRow(new Object[]{h.getMaHD(), h.getMaPhong(), dinhdang.dinhdangngay(h.getNgayBatDau()),
                        dinhdang.dinhdangngay(h.getNgayKetThuc()), dinhdang.tien(h.getDonGiaApDung()),
                        h.getTyLeMienGiamApDung(), h.getTrangThai()});
            }
            ycModel.setRowCount(0);
            for (YeuCauPhong y : new daoyeucau().theoSV(maSV)) {
                ycModel.addRow(new Object[]{y.getMaYC(), y.getLoaiYeuCau(), y.getMaPhongMoi() == null ? "" : y.getMaPhongMoi(),
                        dinhdang.dinhdangngay(y.getNgayGui()), y.getLyDo() == null ? "" : y.getLyDo(), y.getKetQuaXuLy()});
            }
            billModel.setRowCount(0);
            double no = 0;
            for (HoaDon h : new daohoadon().theoSV(maSV)) {
                billModel.addRow(new Object[]{h.getMaHoaDon(), h.getKyHoaDon(), dinhdang.tien(h.getTienPhong()),
                        dinhdang.tien(h.getTienDien()), dinhdang.tien(h.getTienNuoc()), dinhdang.tien(h.getTongTien()),
                        dinhdang.dinhdangngay(h.getHanNop()), h.getTrangThaiThanhToan()});
                if (!"Đã thanh toán".equals(h.getTrangThaiThanhToan())) no += dinhdang.so(h.getTongTien());
            }
            congNo.setText("Tổng công nợ: " + dinhdang.tien(no));
            hoSo.revalidate();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void dong(String s) {
        JLabel lb = new JLabel(s);
        lb.setFont(giaodien.FONT);
        hoSo.add(lb);
    }

    private void nopDon() {
        LoaiPhong l = (LoaiPhong) loai.getSelectedItem();
        if (l == null) return;
        try {
            new xetduyet().nopDon(maSV, l.getMaLoaiPhong(), hocKy.getText(), namHoc.getText());
            giaodien.baoOk(this, "Đã nộp đơn đăng ký.");
            nap();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }

    private void guiYeuCau() {
        try {
            Phong p = (Phong) phongMoi.getSelectedItem();
            String maPhong = p == null ? null : p.getMaPhong();
            new qlhopdong().guiYeuCau(maSV, loaiYC.getSelectedItem().toString(), maPhong, lyDo.getText());
            giaodien.baoOk(this, "Đã gửi yêu cầu.");
            lyDo.setText("");
            nap();
        } catch (Exception ex) {
            giaodien.baoLoi(this, ex);
        }
    }
}
