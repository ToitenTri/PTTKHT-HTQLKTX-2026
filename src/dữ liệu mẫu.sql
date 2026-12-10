INSERT INTO sinhvien (
    masv,
    hoDem,
    ten,
    ngaySinh,
    gioiTinh,
    cccd,
    sodienthoai,
    email,
    lop,
    khoa,
    diachi,
    doituonguutien,
    tylemiengiam
)
SELECT
    'SV' || LPAD(i::text, 3, '0'),
    'Nguyen Van',
    'SV' || i,
    DATE '2005-01-01' + (i % 365),
    CASE
        WHEN i <= 50 THEN 'Nam'
        ELSE 'Nữ'
    END,
    LPAD((100000000000 + i)::text, 12, '0'),
    '09' || LPAD(i::text, 8, '0'),
    'sv' || i || '@gmail.com',
    'CNTT' || ((i % 4) + 1),
    CASE
        WHEN i % 3 = 0 THEN 'CNTT'
        WHEN i % 3 = 1 THEN 'Kinh tế'
        ELSE 'Xây dựng'
    END,
    'Ha Noi',
    CASE
        WHEN i % 10 = 0 THEN 'Hộ nghèo'
        WHEN i % 15 = 0 THEN 'Con thương binh'
        ELSE NULL
    END,
    CASE
        WHEN i % 10 = 0 THEN 50
        WHEN i % 15 = 0 THEN 30
        ELSE 0
    END
FROM generate_series(1,100) i;

INSERT INTO loaiphong
(maloaiphong, tenloaiphong, succhua, dongiaphong,
 dinhmucdien, dinhmucnuoc)
VALUES
('LP01', 'Phòng tiêu chuẩn 8 người', 8, 150000, 10, 4),
('LP02', 'Phòng tiêu chuẩn 6 người', 6, 175000, 10, 4),
('LP03', 'Phòng dịch vụ 4 người', 4, 320000, 10, 4);


INSERT INTO khunha (makhu, tenkhu, gioitinhkhu, mota)
VALUES
('K01', 'Khu nha A', 'Nam', 'Khu noi tru nam'),
('K02', 'Khu nha B', 'Nam', 'Khu noi tru nam'),
('K03', 'Khu nha C', 'Nữ', 'Khu noi tru nu'),
('K04', 'Khu nha D', 'Nữ', 'Khu noi tru nu')

INSERT INTO nhanvien
(manv, hoten, sodienthoai, email, chucvu)
VALUES
('NV001', 'Nguyen Van An', '0900000001', 'nv001@ktx.edu.vn', 'Quan ly'),
('NV002', 'Tran Van Binh', '0900000002', 'nv002@ktx.edu.vn', 'Ke toan'),
('NV003', 'Le Thi Hoa', '0900000003', 'nv003@ktx.edu.vn', 'Thu ngan'),
('NV004', 'Pham Van Hung', '0900000004', 'nv004@ktx.edu.vn', 'Ky thuat'),
('NV005', 'Do Thi Lan', '0900000005', 'nv005@ktx.edu.vn', 'Quan ly sinh vien')

INSERT INTO THIETBI
(MaThietBi, TenThietBi, DonViTinh, DonGiaDenBu)
VALUES
('TB001', 'Giuong tang', 'Chiec', 1500000),
('TB002', 'Ban hoc', 'Chiec', 800000),
('TB003', 'Ghe nhua', 'Chiec', 150000),
('TB004', 'Quat dien', 'Chiec', 400000),
('TB005', 'Den chieu sang', 'Chiec', 100000)
select * from thietbi


INSERT INTO phong(maphong, makhu,maloaiphong,tenphong,tinhtrangphong,dongiathang,tang)
VALUES
('P101','K01','LP01','P101','Con cho',150000,1),
('P102','K01','LP01','P102','Con cho',150000,1),
('P103','K01','LP01','P103','Con cho',150000,1),
('P104','K01','LP01','P104','Ngừng sử dụng',150000,1),
('P105','K01','LP01','P105','Đầy',150000,1),

('P201','K02','LP03','P201','Con cho',320000,2),
('P202','K02','LP03','P202','Con cho',320000,2),
('P203','K02','LP03','P203','Đang sửa chữa',320000,2),
('P204','K02','LP03','P204','Con cho',320000,2),
('P205','K02','LP03','P205','Con cho',320000,2),

