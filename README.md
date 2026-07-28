# 🏛️ SANG HOMESTAY - PLATFORM ĐẶT PHÒNG HOMESTAY CAO CẤP KẾT HỢP TRỢ LÝ AI

[![Java Version](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-green.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-brightgreen.svg)](LICENSE)
[![Build Status](https://img.shields.io/badge/Build-Passing-brightgreen.svg)]()

**SANG Homestay** là hệ thống nền tảng Đặt phòng Homestay & Luxury Retreats cao cấp phân khúc *Modern Luxury* kết hợp Trợ lý Trí tuệ Nhân tạo (AI Assistant), được kiến trúc theo mô hình 5 tầng chuẩn doanh nghiệp (Presentation ➔ Controller ➔ Service ➔ Repository ➔ Database) tuân thủ nghiêm ngặt nguyên lý **SOLID**, Clean Code & Security Best Practices.

---

## 🌟 TRIẾT LÝ THƯƠNG HIỆU & KHẨU HIỆU SANG

**SANG** đại diện cho 4 trụ cột nghỉ dưỡng kiêu hãnh:
- 🌿 **S - Serenity**: Bình yên tuyệt đối giữa không gian thiên nhiên.
- 🏞️ **A - Authentic**: Trải nghiệm văn hóa bản địa chân thực, sâu sắc.
- 👑 **N - Noble**: Phục vụ quý phái, đẳng cấp chuẩn 5 sao.
- 💖 **G - Grace**: Lưu giữ kí niệm thanh lịch, kiêu hãnh.

> 💎 **Slogan**: *"Experience Serenity, Authentic Living, Noble Hospitality and Graceful Memories."*

---

## ✨ CÁC TÍNH NĂNG NỔI BẬT HỆ THỐNG

### 1. 🤖 Trợ Lý Ảo AI Tư Vấn Thông Minh (Google Gemini AI)
- Tích hợp **Google Gemini REST API** kết hợp bộ quy tắc Rule-Based Engine Fallback.
- Gợi ý phòng, tư vấn giá, lộ trình du lịch theo ngân sách và vị trí thời gian thực.
- Hỗ trợ giải đáp chính sách Hủy phòng & Chăm sóc khách hàng hotline 24/7 (**`0912.345.678`**).

### 2. 🎟️ Hệ Thống Áp Dụng Voucher & Chiết Khấu Ưu Đãi Minh Bạch
- Tự động nạp mã giảm giá (`WELCOME10` - 10%, `SUMMER2026` - 20%, `VIPLUXURY30` - 30%).
- **Phân quyền Voucher VIP**: Chỉ tài khoản đạt hạng VIP mới nhìn thấy và sử dụng được Voucher đặc quyền 30%.
- Báo cáo hóa đơn trực tuyến & PDF hiển thị chi tiết: **Giá gốc**, **Số tiền trừ của Voucher**, **Tổng thực thu**.

### 3. 👑 Tự Động Nâng Hạng VIP & Gửi Email Chúc Mừng (Anti-Spam Optimized)
- Tự động tính toán cấp độ Hội viên dựa trên lượt đặt phòng (≥ 5 lượt đặt) hoặc tổng chi tiêu (≥ 10M).
- Các cấp độ: ⭐ **MEMBER** ➔ 🥈 **SILVER** ➔ 👑 **GOLD** ➔ 💎 **DIAMOND**.
- Bộ phát Email tối ưu Anti-Spam (Header mã hóa UTF-8, Plain text + HTML multipart) đảm bảo gửi thư chúc mừng nâng hạng VIP trực tiếp vào Hộp thư chính (Inbox).

### 4. 📄 Xuất Hóa Đơn PDF & In Ấn Trực Tiếp (iText PDF Engine)
- Tự động tạo file PDF Hóa đơn chuẩn ISO đính kèm Email xác nhận đặt phòng.
- Trang xem hóa đơn trực tuyến hỗ trợ tính năng **Print PDF** chuyên nghiệp.

### 5. 🛡️ Quản Lý Đặt Phòng Admin & Ràng Buộc Trạng Thái Nghiệp Vụ
- Phân quyền Quản trị viên (`ROLE_ADMIN`) và Khách hàng (`ROLE_CUSTOMER`).
- Ràng buộc nghiệp vụ nghiêm ngặt: Các đơn có **ngày Check-in ở tương lai** không thể bị chuyển sang trạng thái *🔑 Nhận Phòng* hoặc *🏁 Đã Trả Phòng*.

---

## 🛠️ CÔNG NGHỆ BẮT BUỘC & KIẾN TRÚC

- **Backend Core**: Java 17 LTS, Spring Boot 3.2.4 (Spring Data JPA, Spring Security 6, Spring Validation, Lombok, JavaMailSender).
- **Database**: MySQL 8.0 (Tự động khởi tạo Schema & Data Seed chuẩn hóa).
- **PDF & Document Engine**: iText / OpenPDF Core.
- **Frontend Architecture**: Thymeleaf Engine, HTML5 Semantic, CSS3 Luxury Design System, Bootstrap 5.3, Bootstrap Icons, JavaScript ES6.
- **Testing**: JUnit 5, Mockito, Spring Boot Integration Test Suite (`VipRankUpgradeIntegrationTest`).

---

## 📁 CẤU TRÚC THƯ MỤC DỰ ÁN

```text
DATN_homestay/
├── docs/                      # Tài liệu thiết kế (SRS.md, DIAGRAMS.md, ERD.md)
├── sql/                       # DDL Schema & Data SQL scripts
│   ├── schema.sql
│   └── data.sql
├── src/
│   ├── main/
│   │   ├── java/com/sang/homestay/
│   │   │   ├── config/        # DataInitializer, AsyncConfig...
│   │   │   ├── controller/    # AuthController, CustomerHomestayController, AdminController...
│   │   │   ├── dto/           # DTO Classes
│   │   │   ├── entity/        # User, Homestay, Room, Booking, Promotion, Review...
│   │   │   ├── repository/    # Spring Data JPA Repositories
│   │   │   ├── security/      # SecurityConfig, CustomUserDetailsService...
│   │   │   ├── service/       # Business Interfaces & Implementations
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/        # CSS, JS (chat-widget.js), Images (homestays, rooms, promos)
│   │       └── templates/     # Thymeleaf templates (layouts, customer, admin, auth)
│   └── test/java/             # Automated Integration & Unit Tests
├── pom.xml
├── README.md
├── INSTALLATION.md
├── USER_GUIDE.md
├── ACCOUNTS.txt               # Danh sách tài khoản thử nghiệm
└── CREDITS.md
```

---

## 🚀 HƯỚNG DẪN KHỞI CHẠY DỰ ÁN LOCAL

### 1. Chuẩn Bị Môi Trường
- **JDK**: Java 17 LTS trở lên.
- **Database**: MySQL 8.0 Server (chạy tại port `3306`).
- **Maven**: 3.8+ (hoặc dùng `mvnw` / `mvnw.cmd` đi kèm).

### 2. Khởi Tạo Cơ Sở Dữ Liệu MySQL
Tạo Database tên `sang_homestay_db`:
```sql
CREATE DATABASE sang_homestay_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Biên Dịch & Khởi Chạy
Mở Terminal tại thư mục gốc dự án:
```bash
# Biên dịch hệ thống
.\mvnw clean compile

# Chạy Server Spring Boot
.\mvnw spring-boot:run
```

### 4. Truy Cập Hệ Thống & Tài Khoản Thử Nghiệm
- **Trang Khách Hàng**: `http://localhost:8080`
- **Trang Quản Trị Admin**: `http://localhost:8080/admin`

| Vai trò | Username | Password | Mô tả |
| :--- | :--- | :--- | :--- |
| **Admin Chính 1** | `vincent_admin` | `password123` | Quản trị viên hệ thống (Nhận Email cảnh báo biến động data) |
| **Admin Chính 2** | `admin` | `password123` | Quản trị viên mặc định |
| **Khách hàng VIP** | `customer1` | `password123` | Hạng GOLD (12 đơn, 32M chi tiêu) |
| **Khách hàng Thường** | `vmc211.hym_ffc0` | `password123` | Hạng MEMBER (4 đơn, 7.6M chi tiêu - sẵn sàng test up rank) |

---

## 🧪 HỆ THỐNG KIỂM THỬ TỰ ĐỘNG & BÁO CÁO (QA TESTING)

### 1. Kiểm Thử Tích Hợp (JUnit Integration Tests)
Để chạy bộ kiểm thử tích hợp tự động hóa quy trình nâng hạng VIP và logic nghiệp vụ trên Backend:
```bash
.\mvnw test -Dtest=VipRankUpgradeIntegrationTest
```

### 2. Kiểm Thử Giao Diện Đầu Cuối (Selenium E2E Automated Tests)
Hệ thống được trang bị kịch bản kiểm thử tự động hóa E2E toàn diện bằng **Selenium (Python)** chạy trên Chrome Headless để kiểm tra luồng nghiệp vụ:
*Đăng nhập Admin ➔ Thêm Nhân Viên ➔ Thêm Phòng ➔ Khách Hàng Đặt Phòng ➔ Thanh Toán Giả Lập ➔ Xuất Hóa Đơn ➔ Admin Đối Soát Đơn Hàng.*

Để cài đặt thư viện kiểm thử và khởi chạy bộ test:
```bash
# Cài đặt thư viện cần thiết
pip install selenium webdriver-manager openpyxl

# Chạy test suite Selenium
python run_selenium_e2e.py
```
*Các ảnh chụp màn hình minh chứng quá trình test được lưu tự động tại thư mục [test-report/screenshots/](file:///e:/trong%20nh%C3%A0/DATN_homestay/test-report/screenshots).*

### 3. Báo Cáo Kiểm Thử (Excel & Markdown Reports)
Tất cả kết quả kiểm thử, danh sách lỗi và tổng quan kiểm thử đã được lập báo cáo tự động tại thư mục [test-report/](file:///e:/trong%20nh%C3%A0/DATN_homestay/test-report):
- 📊 [TestReport.xlsx](file:///e:/trong%20nh%C3%A0/DATN_homestay/test-report/TestReport.xlsx): Chi tiết 14 sheet với hơn 120+ test cases.
- 🐞 [BugReport.xlsx](file:///e:/trong%20nh%C3%A0/DATN_homestay/test-report/BugReport.xlsx): Danh sách và mức độ ưu tiên của các bug phát hiện.
- 📈 [TestSummary.xlsx](file:///e:/trong%20nh%C3%A0/DATN_homestay/test-report/TestSummary.xlsx): Tóm tắt tỷ lệ PASS/FAIL trực quan.
- 📝 [Testing_Report.md](file:///e:/trong%20nh%C3%A0/DATN_homestay/Testing_Report.md): Báo cáo tóm tắt bằng Markdown hiển thị kèm hình ảnh.

---

## 📄 LICENSE & NGUỒN PHÁT TRIỂN

- **Repository**: [https://github.com/manhcuong2112003/Homestay](https://github.com/manhcuong2112003/Homestay)
- **Tác giả**: Vũ Mạnh Cường (`manhcuong2112003@gmail.com`)
