# SOFTWARE REQUIREMENTS SPECIFICATION (SRS)
## HỆ THỐNG ĐẶT THUÊ PHÒNG HOMESTAY KẾT HỢP AI TƯ VẤN (SANG HOMESTAY)

---

### 1. GIỚI THIỆU (INTRODUCTION)

#### 1.1. Mục đích (Purpose)
Tài liệu Software Requirements Specification (SRS) này mô tả chi tiết các yêu cầu nghiệp vụ, chức năng, phi chức năng và kiến trúc kỹ thuật của hệ thống **SANG Homestay** - Website Đặt Thuê Phòng Homestay Tích Hợp AI Tư Vấn. Tài liệu dành cho các bên liên quan bao gồm: Giảng viên hướng dẫn/hội đồng đánh giá đồ án, nhà phát triển (Developers), kiểm thử viên (Testers) và người vận hành (Admin).

#### 1.2. Phạm vi hệ thống (Scope)
SANG Homestay là một nền tảng thương mại điện tử chuyên cung cấp dịch vụ đặt phòng homestay phân khúc cao cấp (*Modern Luxury*). Hệ thống phục vụ 3 đối tượng người dùng chính:
- **Khách tham quan (Guest)**: Tìm kiếm homestay, xem thông tin, nhận tư vấn AI.
- **Khách hàng (Customer)**: Đăng ký/Đăng nhập, đặt phòng, thanh toán trực tuyến mô phỏng, quản lý wishlist, lịch sử đặt phòng, đánh giá trải nghiệm, trò chuyện cùng AI Assistant.
- **Quản trị viên (Admin)**: Quản lý toàn bộ danh mục hệ thống (Users, Homestays, Rooms, Bookings, Payments, Reviews, Banners, AI Prompts) và theo dõi báo cáo doanh thu & hiệu suất hoạt động qua Dashboard Analytics.

#### 1.3. Định danh thương hiệu (Brand Identity)
Website vận hành dưới khẩu hiệu **SANG**:
- **S - Serenity**: Mang lại sự bình yên, thư thái tuyệt đối cho khách hàng.
- **A - Authentic**: Trải nghiệm không gian lưu trú chân thực, đậm đà bản sắc địa phương.
- **N - Noble**: Phong cách phục vụ quý phái, đẳng cấp và sang trọng.
- **G - Grace**: Những kỉ niệm thanh lịch, đáng nhớ trong mỗi chuyến đi.

Slogan: *"Experience Serenity, Authentic Living, Noble Hospitality and Graceful Memories."*

---

### 2. TỔNG QUAN HỆ THỐNG (SYSTEM OVERVIEW)

#### 2.1. Kiến trúc tổng thể (Architecture Overview)
Hệ thống tuân thủ kiến trúc **MVC 5-Layer Enterprise Architecture** sử dụng Java 21 & Spring Boot 3.x:
1. **Presentation Layer**: Thymeleaf Templates + Modern Luxury CSS + JavaScript ES6 + Bootstrap 5.
2. **Controller Layer**: RESTful & Spring MVC Controllers tiếp nhận request, validate input và điều hướng view/JSON responses.
3. **Service Layer**: Xử lý logic nghiệp vụ, transaction management, tích hợp AI Assistant Module và Security mapping.
4. **Repository Layer**: Spring Data JPA / Hibernate tương tác với MySQL 8.
5. **Database Layer**: RDBMS MySQL 8 với các bảng được chuẩn hóa tối thiểu 3NF.

#### 2.2. Các vai trò người dùng (User Roles & Permissions)
- **GUEST**: 
  - Xem trang chủ, danh sách homestay, chi tiết phòng.
  - Lọc/Tìm kiếm homestay theo vị trí, giá, số người, tiện nghi.
  - Sử dụng AI Assistant tư vấn nhanh.
  - Đăng ký tài khoản mới.
