# Hệ thống quản lý ký túc xá KTX HAU

Ứng dụng Java Swing quản lý đăng ký nội trú, sinh viên, phòng, hợp đồng, điện
nước, hóa đơn và thống kê. Dữ liệu được lưu trong MySQL.

## Yêu cầu

- JDK 17 trở lên.
- MySQL Server chạy trên máy cục bộ, cổng `3306` (XAMPP MySQL dùng được).
- Các thư viện trong `dist/lib/`.

## Khởi tạo cơ sở dữ liệu

1. Khởi động MySQL trong XAMPP Control Panel.
2. Mở XAMPP Shell và chạy:

   ```bash
   mysql -u root < "D:\HOCTAP\IT\JAVA\PTTKHT-HTQLKTX-2026\sql\ktx_hau.sql"
   ```

   Hoặc import `sql/ktx_hau.sql` bằng phpMyAdmin.
3. Kiểm tra schema đã có bảng:

   ```bash
   mysql -u root -e "SHOW TABLES FROM hau;"
   ```

> **Cảnh báo:** script `sql/ktx_hau.sql` bắt đầu bằng `DROP DATABASE IF EXISTS hau`.
> Chạy script sẽ xóa database `hau` hiện có trước khi tạo lại và nạp dữ liệu mẫu.
> Sao lưu dữ liệu trước nếu cần giữ lại.

## Cấu hình kết nối

Mặc định, `src/quanlyktx/config/DBconnection.java` kết nối tới:

- Host/cổng: `localhost:3306`
- Database: `hau`
- Tài khoản: `root`
- Mật khẩu: để trống
- Time zone: `Asia/Ho_Chi_Minh`

Nếu cấu hình MySQL của bạn khác, cập nhật URL, tên đăng nhập và mật khẩu trong
`DBconnection.java`.

## Chạy ứng dụng

Mở dự án trong IntelliJ IDEA, đảm bảo các JAR trong `dist/lib/` được thêm vào
module dependencies, sau đó chạy lớp `Main` trong `src/Main.java`.

Tài khoản kiểm thử được tạo bởi script khởi tạo và cũng hiển thị trên màn hình
đăng nhập:

| Vai trò | Tên đăng nhập | Mật khẩu |
|---|---|---|
| Lãnh đạo (`ADMIN`) | `admin` | `123456` |
| Tổ hồ sơ (`HOSO`) | `hoso` | `123456` |
| Thu ngân (`THUNGAN`) | `thungan` | `123456` |
| Sinh viên (`SINHVIEN`) | `74DCTT20001` | `123456` |

Đây là thông tin đăng nhập mẫu để thử nghiệm, không dùng cho môi trường thật.

## Kiểm thử

`DatabaseSmokeTest` cần MySQL đang chạy, schema `hau` và dữ liệu mẫu đã được
nạp trước khi chạy.
