DROP DATABASE IF EXISTS hau;
CREATE DATABASE hau CHARACTER SET utf8mb4 COLLATE
    utf8mb4_unicode_ci;
USE hau;
    -- 1. Khu nhà
CREATE TABLE KhuNha (
                        makhu VARCHAR(20) PRIMARY KEY,
                        tenkhu VARCHAR(100) NOT NULL,
                        gioitinhkhu VARCHAR(10) NOT NULL,
                        mota TEXT
);

-- 2. Loại phòng
CREATE TABLE LoaiPhong (
                           maloaiphong VARCHAR(20) PRIMARY KEY,
                           tenloaiphong VARCHAR(100) NOT NULL,
                           succhua INT NOT NULL,
                           dongiaphong DECIMAL(12,2) NOT NULL,
                           dinhmucdien DECIMAL(10,2) NOT NULL DEFAULT 10.00,
                           dinhmucnuoc DECIMAL(10,2) NOT NULL DEFAULT 4.00
);

-- 3. Phòng
CREATE TABLE Phong (
                       maphong VARCHAR(20) PRIMARY KEY,
                       makhu VARCHAR(20) NOT NULL,
                       maloaiphong VARCHAR(20) NOT NULL,
                       tenphong VARCHAR(30) NOT NULL,
                       tinhtrangphong VARCHAR(50) NOT NULL DEFAULT 'Còn chỗ',
                       tang INT NOT NULL,
                       FOREIGN KEY (makhu) REFERENCES khunha(makhu),
                       FOREIGN KEY (maloaiphong) REFERENCES LoaiPhong(maloaiphong)
);

-- 4. Sinh viên
CREATE TABLE SinhVien (
                          masv VARCHAR(20) PRIMARY KEY,
                          hodem VARCHAR(50) NOT NULL,
                          ten VARCHAR(30) NOT NULL,
                          ngaysinh DATE,
                          gioitinh VARCHAR(10) NOT NULL,
                          cccd VARCHAR(20),
                          sodienthoai VARCHAR(15),
                          email VARCHAR(100),
                          lop VARCHAR(30),
                          khoa VARCHAR(100),
                          diachi TEXT,
                          doituonguutien VARCHAR(100),
                          tylemiengiam DECIMAL(5,2) NOT NULL DEFAULT 0.00
);

-- 5. Nhân viên
CREATE TABLE NhanVien (
                          manv VARCHAR(20) PRIMARY KEY,
                          hoten VARCHAR(100) NOT NULL,
                          sodienthoai VARCHAR(15),
                          email VARCHAR(100),
                          chucvu VARCHAR(100)
);

-- 6. Đơn đăng ký nội trú
CREATE TABLE DangKy (
                        madk VARCHAR(20) PRIMARY KEY,
                        masv VARCHAR(20) NOT NULL,
                        maloaiphong VARCHAR(20) NOT NULL,
                        ngaynop DATE NOT NULL,
                        hocky VARCHAR(20) NOT NULL,
                        namhoc VARCHAR(20) NOT NULL,
                        trangthaiduyet VARCHAR(50) NOT NULL DEFAULT 'Chờ duyệt',
                        lydo TEXT,
                        FOREIGN KEY (masv) REFERENCES SinhVien(masv),
                        FOREIGN KEY (maloaiphong) REFERENCES LoaiPhong(maloaiphong)
);

-- 7. Hợp đồng nội trú
CREATE TABLE HopDong (
                         mahd VARCHAR(20) PRIMARY KEY,
                         masv VARCHAR(20) NOT NULL,
                         maphong VARCHAR(20) NOT NULL,
                         manv VARCHAR(20) NOT NULL,
                         ngaylap DATE NOT NULL,
                         ngaybatdau DATE NOT NULL,
                         ngayketthuc DATE NOT NULL,
                         tiencoc DECIMAL(12,2) NOT NULL DEFAULT 0.00,
                         dongiaapdung DECIMAL(12,2) NOT NULL,
                         tylemiengiamapdung DECIMAL(5,2) NOT NULL DEFAULT 0.00,
                         trangthai VARCHAR(50) NOT NULL DEFAULT 'Hiệu lực',
                         FOREIGN KEY (masv) REFERENCES SinhVien(masv),
                         FOREIGN KEY (maphong) REFERENCES Phong(maphong),
                         FOREIGN KEY (manv) REFERENCES NhanVien(manv)
);