- **CUSTOMER**: 
  - Bao gồm toàn bộ quyền GUEST.
  - Đăng nhập, thay đổi thông tin cá nhân & avatar, đổi mật khẩu.
  - Tạo đơn đặt phòng, chọn ngày check-in / check-out, chọn số khách.
  - Thực hiện thanh toán mô phỏng (VNPay Mockup / Trực tiếp).
  - Quản lý Wishlist (yêu thích).
  - Xem lịch sử đặt phòng, hủy phòng (nếu hợp lệ), in hóa đơn HTML/PDF.
  - Đăng bình luận & chấm điểm sao đánh giá (chỉ thực hiện sau khi lưu trú thành công).
  - Lưu và xem lịch sử trò chuyện AI Chat History.
- **ADMIN**: 
  - Bao gồm quyền nâng cao quản trị toàn bộ hệ thống.
  - Xem Dashboard thống kê tổng quan (doanh thu, lượt booking, số user, tỷ lệ lấp đầy).
  - Quản lý CRUD: Nối thông tin Người dùng, Vai trò, Homestay, Loại phòng, Phòng, Tiện nghi, Hình ảnh, Booking, Thanh toán, Đánh giá, Banner quảng cáo.
  - Quản lý System Prompts & Logs cho AI Engine.

---

### 3. YÊU CẦU CHỨC NĂNG (FUNCTIONAL REQUIREMENTS)

#### 3.1. Module Khách Hàng (Customer Features)
- **FR-01: Trang Chủ & Hero Banner**:
  - Banner sang trọng hiển thị khẩu hiệu SANG (Serenity, Authentic, Noble, Grace) kèm hiệu ứng CSS animations.
  - Khối danh sách Homestay Nổi bật, Ưu đãi đặc biệt, Đánh giá của khách hàng tiêu biểu.
  - Widget AI Assistant đặt tại vị trí cố định (Bottom-Right).
- **FR-02: Tài Khoản & Bảo Mật**:
  - Đăng ký (Email, Username, Password, Confirm Password).
  - Đăng nhập (Username/Email + Password), mã hóa mật khẩu BCrypt, hỗ trợ "Remember Me".
  - Trang hồ sơ cá nhân: cập nhật thông tin, upload avatar lưu trữ local, đổi mật khẩu.
  - Quên mật khẩu & khôi phục tài khoản.
- **FR-03: Tìm Kiếm & Lọc Homestay**:
  - Tìm kiếm theo từ khóa (tên homestay, địa điểm).
  - Lọc đa tiêu chí: Khoảng giá (min-max), địa điểm/thành phố, số lượng khách tối đa, danh sách tiện nghi (Wifi, Pool, BBQ, Jacuzzi,...).
  - Sắp xếp: Theo giá (tăng/giảm), đánh giá sao cao nhất, mới nhất.
- **FR-04: Chi Tiết Homestay & Phòng**:
  - Hiển thị bộ sưu tập hình ảnh high-res, thông tin chi tiết, địa chỉ + bản đồ vị trí.
  - Danh sách các loại phòng, giá theo đêm, sức chứa, tiện nghi đi kèm.
  - Danh sách đánh giá & điểm trung bình từ khách hàng đã ở.
- **FR-05: Đặt Phòng & Thanh Toán**:
  - Chọn ngày Check-in, Check-out, số lượng phòng và số khách.
  - Tính tổng chi phí tự động dựa trên số đêm và giá phòng.
  - Thanh toán mô phỏng qua cổng giả lập VNPay hoặc chuyển khoản ngân hàng.
- **FR-06: Lịch Sử Đặt Phòng & In Hóa Đơn**:
  - Xem danh sách booking theo trạng thái (Pending, Confirmed, Completed, Cancelled).
  - Hủy đơn đặt phòng (áp dụng quy định trước ngày check-in).
  - Xem và in hóa đơn chi tiết trực tiếp từ trình duyệt.
