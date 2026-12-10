-- =========================
-- 1. SINHVIEN
-- =========================
CREATE TABLE SINHVIEN (
    MaSV VARCHAR(20) PRIMARY KEY,
    HoDem VARCHAR(50),
    Ten VARCHAR(30),
    NgaySinh DATE,
    GioiTinh VARCHAR(10),
    CCCD VARCHAR(20),
    SoDienThoai VARCHAR(15),
    Email VARCHAR(100),
    Lop VARCHAR(30),
    Khoa VARCHAR(100),
    DiaChi TEXT,
    DoiTuongUuTien VARCHAR(100),
    TyLeMienGiam NUMERIC(5,2) DEFAULT 0
);

-- =========================
-- 2. DANGKY
-- =========================
CREATE TABLE DANGKY (
    MaDK VARCHAR(20) PRIMARY KEY,
    MaSV VARCHAR(20),
    MaLoaiPhong VARCHAR(20),
    NgayNop DATE,
    HocKy VARCHAR(20),
    NamHoc VARCHAR(20),
    TrangThaiDuyet VARCHAR(50),
    LyDo TEXT
);

-- =========================
-- 3. KHUNHA
-- =========================
CREATE TABLE KHUNHA (
    MaKhu VARCHAR(20) PRIMARY KEY,
    TenKhu VARCHAR(100),
    GioiTinhKhu VARCHAR(10),
    MoTa TEXT
);

-- =========================
-- 4. LOAIPHONG
-- =========================
CREATE TABLE LOAIPHONG (
    MaLoaiPhong VARCHAR(20) PRIMARY KEY,
    TenLoaiPhong VARCHAR(100),
    SucChua INT,
    DonGiaPhong NUMERIC(12,2),
    DinhMucDien NUMERIC(10,2),
    DinhMucNuoc NUMERIC(10,2)
);

-- =========================
-- 5. PHONG
-- =========================
CREATE TABLE PHONG (
    MaPhong VARCHAR(20) PRIMARY KEY,
    MaKhu VARCHAR(20),
    MaLoaiPhong VARCHAR(20),
    TenPhong VARCHAR(30),
    TinhTrangPhong VARCHAR(50),
    Tang INT
);

-- =========================
-- 6. NHANVIEN
-- =========================
CREATE TABLE NHANVIEN (
    MaNV VARCHAR(20) PRIMARY KEY,
    HoTen VARCHAR(100),
    SoDienThoai VARCHAR(15),
    Email VARCHAR(100),
    ChucVu VARCHAR(100)
);

-- =========================
-- 7. HOPDONG
-- =========================
CREATE TABLE HOPDONG (
    MaHD VARCHAR(20) PRIMARY KEY,
    MaSV VARCHAR(20),
    MaPhong VARCHAR(20),
    MaNV VARCHAR(20),
    NgayLap DATE,
    NgayBatDau DATE,
    NgayKetThuc DATE,
    TienCoc NUMERIC(12,2),
    DonGiaApDung NUMERIC(12,2),
    TyLeMienGiamApDung NUMERIC(5,2),
    TrangThai VARCHAR(50)
);

-- =========================
-- 8. YEUCAUPHONG
-- =========================
CREATE TABLE YEUCAUPHONG (
    MaYC VARCHAR(20) PRIMARY KEY,
    MaHD VARCHAR(20),
    MaPhongMoi VARCHAR(20),
    LoaiYeuCau VARCHAR(50),
    NgayGui DATE,
    LyDo TEXT,
    KetQuaXuLy VARCHAR(100)
);

-- =========================
-- 9. CHISODIENNUOC
-- =========================
CREATE TABLE CHISODIENNUOC (
    MaChiSo VARCHAR(20) PRIMARY KEY,
    MaPhong VARCHAR(20),
    MaNV VARCHAR(20),
    Thang INT,
    Nam INT,
    ChiSoDienCu NUMERIC(10,2),
    ChiSoDienMoi NUMERIC(10,2),
    ChiSoNuocCu NUMERIC(10,2),
    ChiSoNuocMoi NUMERIC(10,2),
    NgayChot DATE,
    NgayApDung DATE,
    DonGiaDien NUMERIC(12,2),
    DonGiaNuoc NUMERIC(12,2)
);