-- 8. Yêu cầu chuyển / trả / gia hạn phòng
CREATE TABLE YeuCauPhong (
                             mayc VARCHAR(20) PRIMARY KEY,
                             mahd VARCHAR(20) NOT NULL,
                             maphongmoi VARCHAR(20) NULL,
                             loaiyeucau VARCHAR(50) NOT NULL,
                             ngaygui DATE NOT NULL,
                             lydo TEXT,
                             ketquaxuly VARCHAR(100) NOT NULL DEFAULT 'Đang xử lý',
                             FOREIGN KEY (mahd) REFERENCES HopDong(mahd),
                             FOREIGN KEY (maphongmoi) REFERENCES Phong(maphong)
);

-- 9. Chỉ số điện nước
CREATE TABLE ChiSoDienNuoc (
                               machiso VARCHAR(20) PRIMARY KEY,
                               maphong VARCHAR(20) NOT NULL,
                               manv VARCHAR(20) NOT NULL,
                               thang INT NOT NULL,
                               nam INT NOT NULL,
                               chisodiencu DECIMAL(10,2) NOT NULL,
                               chisodienmoi DECIMAL(10,2) NOT NULL,
                               chisonuoccu DECIMAL(10,2) NOT NULL,
                               chisonuocmoi DECIMAL(10,2) NOT NULL,
                               ngaychot DATE NOT NULL,
                               ngayapdung DATE NOT NULL,
                               dongiadien DECIMAL(12,2) NOT NULL,
                               dongianuoc DECIMAL(12,2) NOT NULL,
                               UNIQUE KEY uq_chiso_phong_thang_nam (maphong, thang, nam),
                               FOREIGN KEY (maphong) REFERENCES Phong(maphong),
                               FOREIGN KEY (manv) REFERENCES NhanVien(manv)
);

-- 10. Hóa đơn
CREATE TABLE HaoDon (
                        mahoadon VARCHAR(20) PRIMARY KEY,
                        mahd VARCHAR(20) NOT NULL,
                        machiso VARCHAR(20) NULL,
                        manvlap VARCHAR(20) NOT NULL,
                        manvthu VARCHAR(20) NULL,
                        kyhoadon VARCHAR(20) NOT NULL,
                        ngaylap DATE NOT NULL,
                        hannop DATE NOT NULL,
                        tienphong DECIMAL(12,2) NOT NULL DEFAULT 0.00,
                        tiendien DECIMAL(12,2) NOT NULL DEFAULT 0.00,
                        tiennuoc DECIMAL(12,2) NOT NULL DEFAULT 0.00,
                        tiendenbu DECIMAL(12,2) NOT NULL DEFAULT 0.00,
                        trangthaithanhtoan VARCHAR(50) NOT NULL DEFAULT 'Chưa thanh toán',
                        hinhthucthanhtoan VARCHAR(50) NULL,
                        ngaythanhtoan DATE NULL,
                        FOREIGN KEY (mahd) REFERENCES HopDong(mahd),
                        FOREIGN KEY (machiso) REFERENCES chisodiennuoc(machiso),
                        FOREIGN KEY (manvlap) REFERENCES NhanVien(manv),
                        FOREIGN KEY (manvthu) REFERENCES NhanVien(manv)
);

-- 11-16. Các bảng Thiết bị, Sửa chữa, Vi phạm, Tạm trú (đủ 16 bảng theo ERD)
CREATE TABLE ThietBi (
                         mathietbi VARCHAR(20) PRIMARY KEY,
                         tenthietbi VARCHAR(100) NOT NULL,
                         donvitinh VARCHAR(30),
                         dongiadenbu DECIMAL(12,2) NOT NULL DEFAULT 0.00
);

CREATE TABLE Phong_ThietBi (
                               maphong VARCHAR(20) NOT NULL,
                               mathietbi VARCHAR(20) NOT NULL,
                               soluong INT NOT NULL DEFAULT 1,
                               tinhtrang VARCHAR(100),
                               PRIMARY KEY (maphong, mathietbi),
                               FOREIGN KEY (maphong) REFERENCES Phong(maphong),
                               FOREIGN KEY (mathietbi) REFERENCES ThietBi(mathietbi)
);

