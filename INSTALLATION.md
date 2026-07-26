# HƯỚNG DẪN CÀI ĐẶT & THIẾT LẬP DỰ ÁN SANG HOMESTAY

Tài liệu này chi tiết các bước thiết lập môi trường phát triển (Development Environment) và triển khai ứng dụng SANG Homestay trên hệ điều hành Windows/Linux.

---

## 1. YÊU CẦU PHẦN CỨNG & PHẦN MỀM

| Thành phần | Yêu cầu tối thiểu |
|---|---|
| Hệ điều hành | Windows 10/11, macOS, Linux |
| Java Development Kit | Java 17 / Java 21 OpenJDK / Oracle JDK |
| Database Engine | MySQL 8.0 Server |
| IDE Khuyến nghị | IntelliJ IDEA / Eclipse / VS Code |
| Web Browser | Google Chrome, Edge, Firefox mới nhất |

---

## 2. CÁC CÁCH CHẠY DỰ ÁN (3 CÁCH RẤT DỄ)

### CÁCH 1: Sử dụng Maven Wrapper (Khuyên dùng - Không cần cài đặt Maven)
Tôi đã bổ sung file Maven Wrapper (`mvnw.cmd`) vào dự án. Bạn chỉ cần mở Terminal (PowerShell / Command Prompt) tại thư mục dự án và gõ:

```powershell
.\mvnw spring-boot:run
```

---

### CÁCH 2: Chạy Trực Tiếp Bằng IntelliJ IDEA (Nhanh nhất)
1. Mở **IntelliJ IDEA** -> Chọn **Open** -> Chọn thư mục `e:\trong nhà\DATN_homestay`.
2. IntelliJ sẽ tự động nhận diện project Maven và tải các thư viện trong `pom.xml`.
3. Tìm file: `src/main/java/com/sang/homestay/SangHomestayApplication.java`.
4. Nhấn chuột phải chọn **Run 'SangHomestayApplication'** (hoặc ấn `Shift + F10`).

---

### CÁCH 3: Cài Đặt Maven Tùy Chỉnh (Nếu muốn dùng lệnh `mvn` toàn cục)
1. Tải Apache Maven tại: https://maven.apache.org/download.cgi
2. Giải nén và thêm đường dẫn `bin` của Maven vào biến môi trường `PATH` của Windows.
3. Sau khi cài xong, mở lại Terminal và chạy lệnh:
   ```bash
   mvn spring-boot:run
   ```

---

## 3. CẤU HÌNH DATABASE MYSQL

Tạo database MySQL tên `sang_homestay_db`:
```sql
CREATE DATABASE sang_homestay_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Kiểm tra thông số kết nối tại `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sang_homestay_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=admin
```
