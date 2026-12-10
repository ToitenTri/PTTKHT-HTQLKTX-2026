# BẢN KẾ HOẠCH & TEST CASE HỆ THỐNG QUẢN LÝ KÝ TÚC XÁ (QLKTX)

## 1. Thông tin chung & Môi trường kiểm thử
- **Hệ thống kiểm thử**: Ứng dụng Desktop Java Swing — Quản lý Ký túc xá (`dist/QLKTX.jar`, entry point `quanlyktx.QuanLyKTX`).
- **Môi trường**:
  - Java Runtime: JDK 8+ (đã kiểm tra chạy trên Temurin JDK 21).
  - Cơ sở dữ liệu: Microsoft SQL Server chạy tại `localhost:1433`, database `QLY_KTX_Mk3` (import từ [ktx.sql](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/ktx.sql)), tài khoản DB `sa` / `12345678` (theo [DAO.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/DAO/DAO.java#L44-L46)).
- **Dữ liệu mẫu (Seed Data trong `ktx.sql`)**:
  - **Tài khoản Admin** (`ID_role = 0`): `admin` / `123`, `admin1` / `123`
  - **Tài khoản Sinh viên** (`ID_role = 1`): `N18DCCN111` / `123`, `Cuong123` / `123`, `Sang` / `123`
  - **Dãy phòng**: Nam (`H, I, J, Q`), Nữ (`K, M, N, P`)
  - **Loại phòng**: `L1` (Dịch Vụ 1 - 420.000đ), `L2` (Dịch Vụ 2 - 330.000đ), `L3` (Thường - 120.000đ)
  - **Dịch vụ phát sinh**: `PS01` (Điện - 3.000/kW), `PS02` (Nước - 4.000/m3), `PS03` (Wifi - 180.000/tháng), `PS04` (Giữ xe - 3.000/ngày)

---

## 2. Bộ Test Case chi tiết theo phân hệ

### 2.1. Phân hệ Đăng nhập & Đăng ký (`DangNhapView`, `DangKyView`)

| Mã TC | Tên Test Case | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu đầu vào | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|---|---|
| `TC-AUTH-01` | Đăng nhập thành công với tài khoản Admin | SQL Server đang chạy, DB có tài khoản `admin` | 1. Mở app<br>2. Nhập Tài khoản & Mật khẩu<br>3. Bấm Đăng nhập | `admin` / `123` | Đăng nhập thành công, mở màn hình `AdminView` | Đạt |
| `TC-AUTH-02` | Đăng nhập thành công với tài khoản Sinh viên | DB có tài khoản SV chữ thường hoặc khớp `toLowerCase()` | 1. Mở app<br>2. Nhập Tài khoản & Mật khẩu<br>3. Bấm Đăng nhập | `n18dccn111` / `123` | Mở màn hình `SinhVienView` | **Lưu ý**: `DangNhapView` ép `toLowerCase()`, nếu DB lưu chữ hoa `N18DCCN111` sẽ không khớp |
| `TC-AUTH-03` | Đăng nhập với trường bỏ trống | Ở màn hình `DangNhapView` | 1. Để trống Tài khoản hoặc Mật khẩu<br>2. Bấm Đăng nhập | `""` / `123` | Hiển thị thông báo yêu cầu nhập đầy đủ, không chuyển màn hình | Đạt |
| `TC-AUTH-04` | Đăng nhập sai mật khẩu | Ở màn hình `DangNhapView` | 1. Nhập đúng Tài khoản, sai Mật khẩu<br>2. Bấm Đăng nhập | `admin` / `sai123` | Hiển thị thông báo sai tài khoản/mật khẩu | Đạt |
| `TC-AUTH-05` | Ẩn/hiện mật khẩu | Ở màn hình `DangNhapView` | 1. Nhập mật khẩu<br>2. Click icon mắt | `123456` | Mật khẩu chuyển qua lại giữa ký tự che (`•`) và chữ rõ | Đạt |
| `TC-AUTH-06` | Đăng ký tài khoản SV hợp lệ | Ở màn hình `DangKyView` | 1. Nhập đúng định dạng MSSV, Email PTIT, Mật khẩu >= 6 ký tự<br>2. Bấm Đăng ký | TK: `n20dccn001`<br>Email: `n20dccn001@student.ptithcm.edu.vn`<br>MK: `123456` | Tạo tài khoản `ID_role = 1` trong bảng `TaiKhoan`, chuyển về `DangNhapView` | Nếu quay lại `DangNhapView` mở mới thì đăng nhập được ngay |
| `TC-AUTH-07` | Đăng ký sai định dạng MSSV / Email | Ở màn hình `DangKyView` | 1. Nhập email không có đuôi `@student.ptithcm.edu.vn` hoặc TK sai pattern<br>2. Bấm Đăng ký | TK: `abc123`<br>Email: `abc@gmail.com`<br>MK: `123456` | Báo lỗi sai định dạng, không ghi vào DB | Regex `^[Nn]+` cho phép nhiều chữ `N` đầu |
| `TC-AUTH-08` | Đăng ký trùng tài khoản đã tồn tại | Tài khoản `n18dccn111` đã có trong DB | 1. Nhập lại MSSV đã có<br>2. Bấm Đăng ký | TK: `n18dccn111`<br>Email: `n18dccn111@student.ptithcm.edu.vn`<br>MK: `123456` | Hệ thống báo đăng ký thất bại (lỗi trùng PK từ DAO), không crash app | Không có thông báo chi tiết "Tài khoản đã tồn tại" |

---

### 2.2. Phân hệ Sinh viên (`SinhVienView`, `SVNhapThongTinView`, `SVChonPhongView`, `ThongTinView`)

| Mã TC | Tên Test Case | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu đầu vào | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|---|---|
| `TC-SV-01` | SV mới bấm "Đăng ký KTX" lần đầu | Đăng nhập bằng tài khoản SV chưa có dòng trong `SinhVien` | 1. Tại `SinhVienView`, bấm `Đăng ký` | Tài khoản mới tạo | Mở `SVNhapThongTinView` với các trường trống để nhập hồ sơ | **Lỗi nghiêm trọng**: `showThongTinSV()` tự gọi `dispose()` khi `getStudent == null`, form tự đóng |
| `TC-SV-02` | Nhập thông tin SV & Thân nhân hợp lệ | Mở được `SVNhapThongTinView` | 1. Điền đủ thông tin SV và Thân nhân<br>2. Chọn Giới tính<br>3. Bấm Xác nhận | Ngày sinh: `01/01/2002`<br>SĐT: `0912345678`<br>MSSV: `N20DCCN001` | Lưu thành công vào `SinhVien` và `ThanNhan` | `txt_Lop` không lưu vào DB; `txt_NgThanSDT` không kiểm tra định dạng 10 số |
| `TC-SV-03` | Nhập sai định dạng ngày sinh / SĐT | Ở màn hình `SVNhapThongTinView` | 1. Nhập ngày sinh `2002-01-01` hoặc SĐT `12345`<br>2. Bấm Xác nhận | Ngày sinh: `2002-01-01`<br>SĐT: `12345` | Báo lỗi định dạng `dd/MM/yyyy` / SĐT 10 số, không lưu DB | Đạt |
| `TC-SV-04` | SV đã có hồ sơ xem lại thông tin | SV đã có dữ liệu trong `SinhVien` & `ThanNhan` | 1. Tại `SinhVienView`, bấm icon Setting -> User | Tài khoản SV đã có hồ sơ | Hiển thị đúng thông tin đã lưu, các ô nhập bị khóa | **Lỗi**: Ngày sinh hiển thị dạng `yyyy-MM-dd`, radio Nữ không được tick |
| `TC-SV-05` | Lọc dãy phòng theo giới tính SV | SV đã có hồ sơ (`Nam` hoặc `Nữ`) | 1. Vào `SVChonPhongView`<br>2. Mở dropdown `Dãy` | SV giới tính `Nam` | Chỉ hiển thị các dãy Nam (`H, I, J, Q`) | Đạt |
| `TC-SV-06` | SV chọn phòng & tạo hợp đồng thành công | Ở `SVChonPhongView` | 1. Chọn Loại phòng, Dãy, Phòng<br>2. Kiểm tra giá tiền (`đơn giá x 5`)<br>3. Bấm Đăng ký phòng | Dãy `I`, Loại `L1` | Tạo bản ghi mới trong `HopDong`, `SoTienTra = 2.100.000` | Không kiểm tra nếu SV đã có hợp đồng còn hạn |
| `TC-SV-07` | SV bấm Đăng ký khi chưa chọn Dãy/Phòng | Ở `SVChonPhongView` | 1. Giữ nguyên `cb_Day = Default`<br>2. Bấm Đăng ký phòng | `Default` | Hệ thống chặn lại và yêu cầu chọn Dãy/Phòng | **Lỗi**: Không có validation, có thể insert `"Default"` hoặc gây `NullPointerException` |
| `TC-SV-08` | SV xem thông tin hợp đồng | SV đã có hồ sơ và hợp đồng | 1. Tại `SinhVienView`, bấm `Thông tin` | Tài khoản SV có hợp đồng | Mở `ThongTinView`, tab Hợp đồng hiển thị đúng thông tin | Tab Phát sinh trống (`showPhatSinh()` chưa làm); SV chưa có hồ sơ sẽ bị NPE |

---

### 2.3. Phân hệ Quản lý Sinh viên & Đăng ký KTX — Admin (`QuanLySVView`, `SuaThongTin`, `DangKyKTX`)

| Mã TC | Tên Test Case | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu đầu vào | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|---|---|
| `TC-QLSV-01` | Hiển thị danh sách sinh viên | Đăng nhập Admin, có dữ liệu SV & Hợp đồng | 1. Từ `AdminView` chọn `Quản lý Sinh viên` | - | Bảng `tbl_sinh_vien` hiển thị đủ 10 cột, cập nhật trạng thái thời hạn | **Rủi ro**: Nếu có SV chưa có `HopDong` sẽ bị `NullPointerException` |
| `TC-QLSV-02` | Tìm kiếm sinh viên theo từ khóa | Đang ở `QuanLySVView` | 1. Nhập MSSV hoặc Tên vào `txt_search`<br>2. Nhấn Enter hoặc bấm Tìm | `N18DCCN` | Bảng lọc đúng danh sách sinh viên khớp từ khóa | Đạt |
| `TC-QLSV-03` | Sửa thông tin sinh viên | Đang ở `QuanLySVView` | 1. Chọn 1 dòng SV<br>2. Bấm Sửa -> mở `SuaThongTin`<br>3. Đổi Địa chỉ/SĐT -> Lưu | SĐT mới: `0987654321` | Cập nhật thành công vào DB và làm mới bảng | Nếu nhập sai định dạng ngày sinh `dd/MM/yyyy` thì dialog tự đóng mà không báo lỗi |
| `TC-QLSV-04` | Xóa sinh viên | Đang ở `QuanLySVView` | 1. Chọn 1 dòng SV<br>2. Bấm Xóa | SV không vướng FK | Xóa bản ghi khỏi bảng `SinhVien` và làm mới danh sách | Không hỏi xác nhận trước khi xóa; chưa chọn dòng thì báo nhầm `"Chọn dòng cần sửa!"` |
| `TC-QLSV-05` | Admin đăng ký KTX cho SV mới | Từ `AdminView` chọn `Đăng ký KTX` | 1. Nhập đủ thông tin SV, Thân nhân<br>2. Chọn Dãy, Phòng, Loại phòng<br>3. Bấm Đăng ký | MSSV mới: `N21DCCN010`<br>SĐT: `0901234567` | Tạo đủ 4 bảng: `TaiKhoan` (MK `123`), `SinhVien`, `ThanNhan`, `HopDong` | Nếu tạo `TaiKhoan` lỗi vẫn có nguy cơ báo `"Đăng kí tài khoản thành công!"` |
| `TC-QLSV-06` | Admin đăng ký KTX cho SV đang còn hạn HĐ | SV đã có hợp đồng còn hiệu lực | 1. Nhập MSSV đang có HĐ còn hạn<br>2. Bấm Đăng ký | MSSV đã có HĐ | `checkExit()` chặn lại và thông báo SV đang ở KTX | Đạt |

---

### 2.4. Phân hệ Quản lý Phòng (`QuanLyPhongView`, `ThemPhong`, `SuaThongTinPhong`)

| Mã TC | Tên Test Case | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu đầu vào | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|---|---|
| `TC-PHONG-01` | Xem danh sách phòng theo Dãy trên cây `JTree` | Đăng nhập Admin, vào `Quản lý Phòng` | 1. Mở rộng node `Kí túc xá`<br>2. Click chọn 1 Dãy (vd: `Dãy I`) | Node `Dãy I` | Bảng hiển thị các phòng thuộc dãy I cùng sức chứa và tình trạng | Đạt |
| `TC-PHONG-02` | Xem danh sách sinh viên trong một Phòng | Đang ở `QuanLyPhongView` | 1. Click chọn 1 node Phòng (3 ký tự, vd: `I01`) | Node `I01` | Bảng hiển thị danh sách SV đang ở phòng `I01` | Đạt |
| `TC-PHONG-03` | Thêm phòng mới hợp lệ | Chọn 1 node trên cây, bấm `Thêm` | 1. Nhập Mã phòng, chọn Dãy, Loại phòng, nhập Tối thiểu/Tối đa, Tình trạng<br>2. Bấm Lưu | Mã: `I99`, Dãy `I`, `L1`, `2` - `6`, `Mở` | Thêm thành công vào bảng `Phong` và cập nhật cây | **Lỗi**: Giá trị `TinhTrang` (`0`/`1`) bị gán ngược với logic hiển thị |
| `TC-PHONG-04` | Thêm phòng bỏ trống hoặc chọn Dãy `Default` | Đang mở `ThemPhong` | 1. Để trống Mã phòng hoặc giữ Dãy `Default`<br>2. Bấm Lưu | `""` / `Default` | Báo lỗi nhập thiếu, không lưu DB | Không kiểm tra `ToiThieu <= ToiDa` hoặc trùng `MaPhong` |
| `TC-PHONG-05` | Sửa thông tin phòng | Chọn node Phòng (3 ký tự), bấm `Sửa` | 1. Chỉnh số lượng Tối đa hoặc Loại phòng<br>2. Bấm Lưu | Tối đa: `8` | Cập nhật bảng `Phong` và làm mới giao diện | `cb_ma_day` bị nạp sai danh sách ban đầu |
| `TC-PHONG-06` | Xóa phòng | Chọn node Phòng (3 ký tự), bấm `Xóa` | 1. Click chọn phòng chưa có SV<br>2. Bấm Xóa | Phòng trống | Xóa phòng khỏi bảng `Phong` | **Lỗi code**: Điều kiện kiểm tra bị viết ngược (`== null`) nên bấm Xóa không thực thi |

---

### 2.5. Phân hệ Quản lý Cơ sở vật chất (`QuanLyCSVCView`, `ThemCSVC`, `SuaVatTu`)

| Mã TC | Tên Test Case | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu đầu vào | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|---|---|
| `TC-CSVC-01` | Xem danh sách vật tư | Vào `Quản lý CSVC` từ `AdminView` | 1. Mở màn hình | - | Bảng `table_csvc` hiển thị danh sách vật tư theo phòng | Có thể lỗi nếu `NgayThem`/`TinhTrang`/`GhiChu` trong DB là `NULL` |
| `TC-CSVC-02` | Thêm vật tư mới cho phòng | Bấm `Thêm` ở `QuanLyCSVCView` | 1. Chọn Dãy -> Phòng<br>2. Nhập Tên vật tư, Ngày thêm, Tình trạng, Ghi chú<br>3. Bấm Lưu | Phòng `I01`, Tên `Quạt trần`, Ngày `02/12/2026`, TT `Tốt` | Thêm thành công bản ghi `CSVC` với mã `VT...` | Nếu ngày sai định dạng, lỗi chỉ log ra console không báo user |
| `TC-CSVC-03` | Sửa thông tin vật tư | Chọn 1 dòng vật tư, bấm `Sửa` | 1. Đổi Tình trạng thành `Hỏng` hoặc sửa Ghi chú<br>2. Bấm Lưu | TT: `Hỏng cần thay` | Cập nhật DB qua `updaetMaterial` và làm mới bảng | Đạt |
| `TC-CSVC-04` | Xóa vật tư | Chọn 1 dòng vật tư, bấm `Xóa` | 1. Chọn dòng<br>2. Bấm Xóa | Vật tư bất kỳ | Xóa vật tư khỏi bảng `CSVC` | Nếu xóa thất bại hiện thông báo nhầm `"Không thể xóa sinh viên này..."` |
| `TC-CSVC-05` | Bấm Sửa/Xóa khi chưa chọn dòng | Đang ở `QuanLyCSVCView` | 1. Không chọn dòng nào<br>2. Bấm Sửa hoặc Xóa | - | Hiển thị thông báo yêu cầu chọn dòng | Đạt |

---

### 2.6. Phân hệ Thu phí & Phát sinh (`ThuPhiView` và các dialog con)

| Mã TC | Tên Test Case | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu đầu vào | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|---|---|
| `TC-TP-01` | Xem danh mục dịch vụ phát sinh | Vào `Thu phí` từ `AdminView` | 1. Quan sát bảng danh mục phát sinh | - | Hiển thị Mã PS, Tên PS, Giá tiền, Đơn vị tính | **Lỗi giao diện**: `showServices()` thêm 5 cột vào bảng 4 cột làm lệch tiêu đề |
| `TC-TP-02` | Thêm dịch vụ phát sinh mới | Bấm `Thêm` ở khu vực Phát sinh | 1. Nhập Tên, Đơn vị tính, Giá tiền<br>2. Bấm Lưu | Tên: `Gửi xe máy`<br>ĐVT: `tháng`<br>Giá: `100000` | Thêm vào bảng `PhatSinh` | Không kiểm tra `txt_gia` phải là số; sinh mã `PS0x` dễ trùng nếu từng xóa |
| `TC-TP-03` | Sửa / Xóa dịch vụ phát sinh | Chọn 1 dòng ở bảng Phát sinh | 1. Bấm Sửa -> đổi giá -> Lưu<br>2. Hoặc bấm Xóa | Giá mới: `3500` | Cập nhật hoặc xóa dịch vụ khỏi `PhatSinh` | Xóa dịch vụ đã gắn với `PS_Phong` sẽ bị chặn bởi FK |
| `TC-TP-04` | Lọc hóa đơn theo Dãy -> Phòng -> Năm -> Tháng | Có dữ liệu `HoaDon` & `PS_Phong` | 1. Chọn Dãy -> Phòng -> Năm -> Tháng | Dãy `I`, Phòng `I01`, Tháng `5` | Bảng lọc đúng các khoản phát sinh và cập nhật `Tổng tiền` | Đạt |
| `TC-TP-05` | Thêm phát sinh cho phòng (chưa có hóa đơn tháng) | Chọn Dãy, Phòng, loại phát sinh, nhập Số lượng | 1. Bấm `Thêm` ở khu vực Hóa đơn<br>2. Nhập SL -> Lưu | Phòng `I01`, `Điện`, SL `50` | Tạo `HoaDon` mới (nếu chưa có) và `PS_Phong` mới, cập nhật bảng | **Lỗi logic**: Vòng lặp kiểm tra hóa đơn `return` ngay ở hóa đơn đầu tiên không khớp |
| `TC-TP-06` | Sửa số lượng phát sinh của phòng | Đang hiển thị danh sách đầy đủ (không filter) | 1. Chọn 1 dòng ở bảng Hóa đơn<br>2. Bấm Sửa -> đổi SL -> Lưu | SL mới: `80` | Cập nhật `SL` trong `PS_Phong` | **Lỗi**: Nếu thực hiện sau khi lọc bảng, `tableThuPhiList` không khớp dòng đang chọn |
| `TC-TP-07` | Xóa mục phát sinh của phòng | Chọn 1 dòng ở bảng Hóa đơn | 1. Chọn dòng<br>2. Bấm Xóa | 1 dòng bất kỳ | Xóa dòng đó khỏi `PS_Phong` | **Lỗi**: Hàm xóa gọi `getListBills` reset bảng trước khi kiểm tra dòng chọn |

---

### 2.7. Phân hệ Thống kê (`ThongKeView`)

| Mã TC | Tên Test Case | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu đầu vào | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|---|---|
| `TC-TK-01` | Thống kê Sinh viên theo năm | Vào `Thống kê` từ `AdminView` | 1. Mở tab `Sinh Viên` | - | Hiển thị biểu đồ cột 3D số lượng SV theo từng năm | Chuyển qua lại tab nhiều lần có thể chồng nhiều `ChartPanel` |
| `TC-TK-02` | Thống kê Phòng theo Dãy & Năm | Ở tab `Dãy` | 1. Chọn Dãy (`I`)<br>2. Chọn Năm | Dãy `I`, Năm `2021` | Hiển thị bảng số SV từng phòng và biểu đồ | Nếu chọn `Default` ở `cb_day` rồi chọn lại Dãy hợp lệ, `cb_nam` bị khóa luôn |
| `TC-TK-03` | Thống kê Sinh viên theo Phòng | Ở tab `Phòng kí túc` | 1. Chọn Dãy -> chọn Phòng | Dãy `I`, Phòng `I01` | Vẽ biểu đồ số lượng sinh viên của phòng đã chọn | Đạt |
| `TC-TK-04` | Thống kê Thu phí KTX theo năm | Ở tab `Thu phí KTX` | 1. Click chọn tab `Thu phí KTX` | - | Hiển thị bảng & biểu đồ doanh thu tiền phòng theo năm | Tiêu đề biểu đồ lấy nhầm tên từ `cb_thong_ke_phong` |
| `TC-TK-05` | Thống kê Thu phí phát sinh theo năm | Ở tab `Thu phí phát sinh` | 1. Click chọn tab `Thu phí phát sinh` | - | Hiển thị bảng & biểu đồ doanh thu phát sinh theo năm | Tiêu đề biểu đồ lấy nhầm tên từ `cb_thong_ke_phong` |

---

### 2.8. Kiểm thử Phi chức năng & Bảo mật cơ bản

| Mã TC | Tên Test Case | Các bước thực hiện | Kết quả mong đợi | Ghi chú / Rủi ro thực tế |
|---|---|---|---|---|
| `TC-NF-01` | Kiểm tra khởi động khi SQL Server tắt | 1. Tắt dịch vụ SQL Server cổng `1433`<br>2. Chạy `QLKTX.jar` | Ứng dụng không crash ngay khi mở, thông báo lỗi kết nối DB thân thiện | Hiện tại `DAO()` chỉ `printStackTrace()` và để `conn = null`, các thao tác sau đó sẽ gây NPE |
| `TC-NF-02` | Kiểm tra phân quyền từ màn hình `HelpView` | 1. Đăng nhập bằng tài khoản Sinh viên<br>2. Vào Setting -> `Help`<br>3. Bấm nút `Home` trên `HelpView` | Quay lại `SinhVienView` | **Lỗi bảo mật**: Bấm Home trên `HelpView` mở thẳng `AdminView` cho phép SV truy cập màn hình Admin |
| `TC-NF-03` | Kiểm tra SQL Injection cơ bản ở ô Tìm kiếm / Đăng nhập | 1. Nhập `' OR '1'='1` vào ô đăng nhập và ô tìm kiếm SV | Không bypass được đăng nhập, không lỗi cú pháp SQL | `DangNhapView` so sánh trong Java; `DAO` dùng `PreparedStatement` ở hầu hết truy vấn nên an toàn trước SQLi |