CREATE TABLE YeuCauSuaChua (
                               mayeucau VARCHAR(20) PRIMARY KEY,
                               masv VARCHAR(20) NOT NULL,
                               maphong VARCHAR(20) NOT NULL,
                               manv VARCHAR(20) NULL,
                               ngaybao DATE NOT NULL,
                               trangthai VARCHAR(50) NOT NULL DEFAULT 'Mới tiếp nhận',
                               ketqua TEXT,
                               chiphidenbu DECIMAL(12,2) NOT NULL DEFAULT 0.00,
                               FOREIGN KEY (masv) REFERENCES SinhVien(masv),
                               FOREIGN KEY (maphong) REFERENCES Phong(maphong),
                               FOREIGN KEY (manv) REFERENCES NhanVien(manv)
);

CREATE TABLE CT_SuaChua (
                            mayeucau VARCHAR(20) NOT NULL,
                            mathietbi VARCHAR(20) NOT NULL,
                            noidunghong TEXT,
                            PRIMARY KEY (mayeucau, mathietbi),
                            FOREIGN KEY (mayeucau) REFERENCES YeuCauSuaChua(mayeucau),
                            FOREIGN KEY (mathietbi) REFERENCES ThietBi(mathietbi)
);

CREATE TABLE ViPham (
                        mavp VARCHAR(20) PRIMARY KEY,
                        masv VARCHAR(20) NOT NULL,
                        maphong VARCHAR(20) NOT NULL,
                        manv VARCHAR(20) NOT NULL,
                        ngayvipham DATE NOT NULL,
                        noidungvipham TEXT NOT NULL,
                        hinhthucxuly VARCHAR(100) NOT NULL,
                        FOREIGN KEY (masv) REFERENCES SinhVien(masv),
                        FOREIGN KEY (maphong) REFERENCES Phong(maphong),
                        FOREIGN KEY (manv) REFERENCES NhanVien(manv)
);

CREATE TABLE TamTru (
                        matamtru VARCHAR(20) PRIMARY KEY,
                        masv VARCHAR(20) NOT NULL,
                        maphong VARCHAR(20) NOT NULL,
                        manv VARCHAR(20) NOT NULL,
                        ngaylap DATE NOT NULL,
                        ngaybatdau DATE NOT NULL,
                        FOREIGN KEY (masv) REFERENCES SinhVien(masv),
                        FOREIGN KEY (maphong) REFERENCES Phong(maphong),
                        FOREIGN KEY (manv) REFERENCES NhanVien(manv)
);

-- 17. Tài khoản đăng nhập & phân quyền
CREATE TABLE TaiKhoan (
                          tendangnhap VARCHAR(50) PRIMARY KEY,
                          matkhau VARCHAR(100) NOT NULL,
                          vaitro VARCHAR(20) NOT NULL, -- ADMIN, HOSO, THUNGAN,SINHVIEN
                          manv VARCHAR(20) NULL,
                          masv VARCHAR(20) NULL,
                          trangthai VARCHAR(20) NOT NULL DEFAULT 'Hoạt động',
                          FOREIGN KEY (manv) REFERENCES NhanVien(manv),
                          FOREIGN KEY (masv) REFERENCES SinhVien(masv)
);

-- ================= DỮ LIỆU MẪU KTX UTT =================
INSERT INTO khunha VALUES
                       ('A1', 'Tòa nhà A1 (Nam)', 'Nam', 'Khu ký túc xá sinh viên Nam - 54 Triều Khúc'),
                       ('A2', 'Tòa nhà A2 (Nữ)', 'Nữ', 'Khu ký túc xá sinh viên Nữ - 54 Triều Khúc');

INSERT INTO LoaiPhong VALUES
                          ('LP8', 'Tiêu chuẩn 8 người', 8, 150000, 10, 4),
                          ('LP6', 'Tiêu chuẩn 6 người', 6, 175000, 10, 4),
                          ('LP4', 'Dịch vụ 4 người', 4, 320000, 10, 4);

INSERT INTO Phong VALUES
                      ('A1-101', 'A1', 'LP4', 'Phòng A1-101', 'Còn chỗ', 1),
                      ('A1-102', 'A1', 'LP6', 'Phòng A1-102', 'Còn chỗ', 1),
                      ('A1-201', 'A1', 'LP8', 'Phòng A1-201', 'Còn chỗ', 2),
                      ('A1-202', 'A1', 'LP4', 'Phòng A1-202', 'Đang sửa chữa', 2),
                      ('A2-101', 'A2', 'LP4', 'Phòng A2-101', 'Còn chỗ', 1),
                      ('A2-102', 'A2', 'LP6', 'Phòng A2-102', 'Còn chỗ', 1),
                      ('A2-201', 'A2', 'LP8', 'Phòng A2-201', 'Còn chỗ', 2);