('P301','K03','LP02','P301','Đầy',175000,3),
('P302','K03','LP02','P302','Con cho',175000,3),
('P303','K03','LP02','P303','Con cho',175000,3),
('P304','K03','LP02','P304','Đầy',175000,3),
('P305','K03','LP02','P305','Con cho',175000,3),

('P401','K04','LP01','P401','Con cho',150000,4),
('P402','K04','LP03','P402','Con cho',320000,4),
('P403','K04','LP02','P403','Đầy',175000,4),
('P404','K04','LP03','P404','Con cho',320000,4),
('P405','K04','LP02','P405','Con cho',175000,4);

INSERT INTO dangky
(madk, masv, maloaiphong, ngaynop, hocky,
 namhoc, trangthaiduyet, lydo)

SELECT
    'DK' || LPAD(i::TEXT, 3, '0'),
    'SV' || LPAD(i::TEXT, 3, '0'),
    'LP01',
    DATE '2026-08-01' + (i % 20),
    '1',
    '2026-2027',
    'Được duyệt',
    'Dang ky noi tru'

FROM GENERATE_SERIES(1, 100) AS g(i)
ON CONFLICT DO NOTHING;
select * from dangky


INSERT INTO hopdong
(
    mahd,
    masv,
    maphong,
    manv,
    ngaylap,
    ngaybatdau,
    ngayketthuc,
    tiencoc,
    dongiaapdung,
    tylemiengiamapdung,
    trangthai
)
SELECT
    'HD' || LPAD(i::text,3,'0'),
    'SV' || LPAD(i::text,3,'0'),

    CASE
        WHEN i <= 5 THEN 'P101'
        WHEN i <= 10 THEN 'P102'
        WHEN i <= 15 THEN 'P103'
        WHEN i <= 20 THEN 'P104'
        WHEN i <= 25 THEN 'P105'

        WHEN i <= 30 THEN 'P201'
        WHEN i <= 35 THEN 'P202'
        WHEN i <= 40 THEN 'P203'
        WHEN i <= 45 THEN 'P204'
        WHEN i <= 50 THEN 'P205'

        WHEN i <= 55 THEN 'P301'
        WHEN i <= 60 THEN 'P302'
        WHEN i <= 65 THEN 'P303'
        WHEN i <= 70 THEN 'P304'
        WHEN i <= 75 THEN 'P305'

        WHEN i <= 80 THEN 'P401'
        WHEN i <= 85 THEN 'P402'
        WHEN i <= 90 THEN 'P403'
        WHEN i <= 95 THEN 'P404'
        ELSE 'P405'
    END,

    'NV00' || ((i % 4) + 1),

    DATE '2026-09-01',
    DATE '2026-09-01',
    DATE '2027-06-30',

    500000,

    CASE
        WHEN i <= 25 THEN 150000
        WHEN i <= 50 THEN 320000
        WHEN i <= 75 THEN 175000
        WHEN i <= 80 THEN 150000
        WHEN i <= 85 THEN 320000
        WHEN i <= 90 THEN 175000
        WHEN i <= 95 THEN 320000
        ELSE 175000
    END,

    CASE
        WHEN i % 20 = 0 THEN 50
        WHEN i % 15 = 0 THEN 30
        ELSE 0
    END,

    CASE
        WHEN i <= 70 THEN 'Hiệu lực'
        WHEN i <= 90 THEN 'Đã kết thúc'
        ELSE 'Đã thanh lý'
    END

FROM generate_series(1,100) i;

INSERT INTO yeucauphong
(
    mayc,
    mahd,
    maphongmoi,
    loaiyeucau,
    ngaygui,
    lydo,
    ketquaxuly
)
VALUES

('YC001','HD001','P302','Chuyển phòng','2026-10-05',
'Nhu cầu ở gần lớp học hơn','Được chấp nhận'),

('YC002','HD005','P402','Chuyển phòng','2026-10-08',
'Muốn chuyển sang phòng chất lượng cao','Được chấp nhận'),

('YC003','HD010',NULL,'Trả phòng','2026-10-10',
'Không tiếp tục ở ký túc xá','Được chấp nhận'),