-- =========================
-- 10. HOADON
-- =========================
CREATE TABLE HOADON (
    MaHoaDon VARCHAR(20) PRIMARY KEY,
    MaHD VARCHAR(20),
    MaChiSo VARCHAR(20),
    MaNVLap VARCHAR(20),
    MaNVThu VARCHAR(20),
    KyHoaDon VARCHAR(20),
    NgayLap DATE,
    HanNop DATE,
    TienPhong NUMERIC(12,2),
    TienDien NUMERIC(12,2),
    TienNuoc NUMERIC(12,2),
    TienDenBu NUMERIC(12,2),
    TrangThaiThanhToan VARCHAR(50),
    HinhThucThanhToan VARCHAR(50),
    NgayThanhToan DATE
);

-- =========================
-- 11. THIETBI
-- =========================
CREATE TABLE THIETBI (
    MaThietBi VARCHAR(20) PRIMARY KEY,
    TenThietBi VARCHAR(100),
    DonViTinh VARCHAR(30),
    DonGiaDenBu NUMERIC(12,2)
);

-- =========================
-- 12. PHONG_THIETBI
-- =========================
CREATE TABLE PHONG_THIETBI (
    MaPhong VARCHAR(20),
    MaThietBi VARCHAR(20),
    SoLuong INT,
    TinhTrang VARCHAR(100),
    PRIMARY KEY (MaPhong, MaThietBi)
);

-- =========================
-- 13. YEUCAUSUACHUA
-- =========================
CREATE TABLE YEUCAUSUACHUA (
    MaYeuCau VARCHAR(20) PRIMARY KEY,
    MaSV VARCHAR(20),
    MaPhong VARCHAR(20),
    MaNV VARCHAR(20),
    NgayBao DATE,
    TrangThai VARCHAR(50),
    KetQua TEXT,
    ChiPhiDenBu NUMERIC(12,2)
);

-- =========================
-- 14. CT_SUACHUA
-- =========================
CREATE TABLE CT_SUACHUA (
    MaYeuCau VARCHAR(20),
    MaThietBi VARCHAR(20),
    NoiDungHong TEXT,
    PRIMARY KEY (MaYeuCau, MaThietBi)
);

-- =========================
-- 15. VIPHAM
-- =========================
CREATE TABLE VIPHAM (
    MaVP VARCHAR(20) PRIMARY KEY,
    MaSV VARCHAR(20),
    MaPhong VARCHAR(20),
    MaNV VARCHAR(20),
    NgayViPham DATE,
    NoiDungViPham TEXT,
    HinhThucXuLy VARCHAR(100)
);

-- =========================
-- 16. TAMTRU
-- =========================
CREATE TABLE TAMTRU (
    MaTamTru VARCHAR(20) PRIMARY KEY,
    MaSV VARCHAR(20),
    MaPhong VARCHAR(20),
    MaNV VARCHAR(20),
    NgayLap DATE,
    NgayBatDau DATE
);

-- =========================
-- KHÓA NGOẠI
-- =========================

ALTER TABLE DANGKY
ADD CONSTRAINT FK_DK_SV
FOREIGN KEY (MaSV) REFERENCES SINHVIEN(MaSV);

ALTER TABLE DANGKY
ADD CONSTRAINT FK_DK_LP
FOREIGN KEY (MaLoaiPhong) REFERENCES LOAIPHONG(MaLoaiPhong);

ALTER TABLE PHONG
ADD CONSTRAINT FK_PHONG_KHU
FOREIGN KEY (MaKhu) REFERENCES KHUNHA(MaKhu);

ALTER TABLE PHONG
ADD CONSTRAINT FK_PHONG_LOAI
FOREIGN KEY (MaLoaiPhong) REFERENCES LOAIPHONG(MaLoaiPhong);

ALTER TABLE HOPDONG
ADD CONSTRAINT FK_HD_SV
FOREIGN KEY (MaSV) REFERENCES SINHVIEN(MaSV);

ALTER TABLE HOPDONG
ADD CONSTRAINT FK_HD_PHONG
FOREIGN KEY (MaPhong) REFERENCES PHONG(MaPhong);

