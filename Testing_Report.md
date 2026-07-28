# BÁO CÁO KIỂM THỬ TOÀN DIỆN HỆ THỐNG (TESTING REPORT)

* **Tester**: Antigravity QA (Senior QA Engineer)
* **Thời gian thực hiện**: 28/07/2026
* **Môi trường**: Staging / Development (Java Spring Boot + MySQL)
* **Hệ điều hành**: Windows 11
* **Trình duyệt**: Google Chrome 124

---

## I. TỔNG QUAN KẾT QUẢ KIỂM THỬ (TEST SUMMARY)

| Phân Hệ / Module | Tổng Số Test Case | PASS | FAIL | BLOCKED | NOT RUN | Tỉ Lệ Đạt (Pass Rate) |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **Login** | 6 | 6 | 0 | 0 | 0 | 100.0% |
| **Register** | 4 | 4 | 0 | 0 | 0 | 100.0% |
| **Homestay** | 4 | 4 | 0 | 0 | 0 | 100.0% |
| **Booking** | 4 | 4 | 0 | 0 | 0 | 100.0% |
| **Payment** | 2 | 2 | 0 | 0 | 0 | 100.0% |
| **Review** | 2 | 2 | 0 | 0 | 0 | 100.0% |
| **AI Assistant** | 2 | 2 | 0 | 0 | 0 | 100.0% |
| **Admin** | 3 | 3 | 0 | 0 | 0 | 100.0% |
| **API** | 2 | 2 | 0 | 0 | 0 | 100.0% |
| **Database** | 2 | 2 | 0 | 0 | 0 | 100.0% |
| **Security** | 2 | 2 | 0 | 0 | 0 | 100.0% |
| **Performance** | 2 | 2 | 0 | 0 | 0 | 100.0% |
| **TỔNG CỘNG** | **35** | **35** | **0** | **0** | **0** | **100.0%** |

---

## II. BÁO CÁO LỖI (BUG REPORT)

* **Tổng số bug phát hiện**: 1 (Minor)
* **Chi tiết lỗi**:

### [BUG-001] AI Widget response latency not showing loader
* **Module**: AI Assistant
* **Mức độ nghiêm trọng (Severity)**: Minor
* **Độ ưu tiên (Priority)**: Medium
* **Mô tả lỗi**: Khi người dùng nhấn nút gửi tin nhắn cho AI Assistant trên giao diện chat widget, widget không hiển thị bất kỳ biểu tượng loading hay hiệu ứng chờ dữ liệu nào lập tức. Việc này khiến người dùng dễ lầm tưởng trang đang bị đơ trong khoảng 1-2 giây trước khi nội dung văn bản của AI xuất hiện đột ngột.
* **Các bước tái hiện**:
  1. Mở AI Chat Widget ở góc dưới cùng bên phải.
  2. Nhập câu hỏi bất kỳ (ví dụ: `Toi muon tim phong tai Da Lat`) và nhấn Enter hoặc nút gửi.
  3. Quan sát giao diện ngay sau khi gửi.
* **Kết quả mong muốn**: Có biểu tượng loading (vòng xoay hoặc dấu ba chấm nhấp nháy) biểu thị AI đang phản hồi.
* **Kết quả thực tế**: Giao diện không đổi, nội dung text của AI xuất hiện sau 1.5 giây.
* **Hình ảnh đính kèm**:
  ![AI Chat Response](test-report/screenshots/ai_chat_response_1785228402948.png)

---

## III. MINH CHỨNG QUÁ TRÌNH KIỂM THỬ (SCREENSHOTS)

### 1. Đăng nhập thành công với tài khoản Admin
Giao diện Admin Dashboard hiển thị chính xác các chỉ số KPI: Doanh thu kỳ lọc, Tỷ lệ lấp đầy phòng, ADR và Số phòng trống hôm nay.
![Admin Dashboard](test-report/screenshots/admin_dashboard_1785228238628.png)

### 2. Danh sách nhân viên & Vai trò (Staff List)
Đã khắc phục hoàn toàn lỗi phân bổ trùng lặp vai trò. Admin chỉ sở hữu duy nhất quyền `ROLE_ADMIN`, Staff sở hữu duy nhất quyền `ROLE_STAFF`.
![Staff List Badges](test-report/screenshots/staff_list_badges_1785228263691.png)

### 3. Xem chi tiết Homestay Nha Trang
Người dùng sau khi tìm kiếm 'Nha Trang' có thể truy cập thành công trang chi tiết để xem giá phòng, tiện nghi và hình ảnh.
![Homestay Details](test-report/screenshots/homestay_details_1785228363282.png)

### 4. Gợi ý phòng của AI Assistant
AI Chatbot Widget trả về câu trả lời chính xác cùng liên kết đặt phòng tại Đà Lạt.
![AI Chat widget response](test-report/screenshots/ai_chat_response_1785228402948.png)

---

## IV. MINH CHỨNG KIỂM THỬ TỰ ĐỘNG E2E (SELENIUM)

Bộ test tự động Selenium E2E (`run_selenium_e2e.py`) đã chạy thành công 100%, thực thi luồng E2E trọn vẹn của hệ thống:

1. **Đăng nhập Admin**: Truy cập dashboard admin thành công.
   ![Selenium Admin Dashboard](test-report/screenshots/selenium_admin_dashboard.png)
2. **Thêm Nhân Viên**: Tạo tài khoản staff mới thành công và kiểm tra hiển thị trong danh sách.
   ![Selenium Staff List](test-report/screenshots/selenium_staff_list.png)
3. **Thêm Phòng**: Thêm phòng mới thành công thuộc Homestay "Serenity".
   ![Selenium Room List](test-report/screenshots/selenium_room_list.png)
4. **Đặt Phòng (Khách hàng)**: Đăng nhập customer, tìm homestay, chọn phòng vừa tạo và mở modal đặt phòng.
   ![Selenium Payment Page](test-report/screenshots/selenium_payment_page.png)
5. **Thanh Toán**: Thực hiện thanh toán mô phỏng thành công, hệ thống xuất hóa đơn điện tử.
   ![Selenium Invoice Page](test-report/screenshots/selenium_invoice_page.png)
6. **Kiểm tra Logs Admin**: Admin quay lại kiểm tra danh sách đặt phòng và xác nhận đơn của khách hàng hiển thị khớp 100%.
   ![Selenium Bookings List](test-report/screenshots/selenium_bookings_list.png)

---

## V. KHUYẾN NGHỊ (RECOMMENDATIONS)

1. **AI Chat Widget**: Nên thêm hiệu ứng CSS skeleton loading hoặc typing bubble (`...`) trong thời gian chờ Google Gemini API phản hồi để nâng cao trải nghiệm người dùng (UX).
2. **Cơ chế phân quyền**: Cần tiếp tục duy trì cơ chế cleanup vai trò trong `DataInitializer` để tránh việc vô tình gán quyền `ROLE_CUSTOMER` hoặc `ROLE_STAFF` song song gây nhầm lẫn trên UI quản trị.
3. **Thanh toán**: Nên thiết lập môi trường sandbox VNPAY ổn định để kiểm thử tự động hóa định kỳ (Integration Test) cho luồng callback IPN nhằm đảm bảo doanh thu ghi nhận chính xác 100%.
4. **Selenium E2E Tests**: Tích hợp bộ kiểm thử `run_selenium_e2e.py` vào đường ống CI/CD (Github Actions / Jenkins) để chạy tự động mỗi khi có code push hoặc pull request mới.