('YC004','HD015',NULL,'Gia hạn hợp đồng','2027-05-25',
'Cần ở thêm để hoàn thành khóa học','Đang xử lý'),

('YC005','HD020','P403','Chuyển phòng','2026-10-15',
'Xung đột sinh hoạt với bạn cùng phòng','Được chấp nhận'),

('YC006','HD025',NULL,'Trả phòng','2026-11-01',
'Chuyển nơi ở','Được chấp nhận'),

('YC007','HD030','P404','Chuyển phòng','2026-11-05',
'Muốn phòng có điều kiện tốt hơn','Từ chối'),

('YC008','HD035',NULL,'Gia hạn hợp đồng','2027-05-20',
'Tiếp tục học kỳ hè','Được chấp nhận'),

('YC009','HD040','P405','Chuyển phòng','2026-11-10',
'Phòng hiện tại quá đông','Đang xử lý'),

('YC010','HD045',NULL,'Trả phòng','2026-12-01',
'Đã tốt nghiệp','Được chấp nhận'),

('YC011','HD050','P303','Chuyển phòng','2026-12-05',
'Muốn ở cùng bạn học','Được chấp nhận'),

('YC012','HD055',NULL,'Gia hạn hợp đồng','2027-05-28',
'Thực tập tại trường','Đang xử lý'),

('YC013','HD060','P202','Chuyển phòng','2026-12-10',
'Thuận tiện đi lại','Từ chối'),

('YC014','HD065',NULL,'Trả phòng','2026-12-15',
'Chuyển về nhà','Được chấp nhận'),

('YC015','HD070','P401','Chuyển phòng','2026-12-20',
'Yêu cầu đổi khu ở','Đang xử lý'),

('YC016','HD075',NULL,'Gia hạn hợp đồng','2027-06-01',
'Tiếp tục học tập','Được chấp nhận'),

('YC017','HD080','P305','Chuyển phòng','2026-12-22',
'Muốn ở cùng lớp','Được chấp nhận'),

('YC018','HD085',NULL,'Trả phòng','2026-12-25',
'Thôi học','Được chấp nhận'),

('YC019','HD090','P204','Chuyển phòng','2026-12-27',
'Không phù hợp môi trường sinh hoạt','Từ chối'),

('YC020','HD095',NULL,'Gia hạn hợp đồng','2027-06-05',
'Chờ tốt nghiệp','Đang xử lý');



INSERT INTO chisodiennuoc
(
    machiso,
    maphong,
    manv,
    thang,
    nam,
    chisodiencu,
    chisodienmoi,
    chisonuoccu,
    chisonuocmoi,
    ngaychot,
    ngayapdung,
    dongiadien,
    dongianuoc
)
VALUES

('CS001','P101','NV001',11,2026,1200,1265,350,362,'2026-11-30','2026-12-01',3500,15000),
('CS002','P102','NV001',11,2026,1150,1218,330,343,'2026-11-30','2026-12-01',3500,15000),
('CS003','P103','NV002',11,2026,980,1050,290,305,'2026-11-30','2026-12-01',3500,15000),
('CS004','P104','NV002',11,2026,1025,1088,300,312,'2026-11-30','2026-12-01',3500,15000),
('CS005','P105','NV003',11,2026,1100,1174,320,334,'2026-11-30','2026-12-01',3500,15000),

('CS006','P201','NV003',11,2026,1450,1530,420,438,'2026-11-30','2026-12-01',3500,15000),
('CS007','P202','NV001',11,2026,1500,1582,430,449,'2026-11-30','2026-12-01',3500,15000),
('CS008','P203','NV004',11,2026,1380,1468,410,427,'2026-11-30','2026-12-01',3500,15000),
('CS009','P204','NV002',11,2026,1420,1501,425,441,'2026-11-30','2026-12-01',3500,15000),
('CS010','P205','NV004',11,2026,1475,1560,440,458,'2026-11-30','2026-12-01',3500,15000),

('CS011','P301','NV001',11,2026,1250,1319,365,379,'2026-11-30','2026-12-01',3500,15000),
('CS012','P302','NV002',11,2026,1300,1375,380,395,'2026-11-30','2026-12-01',3500,15000),
('CS013','P303','NV003',11,2026,1285,1354,372,386,'2026-11-30','2026-12-01',3500,15000),
('CS014','P304','NV004',11,2026,1180,1248,345,359,'2026-11-30','2026-12-01',3500,15000),
('CS015','P305','NV001',11,2026,1225,1294,355,369,'2026-11-30','2026-12-01',3500,15000),

