# PHÂN TÍCH CHI TIẾT HỆ THỐNG QUẢN LÝ KÝ TÚC XÁ (QLKTX)

## 1. Tổng quan hệ thống & Kiến trúc

### 1.1. Công nghệ sử dụng
- **Ngôn ngữ & Giao diện**: Java (source compatibility JDK 1.8) + **Java Swing** (`JFrame`, `JDialog`, thiết kế giao diện bằng NetBeans Form `.form`).
- **Công cụ build & đóng gói**: Apache Ant ([build.xml](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/build.xml), [project.properties](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/nbproject/project.properties)), đóng gói ra `dist/QLKTX.jar` với entry point `quanlyktx.QuanLyKTX`.
- **Cơ sở dữ liệu**: Microsoft SQL Server (`QLY_KTX_Mk3`), kết nối qua JDBC (`mssql-jdbc-9.2.1.jre8.jar`) trong [DAO.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/DAO/DAO.java#L43-L52).
- **Thư viện bên thứ 3 (`dist/lib/`)**:
  - `mssql-jdbc-9.2.1.jre8.jar`: Kết nối SQL Server.
  - `jfreechart-1.0.1.jar`, `jcommon-1.0.0.jar`, `gnujaxp.jar`, `servlet.jar`: Vẽ biểu đồ thống kê 3D.
  - `AbsoluteLayout.jar`: Layout cho các form Swing.
  - `junit.jar`: Thư viện test.

### 1.2. Cấu trúc phân tầng (Packages)
- `quanlyktx` ([QuanLyKTX.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/QuanLyKTX.java)): Điểm khởi chạy ứng dụng, mở màn hình `DangNhapView`.
- `quanlyktx.model`: 13 lớp thực thể ánh xạ dữ liệu gồm `TaiKhoan`, `QuanLy`, `SinhVien`, `ThanNhan`, `Day`, `LoaiPhong`, `Phong`, `HopDong`, `CSVC`, `PhatSinh`, `HoaDon`, `PS_Phong`, `TableThuPhi`.
- `quanlyktx.DAO` ([DAO.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/DAO/DAO.java)): Lớp truy cập dữ liệu duy nhất, chứa toàn bộ câu lệnh SQL (`PreparedStatement`, `ResultSet`) và trả về dữ liệu hoặc `DefaultCategoryDataset` cho biểu đồ.
- `quanlyktx.view`:
  - `DangNhap`: `DangNhapView`
  - `DangKy`: `DangKyView`
  - `User`: `SinhVienView`, `SVNhapThongTinView`, `SVChonPhongView`, `ThongTinView`
  - `Admin`: `AdminView`, `QuanLySVView`, `DangKyKTX`, `SuaThongTin`, `QuanLyPhongView`, `ThemPhong`, `SuaThongTinPhong`, `QuanLyCSVCView`, `ThemCSVC`, `SuaVatTu`, `ThuPhiView`, `ThemPhatSinh`, `SuaPhatSinh`, `ThemPhatSinhPhong`, `SuaPhatSinhPhong`, `ThongKeView`, `UserView`, `HelpView`

### 1.3. Cơ chế phân quyền
Trong `DangNhapView`:
- `ID_role == 0` -> Mở giao diện quản trị `AdminView(tenTK)`.
- `ID_role == 1` -> Mở giao diện sinh viên `SinhVienView(taiKhoan)`.
- *(Lưu ý dữ liệu seed trong [ktx.sql](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/ktx.sql))*: Bảng `Role` ghi `(0, 'user')`, `(1, 'admin')` nhưng dữ liệu bảng `TaiKhoan` lại gán `admin` (`ID_role = 0`) và tài khoản sinh viên (`ID_role = 1`), khớp với logic code Java.

---

## 2. Phân tích chi tiết từng chức năng

### Chức năng 1: Đăng nhập (`DangNhapView`)
- **File**: [DangNhapView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/DangNhap/DangNhapView.java)
- **Mục đích**: Xác thực tài khoản và điều hướng người dùng vào phân hệ Admin hoặc Sinh viên.
- **Thành phần giao diện**: `txtTaiKhoan`, `password` (`JPasswordField`), nút ẩn/hiện mật khẩu (`show_hide_pass`), `btn_login`, `btn_dang_ky`, `btn_close`.
- **Luồng xử lý**:
  1. Khi khởi tạo, gọi `controller.getListAccountStudent()` tải toàn bộ danh sách `TaiKhoan` vào bộ nhớ (`accounts`).
  2. Người dùng nhập tài khoản, mật khẩu và bấm Đăng nhập (hoặc nhấn `Enter`).
  3. Kiểm tra không rỗng -> chuyển `taiKhoan` về chữ thường (`toLowerCase().trim()`), so sánh khớp `TenTK` và `MatKhau` trong `accounts`.
  4. Khớp thì kiểm tra `ID_role`: `0` mở `AdminView`, `1` mở `SinhVienView`.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - Danh sách `accounts` chỉ tải 1 lần khi mở form, không cập nhật lại nếu DB thay đổi trong lúc chạy.
  - Ép `txtTaiKhoan` sang `toLowerCase()` khiến tài khoản có chữ hoa trong DB (nếu có) không đăng nhập được.
  - Mật khẩu lưu và so sánh dạng plaintext.

---

### Chức năng 2: Đăng ký tài khoản Sinh viên (`DangKyView`)
- **File**: [DangKyView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/DangKy/DangKyView.java)
- **Mục đích**: Cho phép sinh viên tự tạo tài khoản đăng nhập hệ thống (mặc định `ID_role = 1`).
- **Quy tắc kiểm tra (Validation)**:
  - Không được để trống Tên tài khoản, Email, Mật khẩu.
  - Tên tài khoản theo regex: `^[Nn]+[\d]{2}+[A-Za-z]{4}+[\d]{3}$` (ví dụ `n18dccn111`).
  - Email theo regex: `^[Nn]+[\d]{2}+[A-Za-z]{4}+[\d]{3}+@student.ptithcm.edu.vn$`.
  - Mật khẩu tối thiểu 6 ký tự (`^.[\w\S]{5,}$`).
- **Luồng xử lý**: Hợp lệ -> gọi `controller.addAccountStudent(taiKhoan)` -> thành công thì mở lại `DangNhapView`.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - Không kiểm tra phần MSSV ở Tên tài khoản có trùng với phần đầu Email hay không.
  - Regex `^[Nn]+` cho phép nhập nhiều chữ `N` ở đầu (ví dụ `NNN18DCCN111`).
  - Không kiểm tra trùng lặp trước khi insert, chỉ dựa vào lỗi trả về `false` từ DAO.

---

### Chức năng 3: Trang chủ Sinh viên (`SinhVienView`)
- **File**: [SinhVienView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/User/SinhVienView.java)
- **Mục đích**: Màn hình chính cho sinh viên sau khi đăng nhập.
- **Luồng xử lý**:
  - Hiển thị tên sinh viên (`txtTen`) nếu đã có hồ sơ trong bảng `SinhVien` (`controller.getStudent(tk)`).
  - **Đăng ký KTX (`btn_dang_ky`)**: Nếu `getStudent(taiKhoan) == null` -> mở `SVNhapThongTinView`; ngược lại -> mở `SVChonPhongView`.
  - **Thông tin (`btn_thong_tin`)**: Mở `ThongTinView(taiKhoan)`.
  - **Menu cài đặt (`btn_setting`)**: Bật/tắt các nút `btn_user` (mở `SVNhapThongTinView`), `btn_help` (mở `HelpView`), `btn_logout` (mở `DangNhapView`).
- **Điểm hạn chế / Lỗi hiện hữu**:
  - Mở `HelpView` từ giao diện Sinh viên nhưng nút Home trên `HelpView` lại điều hướng thẳng về `AdminView()` (lỗ hổng phân quyền).
  - Biến `taiKhoan` khai báo `static`, dễ xung đột nếu mở nhiều cửa sổ.

---

### Chức năng 4: Nhập / Xem thông tin cá nhân & Thân nhân (`SVNhapThongTinView`)
- **File**: [SVNhapThongTinView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/User/SVNhapThongTinView.java)
- **Mục đích**: Cho phép sinh viên khai báo hồ sơ cá nhân (`SinhVien`) và người thân (`ThanNhan`), hoặc xem lại nếu đã khai báo.
- **Quy tắc kiểm tra (Validation)**:
  - `checkEmpty` trên các trường họ tên, MSSV, SĐT, ngày sinh, quê quán, địa chỉ và thông tin thân nhân (`txt_Lop` bị bỏ qua).
  - `checkMSSV`: `^[Nn]+[\d]{2}+[A-Za-z]{4}+[\d]{3}$`.
  - `checkBirthday`: Định dạng `dd/MM/yyyy`.
  - `checkSoDienThoai`: Đúng 10 chữ số (`\d{10}`) — chỉ kiểm tra trên `txt_SoDT`, chưa kiểm tra `txt_NgThanSDT`.
- **Luồng xử lý**: Gọi `addStudent(sinhVien)` và `addFamily(thanNhan)`.
- **Điểm hạn chế / Lỗi hiện hữu (Nghiêm trọng)**:
  - Trong `showThongTinSV()` (được gọi ngay trong constructor), nếu `controller.getStudent(user) == null`, code hiển thị thông báo và gọi `this.dispose()` ngay lập tức — khiến sinh viên mới chưa có hồ sơ **không thể mở form để nhập thông tin**.
  - `showThongTinSV()` hiển thị ngày sinh bằng `Date.toString()` (`yyyy-MM-dd`) thay vì `dd/MM/yyyy`; nhánh giới tính Nữ gọi `rb_Nu.setSelected(false)` thay vì `true`.
  - Trường `txt_Lop` không có cột lưu trong bảng `SinhVien`.

---

### Chức năng 5: Sinh viên chọn phòng & Đăng ký KTX (`SVChonPhongView`)
- **File**: [SVChonPhongView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/User/SVChonPhongView.java)
- **Mục đích**: Cho phép sinh viên đã có hồ sơ chọn loại phòng, dãy, phòng phù hợp giới tính và tạo hợp đồng KTX.
- **Luồng xử lý**:
  1. Lấy thông tin giới tính sinh viên từ `getStudent(user)`, lọc danh sách dãy qua `getDayByGioiTinh("Nữ" / "Nam")`.
  2. Chọn Dãy -> tải danh sách Phòng qua `getListRoomByIDRange(maDay)`.
  3. Chọn Loại phòng -> lấy đơn giá qua `getCategoryRoomByIDCategoryRoom(maLoaiPhong)` và nhân 5 tháng (`gia * 5`).
  4. Bấm Đăng ký -> tạo `HopDong` với mã `"HD" + ++contractNumber`, `idQLy = "admin"`, `tinhTrang = 1`, hạn trả `+14 ngày`, ngày kết thúc `+5 tháng`, lưu qua `addHopDong(hopDong)`.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - `dangKyKTX()` không kiểm tra `cb_Day` hoặc `cb_Phong` đang ở `"Default"` hay `null`, có thể insert `"Default"` vào `MaPhong` hoặc gây `NullPointerException`.
  - Không kiểm tra sinh viên đã có hợp đồng còn hiệu lực hay chưa.
  - Sinh mã `HD` theo `contracts.size()` dễ trùng khóa chính nếu có hợp đồng từng bị xóa.

---

### Chức năng 6: Xem thông tin Hợp đồng & Phát sinh (`ThongTinView`)
- **File**: [ThongTinView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/User/ThongTinView.java)
- **Mục đích**: Sinh viên xem chi tiết hợp đồng KTX của mình (tab Hợp đồng) và thông tin phát sinh (tab Phát sinh).
- **Luồng xử lý**: Gọi `getStudent(user)` rồi `getHopDongWithId(sinhVien.getMSSV())` để hiển thị lên `txt_HopDong`.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - Gây `NullPointerException` nếu sinh viên chưa tạo hồ sơ (`sinhVien == null`).
  - Phương thức `showPhatSinh()` đang để trống (chưa triển khai hiển thị phát sinh cho sinh viên).

---

### Chức năng 7: Quản lý Sinh viên — Admin (`AdminView`, `QuanLySVView`, `SuaThongTin`)
- **File**: [AdminView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/AdminView.java), [QuanLySVView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/QuanLySVView.java), [SuaThongTin.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/SuaThongTin.java)
- **Mục đích**: Quản trị viên xem danh sách sinh viên, tìm kiếm, sửa thông tin cá nhân, xóa sinh viên hoặc chuyển sang đăng ký KTX.
- **Luồng xử lý**:
  - Bảng `tbl_sinh_vien` (10 cột) tải từ `getListStudent()`, hỗ trợ tìm kiếm realtime qua `getListStudentSearch(key)`.
  - Mỗi lần render bảng (`showData`), hệ thống kiểm tra `getHopDongWithId(mssv)` và tự cập nhật `updateThoiHan(mssv, 1/0)`.
  - **Sửa (`SuaThongTin`)**: Mở dialog cho phép sửa Tên, Ngày sinh, Quê quán, SĐT, Địa chỉ, Giới tính (khóa `MSSV`), lưu qua `updateStudent(sinhVien)`.
  - **Xóa**: Gọi `deleteStudent(mssv)`.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - `showData()` gây `NullPointerException` nếu có sinh viên trong DB chưa có `HopDong` hoặc ngày đăng ký/kết thúc bị `null`.
  - Xóa sinh viên không có hộp thoại xác nhận; khi chưa chọn dòng thì báo nhầm `"Chọn dòng cần sửa!"`.
  - `SuaThongTin` không kiểm tra rỗng/định dạng SĐT; nếu ngày sinh sai `dd/MM/yyyy` thì chỉ log lỗi và đóng dialog.

---

### Chức năng 8: Admin Đăng ký KTX cho Sinh viên (`DangKyKTX`)
- **File**: [DangKyKTX.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/DangKyKTX.java)
- **Mục đích**: Admin nhập trọn bộ thông tin sinh viên, thân nhân, chọn phòng và tạo đồng thời `TaiKhoan`, `SinhVien`, `ThanNhan`, `HopDong`.
- **Quy tắc kiểm tra**: Không để trống các trường, `checkExit(mssv)` chặn nếu sinh viên đang còn hạn hợp đồng, kiểm tra định dạng ngày sinh và SĐT sinh viên, kiểm tra combobox không ở `"Default"`.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - Dòng 490: Nếu `addAccountStudent(taiKhoan)` trả về `false` lại hiện thông báo `"Đăng kí tài khoản thành công!"`.
  - Danh sách `cb_day` hardcode `{"Default", "I", "J", "H", "Q", "M", "N", "K", "P", " "}` không lọc theo giới tính.
  - Mật khẩu tạo sẵn là `"123"`, email `""`; sinh viên hết hạn hợp đồng đăng ký lại sẽ bị lỗi trùng khóa chính `TaiKhoan`/`SinhVien`.

---

### Chức năng 9: Quản lý Phòng (`QuanLyPhongView`, `ThemPhong`, `SuaThongTinPhong`)
- **File**: [QuanLyPhongView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/QuanLyPhongView.java), [ThemPhong.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/ThemPhong.java), [SuaThongTinPhong.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/SuaThongTinPhong.java)
- **Mục đích**: Xem cấu trúc KTX dạng cây (`JTree`: Kí túc xá -> Dãy -> Phòng), xem danh sách sinh viên trong từng phòng, thêm/sửa/xóa phòng.
- **Luồng xử lý**:
  - Click vào Dãy (độ dài tên node > 3): Hiển thị danh sách phòng thuộc dãy đó (`STT, Mã phòng, Mã dãy, Tối thiểu, Tối đa, Mã loại phòng, Tình trạng`).
  - Click vào Phòng (độ dài tên node == 3): Gọi `showDataDetailPhong(model, maPhong)` hiển thị danh sách sinh viên đang ở.
  - Thêm/Sửa phòng: Chọn loại phòng (`L1` Dịch vụ 1, `L2` Dịch vụ 2, `L3` Thường), số lượng tối thiểu/tối đa, tình trạng (`Đóng`/`Mở`).
- **Điểm hạn chế / Lỗi hiện hữu**:
  - `btn_xoaMouseClicked` viết sai điều kiện `if (selectedNode.getUserObject() == null)` nên bấm Xóa khi đang chọn phòng sẽ không chạy gì.
  - `ThemPhong` và `SuaThongTinPhong` dùng `== "Đóng"` (so sánh tham chiếu chuỗi) và gán ngược giá trị `0`/`1` so với hàm hiển thị (`1 -> "Đóng"`).
  - Không kiểm tra `ToiThieu <= ToiDa` hay trùng `MaPhong`.

---

### Chức năng 10: Quản lý Cơ sở vật chất (`QuanLyCSVCView`, `ThemCSVC`, `SuaVatTu`)
- **File**: [QuanLyCSVCView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/QuanLyCSVCView.java), [ThemCSVC.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/ThemCSVC.java), [SuaVatTu.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/SuaVatTu.java)
- **Mục đích**: Theo dõi danh sách vật tư theo từng phòng (`CSVC`), thêm mới, cập nhật tình trạng/ghi chú, xóa vật tư.
- **Luồng xử lý**:
  - Tải bảng qua `getListMaterials()`.
  - Thêm mới sinh mã ngẫu nhiên `"VT" + Random.nextInt(10000000)`.
  - Sửa gọi `updaetMaterial(csvc)` (tên hàm viết sai chính tả trong `DAO.java`).
  - Xóa gọi `deleteMaterial(id)`.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - Nhóm nút setting trên `QuanLyCSVCView` không được ẩn và không có sự kiện click.
  - `showMaterials()` không kiểm tra `null` cho `NgayThem`, `TinhTrang`, `GhiChu` (các cột này cho phép `NULL` trong SQL).
  - Thông báo lỗi xóa hiển thị nhầm `"Không thể xóa sinh viên này..."`.

---

### Chức năng 11: Quản lý Thu phí & Phát sinh (`ThuPhiView` và các dialog con)
- **File**: [ThuPhiView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/ThuPhiView.java), [ThemPhatSinh.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/ThemPhatSinh.java), [SuaPhatSinh.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/SuaPhatSinh.java), [ThemPhatSinhPhong.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/ThemPhatSinhPhong.java), [SuaPhatSinhPhong.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/SuaPhatSinhPhong.java)
- **Mục đích**:
  1. **Quản lý danh mục dịch vụ phát sinh (`PhatSinh`)**: Thêm/Sửa/Xóa loại phí (Điện, Nước, Wifi, Giữ xe...).
  2. **Quản lý hóa đơn phát sinh theo phòng (`HoaDon`, `PS_Phong`)**: Lọc theo Dãy -> Phòng -> Năm -> Tháng, tính tổng tiền, thêm phát sinh vào hóa đơn tháng của phòng, sửa số lượng, xóa mục phát sinh.
- **Điểm hạn chế / Lỗi hiện hữu**:
  - `showServices()` thêm 5 cột vào bảng chỉ có 4 tiêu đề cột, làm lệch cột và mất hiển thị `Đơn vị tính`.
  - Sau khi lọc bảng hóa đơn theo phòng/tháng, danh sách `tableThuPhiList` không đồng bộ với bảng đang hiển thị nên bấm Sửa có thể mở nhầm dòng; nút Xóa lại gọi `getListBills(modelBills)` trước khi lấy dòng đang chọn.
  - Trong `ThemPhatSinhPhong`, vòng lặp `for (HoaDon bill : bills)` tạo mới hóa đơn và `return` ngay ở hóa đơn đầu tiên không khớp thay vì duyệt hết danh sách.

---

### Chức năng 12: Thống kê (`ThongKeView`)
- **File**: [ThongKeView.java](file:///Users/aiisu/Phân%20tích%20và%20thiết%20kế/src/quanlyktx/view/Admin/ThongKeView.java)
- **Mục đích**: Trực quan hóa dữ liệu KTX bằng biểu đồ cột 3D (`JFreeChart`) và bảng số liệu qua 5 tab:
  1. **Sinh viên**: Tổng số sinh viên theo từng năm (`getTotalStudentWithYear`).
  2. **Dãy**: Số sinh viên từng phòng theo Dãy & Năm (`getListRoomwithNumberStudentByIDRange`).
  3. **Phòng kí túc**: Số sinh viên trong một phòng cụ thể (`getTotalStudentInRoom`).
  4. **Thu phí KTX**: Doanh thu tiền phòng theo năm (`getTotalCostStudentWithEveryYear`).
  5. **Thu phí phát sinh**: Doanh thu phí phát sinh theo năm (`getTotalCostServicesWithEveryYear`).
- **Điểm hạn chế / Lỗi hiện hữu**:
  - Tab Dãy, Thu phí KTX, Thu phí phát sinh đều lấy tiêu đề biểu đồ từ `cb_thong_ke_phong.getSelectedItem()` của Tab 3.
  - Chọn `"Default"` ở `cb_day` (Tab 2) làm khóa `cb_nam` và không mở khóa lại khi chọn dãy hợp lệ.

---

## 3. Cấu trúc Cơ sở dữ liệu (`QLY_KTX_Mk3` trong `ktx.sql`)

| STT | Tên bảng | Khóa chính (PK) | Khóa ngoại (FK) & Ghi chú |
|---|---|---|---|
| 1 | `Role` | `ID_role` | Phân loại vai trò (`0`, `1`) |
| 2 | `TaiKhoan` | `TenTK` | `ID_role -> Role(ID_role)` |
| 3 | `QuanLy` | `IDQuanLy` | `TTKQuanLy -> TaiKhoan(TenTK)` |
| 4 | `SinhVien` | `MSSV` | `TTKSinhVien -> TaiKhoan(TenTK)` |
| 5 | `ThanNhan` | `MSSV` | `MSSV -> SinhVien(MSSV)` (`WITH NOCHECK`) |
| 6 | `Day` | `MaDay` | `H, I, J, Q` (Nam); `K, M, N, P` (Nữ) |
| 7 | `LoaiPhong` | `MaLoaiPhong` | `L1` (420k), `L2` (330k), `L3` (120k) |
| 8 | `Phong` | `MaPhong` | `MaDay -> Day`, `MaLoaiPhong -> LoaiPhong` |
| 9 | `HopDong` | `ID_HopDong` | `IDQuanLy -> QuanLy`, `MSSV -> SinhVien`, `MaPhong -> Phong` |
| 10 | `CSVC` | `Id` | `MaPhong -> Phong` |
| 11 | `PhatSinh` | `MaPS` | Danh mục dịch vụ (`PS01`..`PS6`) |
| 12 | `HoaDon` | `MaHD` | `MaPhong -> Phong` |
| 13 | `PS_Phong` | `MaPS_Phong` | `MaHD -> HoaDon`, `MaPS -> PhatSinh` |
