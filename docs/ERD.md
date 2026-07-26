# THIẾT KẾ CƠ SỞ DỮ LIỆU (DATABASE ERD SPECIFICATION)
## HỆ THỐNG SANG HOMESTAY

Cơ sở dữ liệu được thiết kế đạt chuẩn **3NF (Third Normal Form)**, đảm bảo tính toàn vẹn dữ liệu, loại bỏ dư thừa và tối ưu hóa truy vấn cho các thao tác đọc/ghi của hệ thống đặt phòng homestay tích hợp AI.

---

## 1. DANH SÁCH CÁC BẢNG DỮ LIỆU (18 TABLES)

| STT | Tên bảng | Chức năng chính | Chuẩn hóa |
|---|---|---|---|
| 1 | `users` | Thấu kính thông tin tài khoản người dùng | 3NF |
| 2 | `roles` | Vai trò quyền hạn hệ thống (ADMIN, CUSTOMER) | 3NF |
| 3 | `user_roles` | Bảng trung gian gán vai trò người dùng | 3NF |
| 4 | `homestays` | Thông tin tổng quan địa điểm Homestay | 3NF |
| 5 | `room_types` | Phân loại phòng (Deluxe, Villa, Bungalow, Penthouse) | 3NF |
| 6 | `rooms` | Chi tiết phòng cho thuê | 3NF |
| 7 | `room_images` | Bộ sưu tập hình ảnh phòng & homestay | 3NF |
| 8 | `amenities` | Danh mục tiện nghi (Wi-Fi, Pool, BBQ, Jacuzzi) | 3NF |
| 9 | `room_amenities` | Bảng trung gian gán tiện nghi cho phòng | 3NF |
| 10 | `bookings` | Thông tin đơn đặt phòng | 3NF |
| 11 | `booking_details` | Chi tiết các phòng trong đơn hàng | 3NF |
| 12 | `payments` | Giao dịch thanh toán (VNPay Mockup, Ngân hàng) | 3NF |
| 13 | `reviews` | Đánh giá & Bình luận của khách hàng | 3NF |
| 14 | `favorites` | Danh sách Homestay yêu thích (Wishlist) | 3NF |
| 15 | `chat_history` | Lưu vết lịch sử trò chuyện AI Assistant | 3NF |
| 16 | `ai_logs` | Nhật ký tokens & hiệu năng gọi API AI | 3NF |
| 17 | `banners` | Banner quảng cáo Hero slider | 3NF |
| 18 | `ai_prompts` | Cấu hình System Prompt cho AI | 3NF |

---

## 2. QUY ĐỊNH RÀNG BUỘC (CONSTRAINTS & INDEXES)

1. **Khóa chính (Primary Key)**: Mọi bảng chính đều có khóa chính tự tăng `BIGINT AUTO_INCREMENT`.
2. **Khóa ngoại (Foreign Key)**:
   - `user_roles` -> `users(id)` & `roles(id)` (`CASCADE`)
   - `rooms` -> `homestays(id)` (`CASCADE`) & `room_types(id)`
   - `room_amenities` -> `rooms(id)` & `amenities(id)` (`CASCADE`)
   - `bookings` -> `users(id)`
   - `payments` -> `bookings(id)` (`CASCADE`)
   - `reviews` -> `users(id)` & `homestays(id)` (`CASCADE`)
   - `favorites` -> `users(id)` & `homestays(id)` (`CASCADE`)
3. **Chỉ mục Index**:
   - Unique Index trên `users(username)`, `users(email)`.
   - Unique Index trên `homestays(slug)`.
   - Unique Index trên `bookings(booking_code)`.
   - Index tìm kiếm trên `homestays(city)`, `rooms(price_per_night)`.

---

## 3. SQL SCRIPTS LOCATION

- Core Schema: [sql/schema.sql](file:///e:/trong%20nh%C3%A0/DATN_homestay/sql/schema.sql)
- Seed Data: [sql/data.sql](file:///e:/trong%20nh%C3%A0/DATN_homestay/sql/data.sql)