ALTER TABLE HOPDONG
ADD CONSTRAINT FK_HD_NV
FOREIGN KEY (MaNV) REFERENCES NHANVIEN(MaNV);

ALTER TABLE YEUCAUPHONG
ADD CONSTRAINT FK_YCP_HD
FOREIGN KEY (MaHD) REFERENCES HOPDONG(MaHD);

ALTER TABLE YEUCAUPHONG
ADD CONSTRAINT FK_YCP_PHONGMOI
FOREIGN KEY (MaPhongMoi) REFERENCES PHONG(MaPhong);

ALTER TABLE CHISODIENNUOC
ADD CONSTRAINT FK_CSDN_PHONG
FOREIGN KEY (MaPhong) REFERENCES PHONG(MaPhong);

ALTER TABLE CHISODIENNUOC
ADD CONSTRAINT FK_CSDN_NV
FOREIGN KEY (MaNV) REFERENCES NHANVIEN(MaNV);

ALTER TABLE HOADON
ADD CONSTRAINT FK_HDON_HD
FOREIGN KEY (MaHD) REFERENCES HOPDONG(MaHD);

ALTER TABLE HOADON
ADD CONSTRAINT FK_HDON_CSDN
FOREIGN KEY (MaChiSo) REFERENCES CHISODIENNUOC(MaChiSo);

ALTER TABLE HOADON
ADD CONSTRAINT FK_HDON_NVLAP
FOREIGN KEY (MaNVLap) REFERENCES NHANVIEN(MaNV);

ALTER TABLE HOADON
ADD CONSTRAINT FK_HDON_NVTHU
FOREIGN KEY (MaNVThu) REFERENCES NHANVIEN(MaNV);

ALTER TABLE PHONG_THIETBI
ADD CONSTRAINT FK_PTB_PHONG
FOREIGN KEY (MaPhong) REFERENCES PHONG(MaPhong);

ALTER TABLE PHONG_THIETBI
ADD CONSTRAINT FK_PTB_TB
FOREIGN KEY (MaThietBi) REFERENCES THIETBI(MaThietBi);

ALTER TABLE YEUCAUSUACHUA
ADD CONSTRAINT FK_YCSC_SV
FOREIGN KEY (MaSV) REFERENCES SINHVIEN(MaSV);

ALTER TABLE YEUCAUSUACHUA
ADD CONSTRAINT FK_YCSC_PHONG
FOREIGN KEY (MaPhong) REFERENCES PHONG(MaPhong);

ALTER TABLE YEUCAUSUACHUA
ADD CONSTRAINT FK_YCSC_NV
FOREIGN KEY (MaNV) REFERENCES NHANVIEN(MaNV);

ALTER TABLE CT_SUACHUA
ADD CONSTRAINT FK_CTSC_YC
FOREIGN KEY (MaYeuCau) REFERENCES YEUCAUSUACHUA(MaYeuCau);

ALTER TABLE CT_SUACHUA
ADD CONSTRAINT FK_CTSC_TB
FOREIGN KEY (MaThietBi) REFERENCES THIETBI(MaThietBi);

ALTER TABLE VIPHAM
ADD CONSTRAINT FK_VP_SV
FOREIGN KEY (MaSV) REFERENCES SINHVIEN(MaSV);

ALTER TABLE VIPHAM
ADD CONSTRAINT FK_VP_PHONG
FOREIGN KEY (MaPhong) REFERENCES PHONG(MaPhong);

ALTER TABLE VIPHAM
ADD CONSTRAINT FK_VP_NV
FOREIGN KEY (MaNV) REFERENCES NHANVIEN(MaNV);

ALTER TABLE TAMTRU
ADD CONSTRAINT FK_TT_SV
FOREIGN KEY (MaSV) REFERENCES SINHVIEN(MaSV);

ALTER TABLE TAMTRU
ADD CONSTRAINT FK_TT_PHONG
FOREIGN KEY (MaPhong) REFERENCES PHONG(MaPhong);

ALTER TABLE TAMTRU
ADD CONSTRAINT FK_TT_NV
FOREIGN KEY (MaNV) REFERENCES NHANVIEN(MaNV);