('CS016','P401','NV002',11,2026,1000,1068,295,309,'2026-11-30','2026-12-01',3500,15000),
('CS017','P402','NV003',11,2026,1520,1607,450,468,'2026-11-30','2026-12-01',3500,15000),
('CS018','P403','NV004',11,2026,1350,1426,390,405,'2026-11-30','2026-12-01',3500,15000),
('CS019','P404','NV001',11,2026,1485,1573,435,453,'2026-11-30','2026-12-01',3500,15000),
('CS020','P405','NV002',11,2026,1335,1408,385,399,'2026-11-30','2026-12-01',3500,15000);


INSERT INTO hoadon
(
    mahoadon,
    mahd,
    machiso,
    manvlap,
    manvthu,
    kyhoadon,
    ngaylap,
    hannop,
    tienphong,
    tiendien,
    tiennuoc,
    tiendenbu,
    trangthaithanhtoan,
    hinhthucthanhtoan,
    ngaythanhtoan
)
VALUES

('HD001','HD001','CS001','NV001','NV001','11/2026',
'2026-12-01','2026-12-10',150000,227500,180000,0,
'Đã thanh toán','Chuyển khoản','2026-12-05'),

('HD002','HD006','CS002','NV001','NV002','11/2026',
'2026-12-01','2026-12-10',150000,238000,195000,0,
'Đã thanh toán','Tiền mặt','2026-12-03'),

('HD003','HD011','CS003','NV002','NV003','11/2026',
'2026-12-01','2026-12-10',150000,245000,225000,0,
'Đã thanh toán','Chuyển khoản','2026-12-07'),

('HD004','HD016','CS004','NV002','NV001','11/2026',
'2026-12-01','2026-12-10',150000,220500,180000,0,
'Đã thanh toán','Tiền mặt','2026-12-04'),

('HD005','HD021','CS005','NV003','NV004','11/2026',
'2026-12-01','2026-12-10',150000,259000,210000,0,
'Đã thanh toán','Chuyển khoản','2026-12-08'),

('HD006','HD026','CS006','NV003','NV002','11/2026',
'2026-12-01','2026-12-10',320000,280000,270000,0,
'Đã thanh toán','Chuyển khoản','2026-12-06'),

('HD007','HD031','CS007','NV001',NULL,'11/2026',
'2026-12-01','2026-12-10',320000,287000,285000,0,
'Chưa thanh toán',NULL,NULL),

('HD008','HD036','CS008','NV004','NV003','11/2026',
'2026-12-01','2026-12-10',320000,308000,255000,0,
'Đã thanh toán','Tiền mặt','2026-12-08'),

('HD009','HD041','CS009','NV002',NULL,'11/2026',
'2026-12-01','2026-12-10',320000,283500,240000,0,
'Chưa thanh toán',NULL,NULL),

('HD010','HD046','CS010','NV004','NV001','11/2026',
'2026-12-01','2026-12-10',320000,297500,270000,50000,
'Đã thanh toán','Chuyển khoản','2026-12-09'),

('HD011','HD051','CS011','NV001','NV004','11/2026',
'2026-12-01','2026-12-10',175000,241500,210000,0,
'Đã thanh toán','Tiền mặt','2026-12-03'),

('HD012','HD056','CS012','NV002','NV003','11/2026',
'2026-12-01','2026-12-10',175000,262500,225000,0,
'Đã thanh toán','Chuyển khoản','2026-12-07'),

('HD013','HD061','CS013','NV003','NV002','11/2026',
'2026-12-01','2026-12-10',175000,241500,210000,0,
'Đã thanh toán','Chuyển khoản','2026-12-06'),

('HD014','HD066','CS014','NV004',NULL,'11/2026',
'2026-12-01','2026-12-10',175000,238000,210000,0,
'Chưa thanh toán',NULL,NULL),

('HD015','HD071','CS015','NV001','NV001','11/2026',
'2026-12-01','2026-12-10',175000,241500,210000,0,
'Đã thanh toán','Tiền mặt','2026-12-02'),