- **FR-07: Wishlist & Đánh Giá**:
  - Thêm / Xóa homestay khỏi danh sách yêu thích.
  - Chấm điểm sao (1 - 5 sao) và để lại phản hồi cho đơn đặt phòng trạng thái "Completed".

#### 3.2. Module AI Assistant (Tư Vấn Thông Minh)
- **FR-08: AI Chat Widget**:
  - Giao diện chat nổi đẹp mắt, phản hồi thời gian thực qua REST API (`/api/chat`).
  - Hỗ trợ câu hỏi tự do hoặc các gợi ý nhanh (Quick Prompts): "Tìm homestay cho 4 người tại Đà Lạt giá dưới 2 triệu", "Gợi ý lịch trình 3 ngày 2 đêm tại Sapa",...
  - Tích hợp Google Gemini REST API với Smart Rule-Based Engine Fallback nếu mất kết nối Internet/API Key hết hạn.
  - Lưu vết lịch sử trò chuyện `chat_history` theo User ID.

#### 3.3. Module Admin (Quản Trị Hệ Thống)
- **FR-09: Dashboard & Reports**:
  - Thống kê chỉ số quan trọng (Total Users, Active Homestays, Total Bookings, Revenue).
  - Biểu đồ Chart.js hiển thị doanh thu theo tháng/năm, tỷ lệ lấp đầy phòng (Occupancy Rate).
  - Thống kê Top Homestay được đặt nhiều nhất & Top Khách hàng thân thiết.
- **FR-10: Quản Lý CRUD Danh Mục**:
  - Quản lý Homestay, Room, Room Type, Amenity, Images (Upload file local storage).
  - Quản lý Đơn đặt phòng (Booking status: Pending -> Confirmed -> Completed / Cancelled).
  - Quản lý Người dùng & Phân quyền Role.
  - Quản lý Đánh giá (Review Moderation - duyệt/ẩn bình luận vi phạm).
  - Quản lý Banner khuyến mãi & Cấu hình System Prompt cho AI Assistant.

---

### 4. YÊU CẦU PHI CHỨC NĂNG (NON-FUNCTIONAL REQUIREMENTS)

#### 4.1. Hiệu năng (Performance)
- Thời gian phản hồi trang web (Page Load Time) < 1.5 giây trên kết nối mạng tiêu chuẩn.
- Phản hồi của AI Assistant < 2 giây.
- Hỗ trợ khả năng xử lý đồng thời 200+ yêu cầu/giây.

#### 4.2. Bảo mật (Security)
- Mật khẩu mã hóa bằng **BCrypt** với độ phức tạp cao (strength 10+).
- Sử dụng **Spring Security 6** kiểm soát phân quyền dựa trên Role (RBAC).
- Phòng chống tấn công phổ biến: **SQL Injection** (qua Spring Data JPA Parameterized Queries), **XSS** (Thymeleaf HTML escaping), **CSRF** (Spring Security CSRF Tokens).
- Phân tách môi trường cấu hình bí mật (API Key, Database Password) tại `application.properties`.

#### 4.3. Giao diện & Trải nghiệm (UI/UX)
- Đáp ứng chuẩn **Responsive Web Design (RWD)** tương thích 100% trên Mobile (iPhone/Android), Tablet và Desktop.
- Đạt tiêu chuẩn thẩm mỹ Modern Luxury: Bảng màu sang trọng, bo góc 12px, shadow nhẹ, hiệu ứng chuyển trang mượt mà.

#### 4.4. Khả năng bảo trì & Mở rộng (Maintainability & Extensibility)
- Mã nguồn viết theo nguyên lý **SOLID**, phân tách thành các gói (`config`, `controller`, `service`, `repository`, `entity`, `dto`, `mapper`, `exception`, `ai`, `security`).
- Hệ thống hỗ trợ thay thế linh hoạt bộ máy AI (Gemini API / OpenAI API / Local LLM) mà không làm ảnh hưởng đến các module khác.
