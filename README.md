# SANG HOMESTAY & RETREATS - WEBSITE ĐẶT THUÊ HOMESTAY KẾT HỢP AI TƯ VẤN

[![Java Version](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-green.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-brightgreen.svg)](LICENSE)

**SANG Homestay** là hệ thống đặt phòng homestay phân khúc cao cấp (*Modern Luxury*) kết hợp Trợ lý Trí tuệ Nhân tạo (AI Assistant), được thiết kế và triển khai chuẩn kiến trúc doanh nghiệp 5 tầng (Presentation -> Controller -> Service -> Repository -> Database) tuân thủ nghiêm ngặt nguyên lý **SOLID** và Clean Code.

---

## 🌟 NHẬN DIỆN THƯƠNG HIỆU & KHẨU HIỆU SANG

Khẩu hiệu thương hiệu **SANG**:
- **S - Serenity**: Bình yên tuyệt đối giữa thiên nhiên.
- **A - Authentic**: Sống bản địa chân thực, sâu sắc.
- **N - Noble**: Phục vụ quý phái, chuẩn 5 sao.
- **G - Grace**: Lưu giữ kí niệm thanh lịch, kiêu hãnh.

*Slogan:* **"Experience Serenity, Authentic Living, Noble Hospitality and Graceful Memories."**

---

## 🛠 CÔNG NGHỆ BẮT BUỘC

- **Backend**: Java 21, Spring Boot 3.2.4 (Spring MVC, Spring Security 6, Spring Data JPA/Hibernate, Validation, Lombok, RESTful API, Maven).
- **Database**: MySQL 8.0 (DDL Schema & DML Data Scripts).
- **Frontend**: Thymeleaf Engine, HTML5, CSS3 Custom Luxury Design System, Bootstrap 5.3, JavaScript ES6, Chart.js.
- **AI Module**: Tích hợp Google Gemini REST API Client + Smart Rule-Based Engine Fallback, lưu vết `chat_history` và `ai_logs`.
- **Security**: Spring Security 6, BCrypt Password Encoding, Role-Based Access Control (ROLE_ADMIN, ROLE_CUSTOMER).

---

## 📁 CẤU TRÚC THƯ MỤC DỰ ÁN

```text
DATN_homestay/
├── docs/                      # Tài liệu đồ án (SRS.md, DIAGRAMS.md, ERD.md)
├── sql/                       # DDL Schema & Seed Data SQL scripts
│   ├── schema.sql
│   └── data.sql
├── src/
│   ├── main/
│   │   ├── java/com/sang/homestay/
│   │   │   ├── config/        # Môi trường & Beans config
│   │   │   ├── controller/    # Auth, Customer, Admin & REST Controllers
│   │   │   ├── dto/           # RegisterDTO, ProfileDTO, ChatDTO...
│   │   │   ├── entity/        # User, Homestay, Room, Booking, Review...
│   │   │   ├── repository/    # Spring Data JPA Repositories
│   │   │   ├── security/      # SecurityConfig & CustomUserDetailsService
│   │   │   ├── service/       # Business Services & Implementations
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql & data.sql
│   │       ├── static/        # CSS, JS (chat-widget.js), Images (hero, homestays, rooms...)
│   │       └── templates/     # Thymeleaf templates (layouts, customer, admin, auth)
│   └── test/java/             # Unit Test Suites (UserServiceTest, BookingServiceTest)
├── pom.xml
├── README.md
├── INSTALLATION.md
├── USER_GUIDE.md
└── CREDITS.md
```

---

## 🚀 HƯỚNG DẪN KHỞI CHẠY DỰ ÁN TẠI LOCAL

### 1. Chuẩn Bị Môi Trường
- **JDK**: Java 21 LTS trở lên.
- **Database**: MySQL 8.0 Server (khởi chạy tại port 3306).
- **Maven**: 3.8+ (hoặc Maven Wrapper đi kèm).

### 2. Cấu Hình Cơ Sở Dữ Liệu
Tạo database MySQL tên `sang_homestay_db`:
```sql
CREATE DATABASE sang_homestay_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```
Kiểm tra thông số kết nối tại file `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sang_homestay_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

### 3. Biên Dịch & Chạy Ứng Dụng
Mở Terminal tại thư mục gốc dự án:
```bash
mvn clean package -DskipTests
mvn spring-boot:run
```

### 4. Truy Cập Hệ Thống
- **Trang Khách Hàng**: `http://localhost:8080`
- **Trang Quản Trị Admin**: `http://localhost:8080/admin`
- **Tài khoản Admin mặc định**:
  - Username: `admin`
  - Password: `password123`
- **Tài khoản Khách hàng mặc định**:
  - Username: `customer1`
  - Password: `password123`

---

## 📄 GIẤY PHÉP & TÁC GIẢ

- **Đề Tài**: Đồ Án Tốt Nghiệp Xây Dựng Website Đặt Thuê Phòng Homestay Kết Hợp AI.
- **Tác giả**: Antigravity Solution Architecture & Software Engineering Team.