('HD016','HD076','CS016','NV002','NV003','11/2026',
'2026-12-01','2026-12-10',150000,238000,210000,0,
'Đã thanh toán','Chuyển khoản','2026-12-04'),

('HD017','HD081','CS017','NV003',NULL,'11/2026',
'2026-12-01','2026-12-10',320000,304500,270000,0,
'Chưa thanh toán',NULL,NULL),

('HD018','HD086','CS018','NV004','NV004','11/2026',
'2026-12-01','2026-12-10',175000,266000,225000,0,
'Đã thanh toán','Tiền mặt','2026-12-09'),

('HD019','HD091','CS019','NV001','NV002','11/2026',
'2026-12-01','2026-12-10',320000,308000,270000,100000,
'Đã thanh toán','Chuyển khoản','2026-12-08'),

('HD020','HD096','CS020','NV002',NULL,'11/2026',
'2026-12-01','2026-12-10',175000,255500,210000,0,
'Chưa thanh toán',NULL,NULL);

INSERT INTO phong_thietbi
(maphong, mathietbi, soluong, tinhtrang)
VALUES
('P101','TB001',4,'Tốt'),
('P101','TB002',4,'Tốt'),
('P101','TB003',4,'Tốt'),
('P101','TB004',2,'Tốt'),
('P101','TB005',4,'Tốt'),

('P102','TB001',4,'Tốt'),
('P102','TB002',4,'Tốt'),
('P102','TB003',4,'Tốt'),
('P102','TB004',2,'Tốt'),
('P102','TB005',4,'Tốt'),

('P103','TB001',4,'Tốt'),
('P103','TB002',4,'Tốt'),
('P103','TB003',4,'Tốt'),
('P103','TB004',2,'Tốt'),
('P103','TB005',4,'Tốt'),

('P104','TB001',4,'Hỏng nhẹ'),
('P104','TB002',4,'Tốt'),
('P104','TB003',4,'Tốt'),
('P104','TB004',2,'Tốt'),
('P104','TB005',4,'Tốt'),

('P105','TB001',4,'Tốt'),
('P105','TB002',4,'Tốt'),
('P105','TB003',4,'Tốt'),
('P105','TB004',2,'Tốt'),
('P105','TB005',4,'Hỏng'),


('P201','TB001',2,'Tốt'),
('P201','TB002',2,'Tốt'),
('P201','TB003',2,'Tốt'),
('P201','TB004',1,'Tốt'),
('P201','TB005',2,'Tốt'),

('P202','TB001',2,'Tốt'),
('P202','TB002',2,'Tốt'),
('P202','TB003',2,'Tốt'),
('P202','TB004',1,'Tốt'),
('P202','TB005',2,'Tốt'),

('P203','TB001',2,'Tốt'),
('P203','TB002',2,'Tốt'),
('P203','TB003',2,'Tốt'),
('P203','TB004',1,'Đang sửa'),
('P203','TB005',2,'Tốt'),

('P204','TB001',2,'Tốt'),
('P204','TB002',2,'Tốt'),
('P204','TB003',2,'Tốt'),
('P204','TB004',1,'Tốt'),
('P204','TB005',2,'Tốt'),

('P205','TB001',2,'Tốt'),
('P205','TB002',2,'Tốt'),
('P205','TB003',2,'Tốt'),
('P205','TB004',1,'Tốt'),
('P205','TB005',2,'Tốt'),

('P301','TB001',3,'Tốt'),
('P301','TB002',3,'Tốt'),
('P301','TB003',3,'Tốt'),
('P301','TB004',1,'Tốt'),
('P301','TB005',3,'Tốt'),

('P302','TB001',3,'Tốt'),
('P302','TB002',3,'Tốt'),
('P302','TB003',3,'Tốt'),
('P302','TB004',1,'Tốt');

INSERT INTO YEUCAUSUACHUA
(
    mayeucau,
    masv,
    maphong,
    manv,
    ngaybao,
    trangthai,
    ketqua,
    chiphidenbu
)
VALUES

('SC001','SV005','P105','NV001','2026-10-05',
'Đã hoàn thành',
'Thay bóng đèn mới',
0),

('SC002','SV012','P104','NV002','2026-10-08',
'Đã hoàn thành',
'Sửa quạt điện bị kẹt',
0),