INSERT INTO NhanVien VALUES
                         ('NV01', 'Nguyễn Văn Hùng', '0912345601', 'hungnv@utt.edu.vn',
                          'Lãnh đạo BQL KTX'),
                         ('NV02', 'Nguyễn Văn Đạt', '0912345602', 'datnv@utt.edu.vn', 'Tổ Hồ sơ - Sinh viên'),
                         ('NV03', 'Trần Minh Quân', '0912345603', 'quantm@utt.edu.vn', 'Tổ Quản lý tòa nhà'),
                         ('NV04', 'Lê Thị Mai', '0912345604', 'mailt@utt.edu.vn', 'Tổ Kế toán - Thu ngân');

INSERT INTO SinhVien VALUES
                         ('74DCTT20001', 'Nguyễn Minh', 'An', '2005-03-15', 'Nam',
                          '001205001122', '0981112201', 'an.nm@utt.edu.vn', '74DCTT21',
                          'Công nghệ thông tin', 'Thanh Xuân, Hà Nội', NULL, 0),
                         ('74DCTT20002', 'Trần Quốc', 'Bảo', '2005-07-20', 'Nam',
                          '001205001123', '0981112202', 'bao.tq@utt.edu.vn', '74DCTT21',
                          'Công nghệ thông tin', 'Nam Định', 'Con thương binh', 50),
                         ('74DCTT20003', 'Lê Hoàng', 'Cường', '2004-11-02', 'Nam',
                          '001204001124', '0981112203', 'cuong.lh@utt.edu.vn', '73DCHT22',
                          'Công trình', 'Nghệ An', 'Hộ nghèo', 100),
                         ('74DCTT20004', 'Phạm Thị', 'Dung', '2005-05-10', 'Nữ',
                          '001305001125', '0981112204', 'dung.pt@utt.edu.vn', '74DCKT21',
                          'Kinh tế vận tải', 'Thái Bình', 'Dân tộc thiểu số', 30),
                         ('74DCTT20005', 'Vũ Thu', 'Hà', '2005-09-18', 'Nữ',
                          '001305001126', '0981112205', 'ha.vt@utt.edu.vn', '74DCKT21',
                          'Kinh tế vận tải', 'Hải Dương', NULL, 0),
                         ('74DCTT20006', 'Hoàng Văn', 'Kiên', '2005-01-25', 'Nam',
                          '001205001127', '0981112206', 'kien.hv@utt.edu.vn', '74DCTT22',
                          'Công nghệ thông tin', 'Thanh Hóa', NULL, 0),
                         ('74DCTT20007', 'Đỗ Thị', 'Lan', '2005-06-12', 'Nữ',
                          '001305001128', '0981112207', 'lan.dt@utt.edu.vn', '74DCTT22',
                          'Công nghệ thông tin', 'Bắc Ninh', 'Hộ cận nghèo', 50),
                         ('74DCTT20008', 'Bùi Đức', 'Mạnh', '2004-08-30', 'Nam',
                          '001204001129', '0981112208', 'manh.bd@utt.edu.vn', '73DCCO21',
                          'Cơ khí', 'Hà Tĩnh', NULL, 0);

INSERT INTO DangKy VALUES
                       ('DK001', '74DCTT20001', 'LP4', '2026-08-20', 'HK1', '2026-2027',
                        'Được duyệt', 'Đủ điều kiện'),
                       ('DK002', '74DCTT20002', 'LP4', '2026-08-21', 'HK1', '2026-2027',
                        'Được duyệt', 'Ưu tiên con thương binh'),
                       ('DK003', '74DCTT20004', 'LP4', '2026-08-22', 'HK1', '2026-2027',
                        'Được duyệt', 'Ưu tiên dân tộc thiểu số'),
                       ('DK004', '74DCTT20006', 'LP6', '2026-11-28', 'HK1', '2026-2027',
                        'Chờ duyệt', NULL),
                       ('DK005', '74DCTT20007', 'LP4', '2026-11-29', 'HK1', '2026-2027',
                        'Chờ duyệt', NULL),
                       ('DK006', '74DCTT20008', 'LP8', '2026-11-30', 'HK1', '2026-2027',
                        'Chờ duyệt', NULL);

