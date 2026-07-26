# HƯỚNG DẪN SỬ DỤNG HỆ THỐNG SANG HOMESTAY

Tài liệu này hướng dẫn chi tiết các thao tác cho **Khách Hàng** và **Quản Trị Viên (Admin)** trên website SANG Homestay.

---

## 1. DÀNH CHO KHÁCH HÀNG (CUSTOMER GUIDE)

### 1.1. Đăng Ký & Đăng Nhập
1. Truy cập `http://localhost:8080/register` để tạo tài khoản mới.
2. Truy cập `http://localhost:8080/login` để đăng nhập.
3. Vào trang **Hồ Sơ Cá Nhân** (`/profile`) để cập nhật họ tên, điện thoại, avatar hoặc đổi mật khẩu.

### 1.2. Tìm Kiếm & Xem Chi Tiết Homestay
1. Tại Trang Chủ hoặc mục **Homestay**, nhập từ khóa địa điểm (ví dụ: Đà Lạt, Phú Quốc, Sa Pa, Hà Nội).
2. Nhấn nút **Chi tiết** tại homestay mong muốn để xem hình ảnh panorama, tiện nghi (Pool, BBQ, Jacuzzi) và danh sách phòng trống.

### 1.3. Đặt Phòng & Thanh Toán Mô Phỏng
1. Tại trang chi tiết homestay, chọn phòng muốn đặt và nhấn **Đặt Phòng Ngay**.
2. Điền thông tin check-in, check-out, số người và thông tin liên hệ.
3. Hệ thống chuyển sang **Cổng Thanh Toán Mô Phỏng VNPay** (`/bookings/pay/{id}`).
4. Chọn phương thức thanh toán giả lập và nhấn **Hoàn Tất Thanh Toán**.
5. Nhận hóa đơn điện tử tại `/bookings/invoice/{bookingCode}` (có thể nhấn **In Hóa Đơn** để xuất sang định dạng PDF).

### 1.4. Trò Chuyện Cùng AI Assistant
1. Nhấn vào biểu tượng robot **AI Assistant** nổi ở góc dưới bên phải màn hình.
2. Chọn các câu hỏi gợi ý nhanh (ví dụ: *"Đà Lạt < 2tr"*, *"Villa Phú Quốc"*) hoặc nhập câu hỏi bất kỳ.
3. Trợ lý AI sẽ tư vấn homestay phù hợp và gợi ý lịch trình du lịch hấp dẫn.

---

## 2. DÀNH CHO QUẢN TRỊ VIÊN (ADMIN GUIDE)

### 2.1. Đăng Nhập Quản Trị
- Truy cập `http://localhost:8080/login` với tài khoản `admin` / `password123`.
- Nhấn chọn **Quản trị Admin** trên menu cá nhân để tới Dashboard (`http://localhost:8080/admin`).

### 2.2. Các Thao Tác Quản Lý
- **Dashboard**: Thống kê số lượng user, homestay, tổng đơn hàng, doanh thu thực tế và biểu đồ Chart.js.
- **Quản lý Homestay**: Thêm mới, chỉnh sửa thông tin, đổi ảnh featured, xóa homestay (`/admin/homestays`).
- **Quản lý Phòng**: Quản lý chi tiết giá thuê/đêm, sức chứa, loại phòng (`/admin/rooms`).
- **Quản lý Bookings**: Cập nhật trạng thái đơn đặt phòng (PENDING -> CONFIRMED -> COMPLETED / CANCELLED).
- **Quản lý Người Dùng**: Mở / Khóa tài khoản người dùng vi phạm quy định.