('SC003','SV018','P203','NV003','2026-10-10',
'Đang xử lý',
'Kiểm tra hệ thống điện',
0),

('SC004','SV023','P304','NV001','2026-10-12',
'Đã hoàn thành',
'Thay giường tầng bị hỏng',
150000),

('SC005','SV027','P403',NULL,'2026-10-15',
'Mới tiếp nhận',
'Chưa phân công xử lý',
0),

('SC006','SV031','P201','NV002','2026-10-18',
'Đã hoàn thành',
'Thay quạt điện',
50000),

('SC007','SV036','P202','NV004','2026-10-20',
'Đang xử lý',
'Kiểm tra bàn học bị gãy',
0),

('SC008','SV040','P101','NV003','2026-10-21',
'Đã hoàn thành',
'Sửa hệ thống chiếu sáng',
0),

('SC009','SV045','P404',NULL,'2026-10-22',
'Mới tiếp nhận',
'Chờ xác minh nguyên nhân',
0),

('SC010','SV050','P305','NV001','2026-10-25',
'Đã hoàn thành',
'Thay ghế nhựa bị vỡ',
100000),

('SC011','SV055','P402','NV002','2026-10-26',
'Đã hoàn thành',
'Sửa quạt điện',
0),

('SC012','SV060','P103','NV004','2026-10-28',
'Đang xử lý',
'Kiểm tra ổ cắm điện',
0),

('SC013','SV065','P204','NV003','2026-11-01',
'Đã hoàn thành',
'Thay bóng đèn',
0),

('SC014','SV070','P303','NV001','2026-11-03',
'Đã hoàn thành',
'Sửa bàn học',
80000),

('SC015','SV075','P401',NULL,'2026-11-05',
'Mới tiếp nhận',
'Chưa bố trí nhân viên',
0),

('SC016','SV080','P205','NV002','2026-11-08',
'Đã hoàn thành',
'Sửa giường tầng',
200000),

('SC017','SV085','P302','NV004','2026-11-10',
'Đang xử lý',
'Kiểm tra quạt điện',
0),

('SC018','SV090','P102','NV001','2026-11-12',
'Đã hoàn thành',
'Thay đèn chiếu sáng',
0),

('SC019','SV095','P405','NV003','2026-11-15',
'Đã hoàn thành',
'Sửa ghế nhựa',
50000),

('SC020','SV100','P203',NULL,'2026-11-18',
'Mới tiếp nhận',
'Đang chờ xử lý',
0);


INSERT INTO CT_SUACHUA
(
    mayeucau,
    mathietbi,
    noidunghong
)
VALUES

('SC001','TB005','Bóng đèn bị cháy'),
('SC002','TB004','Quạt điện quay yếu và phát tiếng ồn'),
('SC003','TB004','Hệ thống điện cấp cho quạt không ổn định'),

('SC004','TB001','Thanh giường tầng bị gãy'),
('SC004','TB003','Ghế nhựa bị nứt'),

('SC005','TB004','Quạt điện không hoạt động'),

('SC006','TB004','Quạt điện cháy động cơ'),

('SC007','TB002','Bàn học bị gãy chân'),
('SC007','TB003','Ghế nhựa bị lung lay'),

('SC008','TB005','Đèn chiếu sáng nhấp nháy'),

('SC009','TB001','Giường tầng có dấu hiệu cong vênh'),

('SC010','TB003','Ghế nhựa bị vỡ'),

('SC011','TB004','Quạt điện chạy không đều'),

('SC012','TB004','Ổ cắm điện gần quạt bị hỏng'),

('SC013','TB005','Bóng đèn hỏng'),

('SC014','TB002','Mặt bàn học bị nứt'),

('SC015','TB004','Quạt điện không quay'),

('SC016','TB001','Khung giường tầng bị cong'),

('SC017','TB004','Quạt điện phát tiếng kêu lớn'),

('SC018','TB005','Đèn chiếu sáng bị cháy'),

('SC019','TB003','Ghế nhựa bị gãy chân'),

('SC020','TB004','Quạt điện ngừng hoạt động');


INSERT INTO VIPHAM
(
    mavp,
    masv,
    maphong,
    manv,
    ngayvipham,
    noidungvipham,
    hinhthucxuly
)
VALUES

