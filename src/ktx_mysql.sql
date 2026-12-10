CREATE DATABASE IF NOT EXISTS `QLY_KTX_Mk3` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `QLY_KTX_Mk3`;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `CSVC`;
CREATE TABLE `CSVC` (
  `Id` CHAR(10) NOT NULL,
  `MaPhong` CHAR(10) NOT NULL,
  `TenVatTu` VARCHAR(100) NOT NULL,
  `NgayThem` DATE NULL,
  `GhiChu` TEXT NULL,
  `TinhTrang` TEXT NULL,
  PRIMARY KEY (`Id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `Day`;
CREATE TABLE `Day` (
  `MaDay` CHAR(10) NOT NULL,
  `TenDay` CHAR(10) NOT NULL,
  `GioiTinh` CHAR(10) NOT NULL,
  `TinhTrang` CHAR(10) NOT NULL,
  PRIMARY KEY (`MaDay`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `HoaDon`;
CREATE TABLE `HoaDon` (
  `MaHD` CHAR(10) NOT NULL,
  `MaPhong` CHAR(10) NOT NULL,
  `NgayTaoHD` DATE NOT NULL,
  PRIMARY KEY (`MaHD`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `HopDong`;
CREATE TABLE `HopDong` (
  `ID_HopDong` CHAR(10) NOT NULL,
  `IDQuanLy` CHAR(20) NOT NULL,
  `MSSV` CHAR(20) NOT NULL,
  `MaPhong` CHAR(10) NOT NULL,
  `SoTienTra` INT NOT NULL,
  `HanTra` DATE NOT NULL,
  `TinhTrang` INT NOT NULL,
  `NgayDangKy` DATE NOT NULL,
  `NgayKetThuc` DATE NOT NULL,
  `NgayRoiDi` DATE NULL,
  PRIMARY KEY (`ID_HopDong`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `LoaiPhong`;
CREATE TABLE `LoaiPhong` (
  `MaLoaiPhong` CHAR(10) NOT NULL,
  `TenLoaiPhong` CHAR(10) NOT NULL,
  `GiaTien` INT NULL,
  PRIMARY KEY (`MaLoaiPhong`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `PhatSinh`;
CREATE TABLE `PhatSinh` (
  `MaPS` CHAR(10) NOT NULL,
  `TenPS` CHAR(50) NOT NULL,
  `GiaTienPS` INT NOT NULL,
  `DonViTinh` CHAR(10) NOT NULL,
  PRIMARY KEY (`MaPS`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `Phong`;
CREATE TABLE `Phong` (
  `MaPhong` CHAR(10) NOT NULL,
  `MaDay` CHAR(10) NOT NULL,
  `ToiThieu` INT NOT NULL,
  `ToiDa` INT NOT NULL,
  `TinhTrang` INT NOT NULL,
  `MaLoaiPhong` CHAR(10) NOT NULL,
  PRIMARY KEY (`MaPhong`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `PS_Phong`;
CREATE TABLE `PS_Phong` (
  `MaPS_Phong` CHAR(10) NOT NULL,
  `MaHD` CHAR(10) NOT NULL,
  `MaPS` CHAR(10) NOT NULL,
  `NgayPS` DATE NOT NULL,
  `SL` INT NOT NULL,
  PRIMARY KEY (`MaPS_Phong`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `QuanLy`;
CREATE TABLE `QuanLy` (
  `IDQuanLy` CHAR(20) NOT NULL,
  `Ten` CHAR(40) NOT NULL,
  `SDT` CHAR(15) NOT NULL,
  `TTKQuanLy` CHAR(30) NOT NULL,
  PRIMARY KEY (`IDQuanLy`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `Role`;
CREATE TABLE `Role` (
  `ID_role` INT NOT NULL,
  `TenRole` CHAR(20) NOT NULL,
  PRIMARY KEY (`ID_role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `SinhVien`;
CREATE TABLE `SinhVien` (
  `MSSV` CHAR(20) NOT NULL,
  `Ten` CHAR(100) NOT NULL,
  `NgaySinh` DATE NOT NULL,
  `GioiTinh` CHAR(5) NOT NULL,
  `QueQuan` CHAR(50) NOT NULL,
  `SDT` CHAR(15) NOT NULL,
  `DiaChi` VARCHAR(100) NOT NULL,
  `TTKSinhVien` CHAR(30) NOT NULL,
  PRIMARY KEY (`MSSV`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `TaiKhoan`;
CREATE TABLE `TaiKhoan` (
  `TenTK` CHAR(30) NOT NULL,
  `MatKhau` CHAR(10) NOT NULL,
  `Email` CHAR(40) NOT NULL,
  `ID_role` INT NOT NULL,
  PRIMARY KEY (`TenTK`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

DROP TABLE IF EXISTS `ThanNhan`;
CREATE TABLE `ThanNhan` (
  `MSSV` CHAR(20) NOT NULL,
  `TenNgThan` CHAR(20) NOT NULL,
  `DiaChiNgThan` CHAR(100) NOT NULL,
  `SDTNgThan` CHAR(20) NOT NULL,
  PRIMARY KEY (`MSSV`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `CSVC` (`Id`, `MaPhong`, `TenVatTu`, `NgayThem`, `GhiChu`, `TinhTrang`) VALUES ('VT7235266 ', 'I03       ', 'Bóng đèn', '2021-05-11', 'KKK', 'Ai biết');
INSERT INTO `CSVC` (`Id`, `MaPhong`, `TenVatTu`, `NgayThem`, `GhiChu`, `TinhTrang`) VALUES ('VT7801992 ', 'H01       ', 'Ai biết', '2021-05-11', 'Kkkk :v', 'Cháy');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('H         ', 'Dãy H     ', 'Nam       ', '          ');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('I         ', 'Dãy I     ', 'Nam       ', 'trống     ');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('J         ', 'Dãy J     ', 'Nam       ', '          ');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('K         ', 'Dãy K     ', 'Nữ        ', '          ');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('M         ', 'Dãy M     ', 'Nữ        ', '          ');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('N         ', 'Dãy N     ', 'Nữ        ', '          ');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('P         ', 'Dãy P     ', 'Nữ        ', '          ');
INSERT INTO `Day` (`MaDay`, `TenDay`, `GioiTinh`, `TinhTrang`) VALUES ('Q         ', 'Dãy Q     ', 'Nam       ', '          ');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD01      ', 'I01       ', '2021-05-12');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD010     ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD02      ', 'I02       ', '2021-05-12');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD03      ', 'I03       ', '2021-05-12');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD04      ', 'H01       ', '2021-05-15');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD05      ', 'I03       ', '2021-05-15');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD06      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD07      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD08      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD09      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD11      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD12      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD13      ', 'J01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD14      ', 'I02       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD15      ', 'I02       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD16      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD17      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD18      ', 'I01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD19      ', 'H01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD20      ', 'Q01       ', '2021-06-06');
INSERT INTO `HoaDon` (`MaHD`, `MaPhong`, `NgayTaoHD`) VALUES ('HD21      ', 'M01       ', '2021-06-06');
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD1       ', 'admin1              ', 'NDVSDVV             ', 'I03       ', 2100000, '2021-05-01', 1, '2021-04-17', '2021-09-17', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD10      ', 'admin               ', 'VBJDFNB             ', 'I03       ', 2100000, '2021-05-06', 1, '2021-04-22', '2021-09-22', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD11      ', 'admin               ', 'CDV                 ', 'H01       ', 2100000, '2021-05-06', 1, '2021-04-22', '2021-09-22', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD12      ', 'admin               ', 'FEWF                ', 'H01       ', 2100000, '2021-05-07', 1, '2021-04-23', '2021-09-23', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD13      ', 'admin               ', 'VSAVAS              ', 'H05       ', 2100000, '2021-05-07', 1, '2021-04-23', '2021-09-23', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD14      ', 'admin1              ', 'DQFSC               ', 'K01       ', 2100000, '2021-05-13', 1, '2021-04-29', '2021-09-29', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD15      ', 'admin               ', 'N12332              ', 'I02       ', 2100000, '2021-06-20', 1, '2021-06-06', '2021-11-06', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD17      ', 'admin               ', 'DGEW DFWE           ', 'I02       ', 2100000, '2021-06-20', 1, '2021-06-06', '2021-11-06', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD2       ', 'admin1              ', 'SADASDASD           ', 'I07       ', 600000, '2021-05-01', 0, '2020-04-17', '2020-09-17', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD3       ', 'admin               ', 'CSACA               ', 'H01       ', 2100000, '2021-05-01', 0, '2020-04-17', '2020-09-17', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD4       ', 'admin               ', 'N18DCCN172          ', 'I05       ', 1650000, '2021-05-02', 1, '2021-04-18', '2021-09-18', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD5       ', 'admin               ', 'DBSBSDB             ', 'I03       ', 2100000, '2021-05-04', 0, '2019-04-20', '2019-09-20', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD6       ', 'admin               ', 'FQF  FDWRV          ', 'I03       ', 2100000, '2021-05-04', 1, '2021-04-20', '2021-09-20', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD7       ', 'admin               ', 'WDQFWVQ GEWB        ', 'I03       ', 2100000, '2021-05-04', 0, '2019-04-20', '2019-09-20', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD8       ', 'admin               ', 'WQCQ FQW            ', 'I03       ', 2100000, '2021-05-04', 1, '2021-04-20', '2021-09-20', NULL);
INSERT INTO `HopDong` (`ID_HopDong`, `IDQuanLy`, `MSSV`, `MaPhong`, `SoTienTra`, `HanTra`, `TinhTrang`, `NgayDangKy`, `NgayKetThuc`, `NgayRoiDi`) VALUES ('HD9       ', 'admin               ', 'DWQD                ', 'I05       ', 1650000, '2021-05-04', 0, '2017-04-18', '2017-09-20', NULL);
INSERT INTO `LoaiPhong` (`MaLoaiPhong`, `TenLoaiPhong`, `GiaTien`) VALUES ('L1        ', 'Dịch Vụ 1 ', 420000);
INSERT INTO `LoaiPhong` (`MaLoaiPhong`, `TenLoaiPhong`, `GiaTien`) VALUES ('L2        ', 'Dịch Vụ 2 ', 330000);
INSERT INTO `LoaiPhong` (`MaLoaiPhong`, `TenLoaiPhong`, `GiaTien`) VALUES ('L3        ', 'Thường    ', 120000);
INSERT INTO `PhatSinh` (`MaPS`, `TenPS`, `GiaTienPS`, `DonViTinh`) VALUES ('PS01      ', 'Điện                                              ', 3000, 'kW        ');
INSERT INTO `PhatSinh` (`MaPS`, `TenPS`, `GiaTienPS`, `DonViTinh`) VALUES ('PS02      ', 'Nước                                              ', 4000, 'm3        ');
INSERT INTO `PhatSinh` (`MaPS`, `TenPS`, `GiaTienPS`, `DonViTinh`) VALUES ('PS03      ', 'Wifi                                              ', 180000, 'tháng     ');
INSERT INTO `PhatSinh` (`MaPS`, `TenPS`, `GiaTienPS`, `DonViTinh`) VALUES ('PS04      ', 'Giữ xe                                            ', 3000, 'ngày      ');
INSERT INTO `PhatSinh` (`MaPS`, `TenPS`, `GiaTienPS`, `DonViTinh`) VALUES ('PS5       ', 'Bia                                               ', 330000, 'thùng     ');
INSERT INTO `PhatSinh` (`MaPS`, `TenPS`, `GiaTienPS`, `DonViTinh`) VALUES ('PS6       ', 'Rượu nếp                                          ', 20000, 'lít       ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('H01       ', 'H         ', 6, 10, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('H02       ', 'H         ', 6, 12, 0, 'L3        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('H03       ', 'H         ', 8, 13, 1, 'L2        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('H04       ', 'H         ', 9, 12, 0, 'L3        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('H05       ', 'H         ', 8, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('H06       ', 'H         ', 12, 12, 1, 'L2        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I01       ', 'I         ', 8, 12, 1, 'L2        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I02       ', 'I         ', 8, 10, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I03       ', 'I         ', 8, 10, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I04       ', 'I         ', 8, 12, 1, 'L2        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I05       ', 'I         ', 8, 12, 1, 'L2        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I06       ', 'I         ', 8, 12, 1, 'L3        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I07       ', 'I         ', 8, 12, 0, 'L3        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I08       ', 'I         ', 8, 12, 0, 'L3        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I09       ', 'I         ', 8, 10, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('I10       ', 'I         ', 6, 10, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('J01       ', 'J         ', 10, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('J02       ', 'J         ', 8, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('K01       ', 'K         ', 6, 10, 0, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('K02       ', 'K         ', 12, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('M01       ', 'M         ', 4, 12, 0, 'L3        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('M02       ', 'M         ', 12, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('N01       ', 'N         ', 12, 12, 0, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('N02       ', 'N         ', 12, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('P01       ', 'P         ', 10, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('P02       ', 'P         ', 12, 12, 0, 'L2        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('P03       ', 'P         ', 12, 12, 0, 'L2        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('Q01       ', 'Q         ', 12, 12, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('Q02       ', 'Q         ', 12, 8, 1, 'L1        ');
INSERT INTO `Phong` (`MaPhong`, `MaDay`, `ToiThieu`, `ToiDa`, `TinhTrang`, `MaLoaiPhong`) VALUES ('Q03       ', 'Q         ', 12, 12, 1, 'L3        ');
INSERT INTO `PS_Phong` (`MaPS_Phong`, `MaHD`, `MaPS`, `NgayPS`, `SL`) VALUES ('PSP01     ', 'HD01      ', 'PS01      ', '2021-06-06', 10);
INSERT INTO `PS_Phong` (`MaPS_Phong`, `MaHD`, `MaPS`, `NgayPS`, `SL`) VALUES ('PSP02     ', 'HD13      ', 'PS01      ', '2021-06-06', 12);
INSERT INTO `PS_Phong` (`MaPS_Phong`, `MaHD`, `MaPS`, `NgayPS`, `SL`) VALUES ('PSP03     ', 'HD18      ', 'PS01      ', '2021-06-06', 12);
INSERT INTO `PS_Phong` (`MaPS_Phong`, `MaHD`, `MaPS`, `NgayPS`, `SL`) VALUES ('PSP04     ', 'HD19      ', 'PS01      ', '2021-06-06', 31);
INSERT INTO `PS_Phong` (`MaPS_Phong`, `MaHD`, `MaPS`, `NgayPS`, `SL`) VALUES ('PSP05     ', 'HD20      ', 'PS01      ', '2021-06-06', 21);
INSERT INTO `PS_Phong` (`MaPS_Phong`, `MaHD`, `MaPS`, `NgayPS`, `SL`) VALUES ('PSP06     ', 'HD21      ', 'PS02      ', '2021-06-06', 123);
INSERT INTO `QuanLy` (`IDQuanLy`, `Ten`, `SDT`, `TTKQuanLy`) VALUES ('admin               ', 'Thầy Thành                              ', '03125645616    ', 'admin                         ');
INSERT INTO `QuanLy` (`IDQuanLy`, `Ten`, `SDT`, `TTKQuanLy`) VALUES ('admin1              ', 'Sơn                                     ', '0000002502     ', 'admin1                        ');
INSERT INTO `QuanLy` (`IDQuanLy`, `Ten`, `SDT`, `TTKQuanLy`) VALUES ('SV                  ', 'Sinh Vien                               ', '4324325252     ', 'SV                            ');
INSERT INTO `Role` (`ID_role`, `TenRole`) VALUES (0, 'user                ');
INSERT INTO `Role` (`ID_role`, `TenRole`) VALUES (1, 'admin               ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('CDV                 ', 'VÀNG ĐỨC THẮNG                                                                                      ', '1232-01-01', 'Nam  ', 'Tây Ninh                                          ', '2343212343     ', 'Tây Ninh', 'cdv                           ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('CSACA               ', 'LƯƠNG VĂN GIÀU                                                                                      ', '2222-02-02', 'Nam  ', 'Cần Thơ                                           ', '1234567890     ', 'Bến Ninh kiều', 'csaca                         ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('DBSBSDB             ', 'MAI THIÊN AN                                                                                        ', '2000-02-19', 'Nam  ', 'Hà Nội                                            ', '2561245612     ', 'Hà Nội', 'dbsbsdb                       ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('DGEW DFWE           ', 'qgfv  dfv                                                                                           ', '2000-02-11', 'Nam  ', 'Bình Phước                                        ', '2554365214     ', 'Bình Phước', 'dgew dfwe                     ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('DQFSC               ', 'VÕ ĐẶNG KẾ	ĐỊNH                                                                                     ', '2000-01-11', 'Nam  ', 'Tp HCM                                            ', '2562356269     ', 'Tp HCM', 'dqfsc                         ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('DWQD                ', 'LÊ TRỌNG ĐẠT                                                                                        ', '1230-12-11', 'Nam  ', 'Vũng Tàu                                          ', '1234567890     ', 'Vũng Tàu', 'dwqd                          ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('FEWF                ', 'BÙI PHI LONG                                                                                        ', '1111-01-01', 'Nam  ', 'Cà Mau                                            ', '2574544538     ', 'Cà Mau', 'fewf                          ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('FQF  FDWRV          ', 'NGUYỄN DUY HUY HOÀNG                                                                                ', '2000-11-11', 'Nữ   ', 'Đắk Lắk                                           ', '1558245625     ', 'Đắk Lắk', 'fqf  fdwrv                    ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('N12332              ', 'NGUYỄN VĂN A                                                                                        ', '1999-01-15', 'Nữ   ', 'Bình Thuận                                        ', '1231256425     ', 'Nha Trang', 'n12332                        ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('N18DCCN172          ', 'TRỊNH THANH BÌNH                                                                                    ', '2000-05-11', 'Nam  ', 'Tiền Giang                                        ', '0816397011     ', 'Cái Bè', 'N18DCCN172                    ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('NDVSDVV             ', 'NGUYỄN TRƯƠNG MINH THƯ                                                                              ', '2000-04-15', 'Nữ   ', 'Đồng Nai                                          ', '1234567890     ', 'Đồng Nai', 'ndvsdvv                       ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('SADASDASD           ', 'NGUYEN THỊ HOA                                                                                      ', '2003-01-01', 'Nữ   ', 'Bình Thuận                                        ', '0866512323     ', 'Hang Sơn Đoàng', 'sadasdasd                     ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('VBJDFNB             ', 'HUỲNH NGUYỄN QUỐC KHÁNH                                                                             ', '2000-02-12', 'Nam  ', 'Gia Lai                                           ', '0123548975     ', 'Gia Lai', 'vbjdfnb                       ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('VSAVAS              ', 'ĐINH MINH	THÔNG                                                                                     ', '2000-02-15', 'Nam  ', 'Quảng Trị                                         ', '1234545674     ', 'Quảng trị', 'vsavas                        ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('WDQFWVQ GEWB        ', 'NGUYỄN THỊ THẢO NGUYÊN                                                                              ', '2000-03-23', 'Nữ   ', 'Vũng Tàu                                          ', '1233452562     ', 'Vũng Tàu', 'wdqfwvq gewb                  ');
INSERT INTO `SinhVien` (`MSSV`, `Ten`, `NgaySinh`, `GioiTinh`, `QueQuan`, `SDT`, `DiaChi`, `TTKSinhVien`) VALUES ('WQCQ FQW            ', 'ĐỖ THỊ TÂM                                                                                          ', '3333-12-12', 'Nữ   ', 'Thanh Hóa                                         ', '2156325945     ', 'Thanh Hóa', 'wqcq fqw                      ');
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('2414                          ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('admin                         ', '123       ', 'admin@gmail.com                         ', 0);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('admin1                        ', '123       ', 'admin@gmail.com                         ', 0);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('CDV                           ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('CSACA                         ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('Cuong123                      ', '123       ', 'cuongnguyen123@gmail.com                ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('ĐÀGDSG                        ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('DBSBSDB                       ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('DGEW DFWE                     ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('DGWBFDERRE                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('DQFSC                         ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('DSADASAD                      ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('DWQD                          ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('fafqf                         ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('FEWF                          ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('FQF  FDWRV                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('gwagewg                       ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('Hang0203                      ', '123       ', 'hangnguyen0203@gmail.com                ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('N12332                        ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('N12DCCD123                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('N18DCCN111                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('N18DCCN112                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('N18DCCN172                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('n18dckt111                    ', '123       ', 'n18dcckt111@                            ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('N40DCCN111                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('NDVSDVV                       ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('RWQTB UTWE                    ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('SADASDASD                     ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('Sang                          ', '123       ', 'luongsang010@gmail.com                  ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('savfa                         ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('SAVSAV                        ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('SV                            ', '123       ', '                                        ', 0);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('VBJDFNB                       ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('VFDBFDBFD                     ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('vfsvsdvd                      ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('VSAVAS                        ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('vsdv                          ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('WDQFWVQ GEWB                  ', '123       ', '                                        ', 1);
INSERT INTO `TaiKhoan` (`TenTK`, `MatKhau`, `Email`, `ID_role`) VALUES ('WQCQ FQW                      ', '123       ', '                                        ', 1);
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('2414                ', 'WETFDH FE           ', 'RGWGB FHE                                                                                           ', '431545732           ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('cdv                 ', 'dqfwq               ', 'qfve                                                                                                ', '2132321             ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('csaca               ', 'csacasc             ', 'csacascac                                                                                           ', '4124141             ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('ĐÀGDSG              ', 'sfafs               ', 'dsfsd                                                                                               ', '1235648987          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('dbsbsdb             ', ' a sa               ', ' sa                                                                                                 ', '1665632             ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('dgew dfwe           ', 'fasf                ', 'Bình Phước                                                                                          ', '2315684562          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('dgwbfderre          ', 'cwefe dfberg        ', 'gergefn bre                                                                                         ', '521443554           ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('dqfsc               ', 'cwqw qwc cav        ', 'c sdcvw cv                                                                                          ', '256589              ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('dsadasad            ', 'sdwqd               ', 'dqfqf                                                                                               ', '12321321            ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('dwqd                ', 'cqrc rrrrwe         ', 'ewqwc                                                                                               ', '41421               ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('fafqf               ', 'qwqffqw             ', ' fqf                                                                                                ', '2595252852          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('fewf                ', 'rvrev               ', 'vr3v  re                                                                                            ', '4725725             ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('fqf  fdwrv          ', 'wdqfvb ebreb        ', 'ewfb rthren ưef                                                                                     ', '15755               ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('n12332              ', 'Nguyen Van C        ', 'Bình THuận                                                                                          ', '1235564625          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('N18DCCN111          ', 'Cha                 ', 'Tây Ninh                                                                                            ', '16482256356         ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('n18dccn112          ', 'Cha                 ', 'Can Giuoc                                                                                           ', '0908851752          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('N18DCCN172          ', 'Ba của Bình         ', 'Cái Răng                                                                                            ', '0908851752          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('N40DCCN111          ', 'Dũng Lò Voi         ', 'Bình Dương                                                                                          ', '1231235689          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('ndvsdvv             ', 'dsfdsg              ', 'dsgdsg                                                                                              ', '53252352352         ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('rwqtb utwe          ', '3bwt3v43bt          ', '46b543643                                                                                           ', 'b436b               ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('sadasdasd           ', 'ascascas            ', 'ascsacsa acas                                                                                       ', '1232142141244       ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('savsav              ', 'asv vavva avs       ', 'ava vafvav                                                                                          ', '1235466             ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('vbjdfnb             ', 'rwgew               ', 'dwgew                                                                                               ', 'bwhgre              ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('vfsvsdvd            ', 'safq dưvwdcw        ', 'fewvdwdvwev                                                                                         ', 'vvevvđvsd           ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('vsavas              ', 'ascsac              ', 'wqc cwqc                                                                                            ', '41532567            ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('vsdv                ', 'cvwevwe             ', 'cưvwev                                                                                              ', 'vưdvewv             ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('wdqfwvq gewb        ', 'wqfwqv ừgb          ', 'gwegwe fqef                                                                                         ', '3232523523          ');
INSERT INTO `ThanNhan` (`MSSV`, `TenNgThan`, `DiaChiNgThan`, `SDTNgThan`) VALUES ('wqcq fqw            ', 'ưqrwqr              ', 'qwqrwq                                                                                              ', '41421               ');

SET FOREIGN_KEY_CHECKS = 1;