INSERT INTO HopDong VALUES
                        ('HD001', '74DCTT20001', 'A1-101', 'NV02', '2026-09-01',
                         '2026-09-01', '2027-02-01', 320000, 320000, 0, 'Hiệu lực'),
                        ('HD002', '74DCTT20002', 'A1-101', 'NV02', '2026-09-01',
                         '2026-09-01', '2026-12-20', 320000, 320000, 50, 'Hiệu lực'),
                        ('HD003', '74DCTT20003', 'A1-102', 'NV02', '2026-09-01',
                         '2026-09-01', '2027-02-01', 175000, 175000, 100, 'Hiệu lực'),
                        ('HD004', '74DCTT20004', 'A2-101', 'NV02', '2026-09-01',
                         '2026-09-01', '2027-02-01', 320000, 320000, 30, 'Hiệu lực'),
                        ('HD005', '74DCTT20005', 'A2-101', 'NV02', '2026-09-01',
                         '2026-09-01', '2026-12-25', 320000, 320000, 0, 'Hiệu lực');

INSERT INTO YeuCauPhong VALUES
    ('YC001', 'HD001', 'A1-102', 'Chuyển phòng', '2026-11-25', 'Muốn ở cùng bạn cùng lớp', 'Đang xử lý');

INSERT INTO ChiSoDienNuoc VALUES
                              ('CS001', 'A1-101', 'NV03', 10, 2026, 120, 160, 40, 52,
                               '2026-10-18', '2026-10-01', 3000, 10000),
                              ('CS002', 'A2-101', 'NV03', 10, 2026, 200, 230, 60, 70,
                               '2026-10-18', '2026-10-01', 3000, 10000);

INSERT INTO HaoDon VALUES
                       ('HDon001', 'HD001', 'CS001', 'NV04', 'NV04', '10/2026',
                        '2026-10-19', '2026-10-24', 320000, 30000, 20000, 0, 'Đã thanh toán', 'Chuyển khoản BIDV', '2026-10-22'),
                       ('HDon002', 'HD002', 'CS001', 'NV04', NULL, '10/2026',
                        '2026-10-19', '2026-10-24', 160000, 30000, 20000, 0, 'Chưa thanh toán', NULL, NULL),
                       ('HDon003', 'HD004', 'CS002', 'NV04', 'NV04', '10/2026',
                        '2026-10-19', '2026-10-24', 224000, 15000, 10000, 0, 'Đã thanh toán', 'Tiền mặt', '2026-10-21'),
                       ('HDon004', 'HD005', 'CS002', 'NV04', NULL, '10/2026',
                        '2026-10-19', '2026-12-24', 320000, 15000, 10000, 0, 'Chưa thanh toán', NULL, NULL);

INSERT INTO ThietBi VALUES
                        ('TB01', 'Giường tầng sắt', 'Cái', 1500000),
                        ('TB02', 'Quạt trần', 'Cái', 800000),
                        ('TB03', 'Điều hòa 12000BTU', 'Cái', 6500000),
                        ('TB04', 'Bàn học sinh viên', 'Cái', 450000);

INSERT INTO Phong_ThietBi VALUES
                              ('A1-101', 'TB01', 2, 'Tốt'),
                              ('A1-101', 'TB03', 1, 'Tốt'),
                              ('A2-101', 'TB01', 2, 'Tốt');

-- SV 74DCTT20008 bị Cấm ở KTX (dùng để test luật P-Spec 1.1 tựđộng từ chối đơn DK006!)
    INSERT INTO ViPham VALUES
    ('VP001', '74DCTT20008', 'A1-201', 'NV03', '2026-05-15', 'Sử dụng thiết bị nấu ăn trái phép gây mất an toàn PCCC nhiều lần', 'Cấm ở KTX');

INSERT INTO TamTru VALUES
    ('TT001', '74DCTT20001', 'A1-101', 'NV02', '2026-09-05',
     '2026-09-01');

INSERT INTO TaiKhoan VALUES
                         ('admin', '123456', 'ADMIN', 'NV01', NULL, 'Hoạt động'),
                         ('hoso', '123456', 'HOSO', 'NV02', NULL, 'Hoạt động'),
                         ('thungan', '123456', 'THUNGAN', 'NV04', NULL, 'Hoạt động'),
                         ('74DCTT20001', '123456', 'SINHVIEN', NULL, '74DCTT20001', 'Hoạt động'),
                         ('74DCTT20006', '123456', 'SINHVIEN', NULL, '74DCTT20006', 'Hoạt động');