('VP001','SV003','P101','NV001','2026-09-15',
'Gây mất trật tự sau 22h','Nhắc nhở'),

('VP002','SV008','P102','NV002','2026-09-22',
'Không vệ sinh phòng theo quy định','Nhắc nhở'),

('VP003','SV012','P103','NV003','2026-10-01',
'Sử dụng thiết bị điện không đăng ký','Cảnh cáo'),

('VP004','SV018','P104','NV001','2026-10-05',
'Hút thuốc trong khu nội trú','Cảnh cáo'),

('VP005','SV025','P105','NV005','2026-10-10',
'Tự ý đổi chỗ ở trong phòng','Nhắc nhở'),

('VP006','SV031','P201','NV002','2026-10-12',
'Tiếp khách quá giờ quy định','Cảnh cáo'),

('VP007','SV037','P202','NV003','2026-10-15',
'Gây tiếng ồn ảnh hưởng phòng khác','Nhắc nhở'),

('VP008','SV042','P203','NV001','2026-10-20',
'Vi phạm quy định sử dụng điện','Cảnh cáo'),

('VP009','SV048','P204','NV002','2026-10-25',
'Làm hỏng tài sản ký túc xá','Cảnh cáo'),

('VP010','SV053','P205','NV004','2026-11-01',
'Không chấp hành kiểm tra phòng','Nhắc nhở'),

('VP011','SV061','P301','NV003','2026-11-03',
'Tự ý đưa người ngoài vào ở qua đêm','Cảnh cáo'),

('VP012','SV069','P302','NV001','2026-11-05',
'Gây mất vệ sinh khu ở','Nhắc nhở'),

('VP013','SV074','P303','NV002','2026-11-10',
'Tái phạm nhiều lần quy định nội trú','Cảnh cáo'),

('VP014','SV082','P401','NV004','2026-11-15',
'Đánh bạc trong khuôn viên ký túc xá','Cấm ở KTX'),

('VP015','SV088','P402','NV003','2026-11-18',
'Sử dụng chất kích thích trong KTX','Cấm ở KTX'),

('VP016','SV091','P403','NV001','2026-11-20',
'Tự ý sửa chữa thiết bị điện','Cảnh cáo'),

('VP017','SV095','P404','NV002','2026-11-22',
'Không thực hiện nghĩa vụ đóng phí đúng hạn','Nhắc nhở'),

('VP018','SV099','P405','NV005','2026-11-25',
'Gây hư hỏng tài sản chung','Cảnh cáo');

INSERT INTO TAMTRU
(
    matamtru,
    masv,
    maphong,
    manv,
    ngaylap,
    ngaybatdau
)
VALUES

('TT001','SV001','P101','NV001','2026-09-01','2026-09-01'),
('TT002','SV005','P101','NV002','2026-09-01','2026-09-01'),
('TT003','SV010','P102','NV001','2026-09-02','2026-09-02'),
('TT004','SV015','P103','NV003','2026-09-03','2026-09-03'),
('TT005','SV020','P104','NV005','2026-09-05','2026-09-05'),

('TT006','SV025','P105','NV002','2026-09-06','2026-09-06'),
('TT007','SV030','P201','NV003','2026-09-07','2026-09-07'),
('TT008','SV035','P202','NV004','2026-09-08','2026-09-08'),
('TT009','SV040','P203','NV005','2026-09-09','2026-09-09'),
('TT010','SV045','P204','NV002','2026-09-10','2026-09-10'),

('TT011','SV050','P205','NV003','2026-09-11','2026-09-11'),
('TT012','SV055','P301','NV004','2026-09-12','2026-09-12'),
('TT013','SV060','P302','NV001','2026-09-13','2026-09-13'),
('TT014','SV065','P303','NV002','2026-09-14','2026-09-14'),
('TT015','SV070','P304','NV003','2026-09-15','2026-09-15'),

('TT016','SV075','P305','NV004','2026-09-16','2026-09-16'),
('TT017','SV080','P401','NV001','2026-09-17','2026-09-17'),
('TT018','SV085','P402','NV005','2026-09-18','2026-09-18'),
('TT019','SV090','P403','NV003','2026-09-19','2026-09-19'),
('TT020','SV095','P404','NV004','2026-09-20','2026-09-20');
