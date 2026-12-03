# TÀI LIỆU THIẾT KẾ VÀ SƠ ĐỒ HỆ THỐNG SANG HOMESTAY
## CHUẨN HÓA THEO 6 PHÂN HỆ CHỨC NĂNG CỐT LÕI (UML & ERD)

Tài liệu này tổng hợp toàn bộ các sơ đồ phân tích và thiết kế hệ thống theo chuẩn UML 2.0 và CSDL quan hệ (ERD) cho nền tảng **SANG Homestay** (Đặt phòng homestay nghỉ dưỡng cao cấp tích hợp trợ lý ảo Google Gemini AI). Toàn bộ sơ đồ được chuẩn hóa đồng bộ 100% với **Biểu đồ phân rã chức năng (FHD)** gồm 6 phân hệ nghiệp vụ chính:

1. **Phân hệ 1**: Quản lý homestay và buồng phòng
2. **Phân hệ 2**: Quản lý người dùng, đăng ký/đăng nhập và phân quyền
3. **Phân hệ 3**: Đặt phòng và thanh toán trực tuyến
4. **Phân hệ 4**: Hội viên VIP và ưu đãi khuyến mãi
5. **Phân hệ 5**: Trợ lý ảo trí tuệ nhân tạo (AI) tư vấn thông minh
6. **Phân hệ 6**: Quản trị hệ thống và báo cáo thống kê

---

## 0. BIỂU ĐỒ PHÂN RÃ CHỨC NĂNG (FUNCTIONAL HIERARCHY DIAGRAM - FHD - HÌNH 3.1)

Sơ đồ phân rã chức năng (Hình 3.1) thể hiện cấu trúc phân cấp dạng cây dọc từ hệ thống trung tâm đến 6 phân hệ cấp 1 và 31 chức năng chi tiết cấp 2. Bố cục được thiết kế theo khổ dọc (Portrait), đồng bộ 100% với hình ảnh Hình 3.1 trong tài liệu đồ án tốt nghiệp.

### Cách 1 (Khuyên dùng): Dạng khối hộp trực giao chuẩn khổ dọc (Orthogonal Tree cho draw.io)
> **Ưu điểm**: Giống 100% với hình ảnh [hinh_3_1_so_do_phan_ra_chuc_nang_fhd.png](file:///e:/trong%20nh%C3%A0/DATN_homestay/docs/hinh_3_1_so_do_phan_ra_chuc_nang_fhd.png). Khi nhập vào draw.io (`Arrange` -> `Insert` -> `Advanced` -> `PlantUML...`), toàn bộ biểu đồ sẽ hiển thị dọc theo trang, các ô phân hệ xếp thẳng đứng thành một cột ở giữa, các chức năng con xếp dọc bên phải, đường kết nối vuông góc không có mũi tên.

```plantuml
@startuml
skinparam defaultFontName "Segoe UI"
skinparam linetype ortho
skinparam shadowing false
skinparam roundcorner 0
skinparam arrowColor #1E293B
skinparam arrowThickness 1.2
skinparam ArrowHead none
left to right direction

skinparam rectangle {
    BackgroundColor #FFFFFF
    BorderColor #1E293B
    BorderThickness 1.2
    FontColor #0F172A
    FontSize 12
}

rectangle "**HỆ THỐNG ĐẶT PHÒNG**\n**SANG HOMESTAY**" as ROOT #E2E8F0

rectangle "**Quản lý homestay & phòng**" as M1 #F8FAFC
rectangle "Xem danh sách homestay" as M1_1
rectangle "Xem chi tiết phòng & tiện nghi" as M1_2
rectangle "Tìm kiếm & lọc đa tiêu chí" as M1_3
rectangle "Tích hợp bản đồ vị trí" as M1_4
rectangle "Quản lý danh mục homestay" as M1_5
rectangle "Thêm sửa xóa phòng nghỉ" as M1_6

rectangle "**Quản lý người dùng**" as M2 #F8FAFC
rectangle "Đăng ký tài khoản" as M2_1
rectangle "Đăng nhập (Local & OAuth2)" as M2_2
rectangle "Đăng xuất hệ thống" as M2_3
rectangle "Xem thông tin cá nhân" as M2_4
rectangle "Cập nhật hồ sơ & avatar" as M2_5

rectangle "**Đặt phòng & thanh toán**" as M3 #F8FAFC
rectangle "Kiểm tra phòng trống tức thời" as M3_1
rectangle "Chọn ngày lưu trú check-in/out" as M3_2
rectangle "Áp dụng mã giảm giá voucher" as M3_3
rectangle "Thanh toán mô phỏng an toàn" as M3_4
rectangle "Xuất & in hóa đơn điện tử PDF" as M3_5

rectangle "**Hội viên VIP & ưu đãi**" as M4 #F8FAFC
rectangle "Tích lũy điểm & số lượt đặt phòng" as M4_1
rectangle "Tự động nâng hạng hội viên VIP" as M4_2
rectangle "Phân quyền voucher VIP đặc quyền" as M4_3
rectangle "Gửi email chúc mừng thăng hạng" as M4_4

rectangle "**Trợ lý ảo AI tư vấn**" as M5 #F8FAFC
rectangle "Trò chuyện trực tuyến 24/7" as M5_1
rectangle "Gợi ý homestay theo ngân sách" as M5_2
rectangle "Giải đáp chính sách nhận/hủy phòng" as M5_3
rectangle "Cơ chế dự phòng rule-based" as M5_4
rectangle "Lưu vết lịch sử đàm thoại" as M5_5

rectangle "**Quản trị hệ thống & báo cáo**" as M6 #F8FAFC
rectangle "Bảng điều khiển KPI (Doanh thu, ADR)" as M6_1
rectangle "Biểu đồ doanh thu ngày/tháng/năm" as M6_2
rectangle "Điều phối trạng thái đơn đặt phòng" as M6_3
rectangle "Ràng buộc check-in tương lai" as M6_4
rectangle "Xuất báo cáo thống kê Excel" as M6_5

' Kết nối từ gốc tới 6 phân hệ
ROOT --- M1
ROOT --- M2
ROOT --- M3
ROOT --- M4
ROOT --- M5
ROOT --- M6

' Phân hệ 1
M1 --- M1_1
M1 --- M1_2
M1 --- M1_3
M1 --- M1_4
M1 --- M1_5
M1 --- M1_6

' Phân hệ 2
M2 --- M2_1
M2 --- M2_2
M2 --- M2_3
M2 --- M2_4
M2 --- M2_5

' Phân hệ 3
M3 --- M3_1
M3 --- M3_2
M3 --- M3_3
M3 --- M3_4
M3 --- M3_5

' Phân hệ 4
M4 --- M4_1
M4 --- M4_2
M4 --- M4_3
M4 --- M4_4

' Phân hệ 5
M5 --- M5_1
M5 --- M5_2
M5 --- M5_3
M5 --- M5_4
M5 --- M5_5

' Phân hệ 6
M6 --- M6_1
M6 --- M6_2
M6 --- M6_3
M6 --- M6_4
M6 --- M6_5
@enduml
```

### Cách 2: Dạng sơ đồ tư duy phân cấp dọc (Mindmap Vertical Tree)
```plantuml
@startmindmap
skinparam defaultFontName "Segoe UI"
<style>
mindmapDiagram {
  node {
    Padding 8
    Margin 5
    RoundCorner 0
    LineColor #1E293B
    BorderThickness 1.2
    BackgroundColor #FFFFFF
    FontColor #0F172A
    FontSize 12
  }
  :depth(0) {
    BackgroundColor #1E3A8A
    FontColor #FFFFFF
    FontSize 14
    FontStyle bold
  }
  :depth(1) {
    BackgroundColor #F1F5F9
    FontColor #0F172A
    FontSize 13
    FontStyle bold
  }
}
</style>

* HỆ THỐNG ĐẶT PHÒNG\nSANG HOMESTAY
** Quản lý homestay & phòng
*** Xem danh sách homestay
*** Xem chi tiết phòng & tiện nghi
*** Tìm kiếm & lọc đa tiêu chí
*** Tích hợp bản đồ vị trí
*** Quản lý danh mục homestay
*** Thêm sửa xóa phòng nghỉ
** Quản lý người dùng
*** Đăng ký tài khoản
*** Đăng nhập (Local & OAuth2)
*** Đăng xuất hệ thống
*** Xem thông tin cá nhân
*** Cập nhật hồ sơ & avatar
** Đặt phòng & thanh toán
*** Kiểm tra phòng trống tức thời
*** Chọn ngày lưu trú check-in/out
*** Áp dụng mã giảm giá voucher
*** Thanh toán mô phỏng an toàn
*** Xuất & in hóa đơn điện tử PDF
** Hội viên VIP & ưu đãi
*** Tích lũy điểm & số lượt đặt phòng
*** Tự động nâng hạng hội viên VIP
*** Phân quyền voucher VIP đặc quyền
*** Gửi email chúc mừng thăng hạng
** Trợ lý ảo AI tư vấn
*** Trò chuyện trực tuyến 24/7
*** Gợi ý homestay theo ngân sách
*** Giải đáp chính sách nhận/hủy phòng
*** Cơ chế dự phòng rule-based
*** Lưu vết lịch sử đàm thoại
** Quản trị hệ thống & báo cáo
*** Bảng điều khiển KPI (Doanh thu, ADR)
*** Biểu đồ doanh thu ngày/tháng/năm
*** Điều phối trạng thái đơn đặt phòng
*** Ràng buộc check-in tương lai
*** Xuất báo cáo thống kê Excel
@endmindmap
```

---

## 1. SƠ ĐỒ USE CASE (USE CASE DIAGRAMS - PLANTUML CHO DRAW.IO)

> **Hướng dẫn sử dụng trong draw.io:**
> 1. Mở phần mềm hoặc trang web **draw.io** (app.diagrams.net).
> 2. Chọn menu trên thanh công cụ: **Arrange** (Sắp xếp) $\rightarrow$ **Insert** (Chèn) $\rightarrow$ **Advanced** (Nâng cao) $\rightarrow$ **PlantUML...**
> 3. Dán toàn bộ đoạn mã trong khối `@startuml ... @enduml
` tương ứng vào ô nhập liệu rồi nhấn **Insert**. Draw.io sẽ tự động dựng thành sơ đồ hình khối vector chuẩn để bạn tùy chỉnh màu sắc, bố cục và xuất ảnh chèn vào Word.

---

### 1.1. Sơ đồ Use Case tổng quát hệ thống (Hình 3.2)

> **Mô tả cấu trúc sơ đồ (Chuẩn hóa theo cấu trúc tham khảo):**
> Sơ đồ Use Case tổng quát chia tách rõ ràng 2 phân vùng tác nhân:
> - **Tác nhân Người dùng (Customer/Guest):** Liên kết trực tiếp tới các chức năng tra cứu thông tin cá nhân, xem homestay & buồng phòng, đặt phòng & thanh toán, tư vấn trợ lý AI và đăng ký tài khoản. Các chức năng yêu cầu danh tính đều ràng buộc quan hệ `<<include>>` tới Use Case **Đăng nhập**.
> - **Tác nhân Quản trị viên (Admin/Staff):** Liên kết trực tiếp tới các chức năng thống kê báo cáo doanh thu, quản lý người dùng, quản lý homestay & phòng, quản lý đơn đặt phòng. Toàn bộ các chức năng quản trị đều bắt buộc `<<include>>` tới **Xác thực đăng nhập**, sau đó dẫn xuất tới **Phân quyền người dùng** và **Kiểm soát quyền truy cập**.

```plantuml
@startuml
skinparam defaultFontName "Segoe UI"
skinparam shadowing false
skinparam monochrome false
left to right direction

skinparam actor {
    BackgroundColor #FFFFFF
    BorderColor #1E293B
    FontColor #0F172A
    FontSize 13
}

skinparam usecase {
    BackgroundColor #FFFFFF
    BorderColor #1E293B
    BorderThickness 1.2
    FontColor #0F172A
    FontSize 12
    ArrowColor #1E293B
}

actor "Người dùng" as User
actor "Admin" as Admin

rectangle "HỆ THỐNG ĐẶT PHÒNG SANG HOMESTAY" {
    rectangle "  " as R_User #line:transparent {
        usecase "Xem thông tin cá nhân" as UC_Profile
        usecase "Xem thông tin homestay & phòng" as UC_ViewRoom
        usecase "Đặt phòng & thanh toán" as UC_Booking
        usecase "Tư vấn cùng trợ lý AI" as UC_AIChat
        usecase "Đăng ký tài khoản" as UC_Register
        usecase "Đăng nhập" as UC_Login
    }

    rectangle " " as R_Admin #line:transparent {
        usecase "Thống kê & báo cáo" as UC_Report
        usecase "Quản lý người dùng" as UC_ManageUser
        usecase "Quản lý homestay & phòng" as UC_ManageRoom
        usecase "Quản lý đơn đặt phòng" as UC_ManageBooking
        
        usecase "Xác thực đăng nhập" as UC_AdminAuth
        usecase "Phân quyền người dùng" as UC_RBAC
        usecase "Kiểm soát quyền truy cập" as UC_AccessControl
    }
}

User -[hidden]d- Admin
R_User -[hidden]d- R_Admin

' ===== NHÓM CHỨC NĂNG NGƯỜI DÙNG =====
User --> UC_Profile
User --> UC_ViewRoom
User --> UC_Booking
User --> UC_AIChat
User --> UC_Register

UC_Profile ..> UC_Login : <include>
UC_ViewRoom ..> UC_Login : <include>
UC_Booking ..> UC_Login : <include>
UC_AIChat ..> UC_Login : <include>

' ===== NHÓM CHỨC NĂNG ADMIN =====
Admin --> UC_Report
Admin --> UC_ManageUser
Admin --> UC_ManageRoom
Admin --> UC_ManageBooking

UC_Report ..> UC_AdminAuth : <include>
UC_ManageUser ..> UC_AdminAuth : <include>
UC_ManageRoom ..> UC_AdminAuth : <include>
UC_ManageBooking ..> UC_AdminAuth : <include>

UC_AdminAuth ..> UC_RBAC
UC_RBAC ..> UC_AccessControl

@enduml
```

#### Bảng đặc tả Use Case tiêu biểu (Sơ đồ tổng quát)

**Bảng 3.1: Đặc tả Use Case Đặt phòng & thanh toán trực tuyến**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC-GEN-01: Đặt phòng & thanh toán trực tuyến** |
| **Tác nhân** | Người dùng (Khách hàng hội viên / Khách vãng lai đã đăng nhập) |
| **Kích hoạt** | Người dùng nhấn nút "Đặt ngay" hoặc "Tiến hành thanh toán" trên giao diện chi tiết phòng |
| **Mô tả** | Hệ thống cho phép người dùng chọn khoảng thời gian lưu trú, áp dụng mã voucher giảm giá, chọn phương thức thanh toán điện tử và hoàn tất tạo đơn đặt phòng |
| **Tiền điều kiện** | 1. Người dùng đã đăng nhập tài khoản vào hệ thống<br>2. Phòng nghỉ đang ở trạng thái còn trống (AVAILABLE) trong khoảng ngày chọn |
| **Hậu điều kiện** | Đơn đặt phòng (Booking) được tạo mới trong cơ sở dữ liệu với trạng thái PENDING hoặc CONFIRMED, hóa đơn điện tử PDF được phát hành, phòng được cập nhật lịch bận |
| **Luồng sự kiện chính** | 1. Người dùng chọn ngày Check-in, ngày Check-out và số lượng khách lưu trú.<br>2. Hệ thống kiểm tra tính khả dụng của buồng phòng trong khoảng thời gian đã chọn.<br>3. Người dùng nhập mã Voucher khuyến mãi (nếu có) và nhấn "Áp dụng".<br>4. Hệ thống tính toán tổng tiền, chiết khấu hội viên VIP và số tiền thực thu.<br>5. Người dùng chọn phương thức thanh toán trực tuyến (VNPay / VietQR) và nhấn "Xác nhận đặt phòng".<br>6. Hệ thống tạo liên kết thanh toán, người dùng hoàn tất giao dịch thanh toán mô phỏng.<br>7. Hệ thống ghi nhận thanh toán thành công, gửi email xác nhận kèm mã đơn và tạo file hóa đơn PDF. |
| **Ngoại lệ** | 1. Trùng lịch phòng: Hệ thống thông báo "Phòng đã có khách đặt trong khoảng thời gian này, vui lòng chọn ngày khác".<br>2. Voucher không hợp lệ hoặc hết hạn: Hệ thống hiển thị "Mã giảm giá không hợp lệ hoặc không đủ điều kiện áp dụng".<br>3. Thanh toán thất bại hoặc timeout: Hệ thống hủy giao dịch tạm thời và giữ nguyên trạng thái đơn chờ thanh toán. |
| **Quy tắc nghiệp vụ** | 1. Ngày Check-in phải lớn hơn hoặc bằng ngày hiện tại (`checkInDate >= LocalDate.now()`).<br>2. Ngày Check-out phải sau ngày Check-in tối thiểu 1 đêm (`checkOutDate > checkInDate`).<br>3. Khách hàng đạt hạng VIP mới được sử dụng các Voucher độc quyền VIP (`isVipOnly = true`). |
| **Độ ưu tiên** | **High (Cốt lõi)** |

<br>

**Bảng 3.2: Đặc tả Use Case Quản lý đơn đặt phòng (Admin / Staff)**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC-GEN-02: Quản lý & điều phối đơn đặt phòng** |
| **Tác nhân** | Quản trị viên (Admin), Nhân viên (Staff) |
| **Kích hoạt** | Quản trị viên truy cập mục "Quản lý đơn đặt" trong bảng điều khiển Admin |
| **Mô tả** | Hệ thống cung cấp công cụ tra cứu, tìm kiếm, lọc danh sách đơn đặt phòng và cập nhật trạng thái đơn (Xác nhận, Check-in, Hoàn thành, Hủy đơn) |
| **Tiền điều kiện** | Quản trị viên/Nhân viên đã đăng nhập và có quyền `ROLE_ADMIN` hoặc `ROLE_STAFF` |
| **Hậu điều kiện** | Trạng thái đơn đặt phòng được cập nhật, lịch sử log thay đổi được ghi nhận |
| **Luồng sự kiện chính** | 1. Quản trị viên vào danh sách đơn đặt phòng, chọn bộ lọc theo mã đơn, khách hàng hoặc trạng thái.<br>2. Hệ thống hiển thị bảng dữ liệu chi tiết kèm thông tin khách, ngày check-in/out, tổng tiền.<br>3. Quản trị viên chọn một đơn hàng cụ thể và chọn thao tác thay đổi trạng thái (ví dụ: Chuyển sang "Đã nhận phòng - CHECKED_IN").<br>4. Hệ thống kiểm tra ràng buộc nghiệp vụ hợp lệ.<br>5. Hệ thống lưu trạng thái mới vào cơ sở dữ liệu và hiển thị thông báo cập nhật thành công. |
| **Ngoại lệ** | Vi phạm ràng buộc ngày Check-in: Nếu nhân viên bấm "Check-in" trước ngày khách đến thực tế, hệ thống chặn lại và thông báo "Chưa đến ngày Check-in của đơn hàng, không thể xác nhận nhận phòng". |
| **Quy tắc nghiệp vụ** | 1. Không thể chuyển trạng thái đơn đã HỦY (CANCELLED) hoặc HOÀN THÀNH (COMPLETED) ngược lại trạng thái trước.<br>2. Chỉ Admin mới có quyền duyệt hoàn tiền khi hủy đơn đã thanh toán. |
| **Độ ưu tiên** | **High** |

---

### 1.2. Sơ đồ Use Case phân rã theo 6 module chức năng

#### Phân hệ 1: Quản lý homestay và buồng phòng (Hình 3.5)
```plantuml
@startuml
skinparam packageStyle rect
skinparam defaultFontName "Segoe UI"
left to right direction

title Use Case Phân hệ 1: Quản lý homestay và buồng phòng (Hình 3.5)

actor "Khách vãng lai" as Guest
actor "Khách hàng hội viên" as Customer
actor "Quản trị viên (Admin)" as Admin
actor "Nhân viên (Staff)" as Staff

rectangle "Phân hệ Quản lý homestay & buồng phòng" {
    usecase "Tìm kiếm homestay theo địa điểm & giá" as UC1_1
    usecase "Xem chi tiết phòng & tiện nghi đi kèm" as UC1_2
    usecase "Lọc phòng theo loại buồng (RoomType)" as UC1_3
    usecase "Xem ảnh 360 độ & thư viện ảnh phòng" as UC1_4
    usecase "Thêm mới cơ sở homestay" as UC1_5
    usecase "Chỉnh sửa thông tin homestay" as UC1_6
    usecase "Thêm mới buồng phòng vào homestay" as UC1_7
    usecase "Cập nhật giá phòng & số lượng khách" as UC1_8
    usecase "Tải lên thư viện hình ảnh buồng phòng" as UC1_9
    usecase "Khóa phòng bảo trì / Ngừng đón khách" as UC1_10
    usecase "Quản lý danh mục tiện ích (Amenities)" as UC1_11
}

Guest --> UC1_1
Guest --> UC1_2
Guest --> UC1_3
Guest --> UC1_4

Customer --> UC1_1
Customer --> UC1_2
Customer --> UC1_3
Customer --> UC1_4

Admin --> UC1_5
Admin --> UC1_6
Admin --> UC1_7
Admin --> UC1_8
Admin --> UC1_9
Admin --> UC1_10
Admin --> UC1_11

Staff --> UC1_8
Staff --> UC1_10

UC1_7 ..> UC1_9 : <<include>>
@enduml
```

##### Bảng đặc tả Use Case tiêu biểu (Phân hệ 1)

**Bảng 3.3: Đặc tả Use Case Tìm kiếm homestay theo địa điểm & giá**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC1.1: Tìm kiếm homestay theo địa điểm & giá** |
| **Tác nhân** | Khách vãng lai (Guest), Khách hàng hội viên (Customer) |
| **Kích hoạt** | Người dùng nhập thông tin tìm kiếm trên thanh tìm kiếm hoặc trang danh sách phòng |
| **Mô tả** | Hệ thống cho phép người dùng tra cứu danh sách homestay và buồng phòng theo thành phố, khoảng giá, số lượng khách và lọc theo tiện nghi |
| **Tiền điều kiện** | Người dùng truy cập vào website hệ thống |
| **Hậu điều kiện** | Danh sách các buồng phòng thỏa mãn tiêu chí tìm kiếm được hiển thị trực quan |
| **Luồng sự kiện chính** | 1. Người dùng chọn thành phố (Đà Lạt, Vũng Tàu, Nha Trang...), khoảng giá mong muốn và số lượng người.<br>2. Người dùng nhấn nút "Tìm kiếm" (Search).<br>3. Hệ thống truy vấn cơ sở dữ liệu lọc các phòng phù hợp và đang ở trạng thái AVAILABLE.<br>4. Hệ thống hiển thị kết quả bao gồm hình ảnh đại diện, giá tiền, địa chỉ và điểm đánh giá sao.<br>5. Người dùng có thể sắp xếp kết quả (giá tăng/giảm dần, đánh giá cao nhất). |
| **Ngoại lệ** | Không tìm thấy kết quả: Hệ thống hiển thị thông báo "Không tìm thấy phòng nghỉ phù hợp với yêu cầu của bạn, vui lòng điều chỉnh lại bộ lọc tìm kiếm". |
| **Quy tắc nghiệp vụ** | Khoảng giá tìm kiếm phải có giá tối thiểu nhỏ hơn hoặc bằng giá tối đa (`minPrice <= maxPrice`). |
| **Độ ưu tiên** | **High** |

<br>

**Bảng 3.4: Đặc tả Use Case Thêm mới buồng phòng vào homestay**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC1.7: Thêm mới buồng phòng vào homestay** |
| **Tác nhân** | Quản trị viên (Admin), Nhân viên quản lý (Staff) |
| **Kích hoạt** | Quản trị viên nhấn nút "Thêm phòng mới" tại trang Quản lý phòng của cơ sở |
| **Mô tả** | Hệ thống cho phép khai báo thông tin buồng phòng mới bao gồm tên phòng, loại phòng, giá thuê theo đêm, số lượng khách tối đa, danh sách tiện nghi và tải lên ảnh thực tế |
| **Tiền điều kiện** | Quản trị viên đã đăng nhập tài khoản có quyền `ROLE_ADMIN` hoặc `ROLE_STAFF` |
| **Hậu điều kiện** | Buồng phòng mới được lưu vào cơ sở dữ liệu và sẵn sàng hiển thị trên trang chủ |
| **Luồng sự kiện chính** | 1. Quản trị viên chọn homestay trực thuộc và nhập tên phòng, số phòng.<br>2. Chọn loại phòng (Single, Double, Family, VIP Suite) và nhập giá tiền mỗi đêm.<br>3. Nhập sức chứa tối đa và tích chọn các tiện ích đi kèm (Wifi, Điều hòa, Bếp, Ban công...).<br>4. Tải lên tập tin hình ảnh phòng (hỗ trợ nhiều ảnh cùng lúc).<br>5. Nhấn nút "Lưu buồng phòng".<br>6. Hệ thống kiểm tra dữ liệu, lưu trữ ảnh vào thư mục máy chủ và tạo bản ghi Room trong Database.<br>7. Hệ thống hiển thị thông báo "Thêm buồng phòng thành công". |
| **Ngoại lệ** | 1. Trùng tên hoặc số phòng trong cùng một homestay: Báo lỗi "Tên buồng phòng đã tồn tại trong cơ sở này".<br>2. Tập tin hình ảnh không đúng định dạng (.jpg, .png) hoặc vượt dung lượng cho phép (>5MB): Báo lỗi tệp không hợp lệ. |
| **Quy tắc nghiệp vụ** | 1. Giá phòng phải lớn hơn 0 đồng.<br>2. Sức chứa tối thiểu là 1 người. |
| **Độ ưu tiên** | **Medium** |

---

#### Phân hệ 2: Quản lý người dùng, đăng ký/đăng nhập và phân quyền (Hình 3.3 & 3.4)
```plantuml
@startuml
skinparam packageStyle rect
skinparam defaultFontName "Segoe UI"
left to right direction

title Use Case Phân hệ 2: Quản lý người dùng, đăng ký/đăng nhập và phân quyền (Hình 3.3 & 3.4)

actor "Khách vãng lai" as Guest
actor "Người dùng đã đăng nhập" as User
actor "Quản trị viên (Admin)" as Admin

rectangle "Phân hệ Người dùng & Phân quyền" {
    usecase "Đăng ký tài khoản mới" as UC2_1
    usecase "Đăng nhập Form Authentication" as UC2_2
    usecase "Đăng nhập nhanh qua Google OAuth2" as UC2_3
    usecase "Cập nhật thông tin cá nhân & ảnh đại diện" as UC2_4
    usecase "Đổi mật khẩu bảo mật" as UC2_5
    usecase "Khôi phục mật khẩu qua Email" as UC2_6
    usecase "Quản lý danh sách tài khoản người dùng" as UC2_7
    usecase "Khóa / Mở khóa tài khoản" as UC2_8
    usecase "Phân quyền vai trò (ROLE_USER, ROLE_ADMIN, ROLE_STAFF)" as UC2_9
}

Guest --> UC2_1
Guest --> UC2_2
Guest --> UC2_3
Guest --> UC2_6

User --> UC2_4
User --> UC2_5

Admin --> UC2_7
Admin --> UC2_8
Admin --> UC2_9

@enduml
```

##### Bảng đặc tả Use Case tiêu biểu (Phân hệ 2)

**Bảng 3.5: Đặc tả Use Case Đăng ký tài khoản người dùng**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC2.1: Đăng ký tài khoản mới** |
| **Tác nhân** | Khách vãng lai (Guest) |
| **Kích hoạt** | Người dùng nhấn liên kết "Đăng ký" trên thanh điều hướng hoặc form đăng nhập |
| **Mô tả** | Hệ thống cho phép khách vãng lai khởi tạo một tài khoản người dùng mới trên hệ thống với vai trò mặc định là `ROLE_USER` |
| **Tiền điều kiện** | Người dùng chưa đăng nhập hệ thống |
| **Hậu điều kiện** | Bản ghi User mới được lưu vào cơ sở dữ liệu với mật khẩu đã mã hóa BCrypt, tài khoản tự động đăng nhập hoặc chuyển hướng sang trang đăng nhập |
| **Luồng sự kiện chính** | 1. Người dùng điền các thông tin bắt buộc: Họ tên, Tên đăng nhập (Username), Email, Số điện thoại, Mật khẩu và Xác nhận mật khẩu.<br>2. Người dùng nhấn nút "Đăng ký tài khoản".<br>3. Hệ thống kiểm tra tính hợp lệ của định dạng Email, độ mạnh mật khẩu và sự tồn tại của Username/Email.<br>4. Hệ thống mã hóa mật khẩu bằng thuật toán BCrypt (`PasswordEncoder`).<br>5. Hệ thống lưu người dùng mới với vai trò `ROLE_USER`, gán hạng hội viên khởi tạo là `MEMBER` (0 điểm).<br>6. Hệ thống hiển thị thông báo "Đăng ký thành công" và chuyển hướng người dùng đến trang đăng nhập. |
| **Ngoại lệ** | 1. Tên đăng nhập hoặc Email đã tồn tại: Hệ thống hiển thị cảnh báo "Tên đăng nhập hoặc Email này đã được sử dụng".<br>2. Mật khẩu xác nhận không khớp: Hệ thống báo "Mật khẩu xác nhận không trùng khớp".<br>3. Email sai định dạng: Báo lỗi "Vui lòng nhập địa chỉ Email hợp lệ". |
| **Quy tắc nghiệp vụ** | 1. Tên đăng nhập tối thiểu 4 ký tự, không chứa ký tự đặc biệt.<br>2. Mật khẩu tối thiểu 8 ký tự, bao gồm ít nhất chữ cái và chữ số.<br>3. Email phải là duy nhất trong toàn hệ thống. |
| **Độ ưu tiên** | **High** |

<br>

**Bảng 3.6: Đặc tả Use Case Đổi mật khẩu tài khoản**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC2.5: Đổi mật khẩu bảo mật** |
| **Tác nhân** | Người dùng (User / Customer / Admin / Staff) |
| **Kích hoạt** | Người dùng chọn chức năng "Đổi mật khẩu" trong phần Cài đặt tài khoản cá nhân |
| **Mô tả** | Hệ thống cho phép người dùng thay đổi mật khẩu đăng nhập hiện tại sang một mật khẩu mới an toàn hơn |
| **Tiền điều kiện** | 1. Người dùng đã đăng nhập thành công vào hệ thống<br>2. Người dùng biết mật khẩu đăng nhập hiện tại |
| **Hậu điều kiện** | Mật khẩu mới được mã hóa BCrypt và cập nhật thay thế mật khẩu cũ trong cơ sở dữ liệu |
| **Luồng sự kiện chính** | 1. Người dùng nhập Mật khẩu cũ (hiện tại).<br>2. Người dùng nhập Mật khẩu mới.<br>3. Người dùng nhập lại Xác nhận mật khẩu mới.<br>4. Người dùng nhấn nút "Cập nhật mật khẩu".<br>5. Hệ thống kiểm tra mật khẩu cũ có khớp với mã băm trong Database không.<br>6. Hệ thống kiểm tra mật khẩu mới có thỏa mãn chính sách độ mạnh bảo mật không.<br>7. Hệ thống băm mật khẩu mới bằng BCrypt và lưu vào Database.<br>8. Hệ thống gửi email thông báo bảo mật và hiển thị thông báo đổi mật khẩu thành công. |
| **Ngoại lệ** | 1. Sai mật khẩu cũ: Hệ thống báo lỗi "Mật khẩu cũ không chính xác".<br>2. Mật khẩu mới không đủ mạnh: Hệ thống cảnh báo "Mật khẩu mới phải có tối thiểu 8 ký tự, chứa cả chữ cái và số".<br>3. Mật khẩu xác nhận không khớp: Báo lỗi "Xác nhận mật khẩu mới không trùng khớp". |
| **Quy tắc nghiệp vụ** | 1. Mật khẩu mới không được trùng hoàn toàn với mật khẩu cũ.<br>2. Sau khi đổi mật khẩu, hệ thống xóa phiên đăng nhập cũ và yêu cầu người dùng đăng nhập lại. |
| **Độ ưu tiên** | **Medium** |

---

#### Phân hệ 3: Đặt phòng và thanh toán trực tuyến (Hình 3.6)
```plantuml
@startuml
skinparam packageStyle rect
skinparam defaultFontName "Segoe UI"
left to right direction

title Use Case Phân hệ 3: Đặt phòng và thanh toán trực tuyến (Hình 3.6)

actor "Khách hàng hội viên" as Customer
actor "Nhân viên lễ tân / Admin" as Staff
actor "Cổng thanh toán điện tử\n(VNPay/VietQR)" as PaymentGateway <<System>>

rectangle "Phân hệ Đặt phòng & Thanh toán" {
    usecase "Kiểm tra lịch phòng trống thời gian thực" as UC3_1
    usecase "Chọn ngày Check-in/Check-out & đặt phòng" as UC3_2
    usecase "Nhập thông tin người lưu trú" as UC3_3
    usecase "Thanh toán trực tuyến VNPay / VietQR" as UC3_4
    usecase "Tải hóa đơn điện tử định dạng PDF" as UC3_5
    usecase "Gửi yêu cầu hủy phòng & nhận tiền hoàn" as UC3_6
    usecase "Duyệt đơn đặt & xác nhận Check-in/Check-out" as UC3_7
    usecase "Chuyển đổi trạng thái đơn (CONFIRMED/CANCELLED)" as UC3_8
}

Customer --> UC3_1
Customer --> UC3_2
Customer --> UC3_3
Customer --> UC3_4
Customer --> UC3_5
Customer --> UC3_6

Staff --> UC3_7
Staff --> UC3_8

UC3_2 ..> UC3_1 : <<include>>
UC3_2 ..> UC3_3 : <<include>>
UC3_2 ..> UC3_4 : <<include>>
UC3_4 ..> PaymentGateway : <<interacts>>
UC3_5 <.. UC3_6 : <<extend>>
@enduml
```

##### Bảng đặc tả Use Case tiêu biểu (Phân hệ 3)

**Bảng 3.7: Đặc tả Use Case Đặt phòng homestay trực tuyến & áp dụng voucher**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC3.2: Đặt phòng trực tuyến & áp dụng voucher** |
| **Tác nhân** | Khách hàng hội viên (Customer) |
| **Kích hoạt** | Khách hàng nhấn nút "Đặt phòng ngay" trên trang chi tiết buồng phòng |
| **Mô tả** | Hệ thống ghi nhận nhu cầu lưu trú, kiểm tra lịch trống, áp dụng chiết khấu voucher và tạo đơn đặt phòng ở trạng thái chờ thanh toán |
| **Tiền điều kiện** | 1. Khách hàng đã đăng nhập tài khoản<br>2. Phòng được chọn còn trống trong toàn bộ khoảng thời gian lưu trú |
| **Hậu điều kiện** | Đơn đặt phòng mới được tạo với mã đơn duy nhất (Booking Code) và lưu trữ trong hệ thống |
| **Luồng sự kiện chính** | 1. Khách hàng chọn ngày nhận phòng (Check-in) và ngày trả phòng (Check-out).<br>2. Hệ thống kiểm tra trùng lịch và tính số đêm lưu trú cùng đơn giá tổng cộng.<br>3. Khách hàng nhập thông tin liên hệ (Họ tên, SĐT, ghi chú đặc biệt nếu có).<br>4. Khách hàng nhập mã Voucher khuyến mãi và nhấn "Áp dụng".<br>5. Hệ thống kiểm tra điều kiện áp dụng voucher (giá trị đơn tối thiểu, hạn sử dụng, cờ VIP).<br>6. Hệ thống khấu trừ số tiền giảm giá và cập nhật tổng tiền thực trả.<br>7. Khách hàng nhấn "Tiếp tục thanh toán" để chuyển sang bước chọn cổng thanh toán. |
| **Ngoại lệ** | 1. Phòng bị người khác đặt trước trong lúc thao tác: Hệ thống cảnh báo "Rất tiếc, phòng vừa được đặt bởi khách hàng khác. Vui lòng chọn buồng phòng khác".<br>2. Mã Voucher không đủ điều kiện: Báo lỗi "Đơn hàng chưa đạt giá trị tối thiểu để áp dụng mã giảm giá này". |
| **Quy tắc nghiệp vụ** | 1. Mỗi đơn đặt chỉ được áp dụng tối đa 01 mã Voucher khuyến mãi.<br>2. Khách hàng hạng VIP được tự động cộng dồn chiết khấu quyền lợi hội viên. |
| **Độ ưu tiên** | **High (Cốt lõi)** |

<br>

**Bảng 3.8: Đặc tả Use Case Thanh toán trực tuyến VNPay / VietQR**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC3.4: Thanh toán trực tuyến VNPay / VietQR** |
| **Tác nhân** | Khách hàng hội viên (Customer), Cổng thanh toán điện tử (PaymentGateway) |
| **Kích hoạt** | Khách hàng chọn phương thức thanh toán và nhấn "Thanh toán đơn phòng" |
| **Mô tả** | Hệ thống kết nối với cổng thanh toán điện tử mô phỏng VNPay/VietQR để xử lý giao dịch tài chính an toàn và xác nhận thanh toán |
| **Tiền điều kiện** | Đơn đặt phòng đã được tạo thành công ở trạng thái chờ thanh toán (PENDING) |
| **Hậu điều kiện** | Bản ghi Payment được ghi nhận, trạng thái đơn đặt phòng chuyển thành `CONFIRMED`, phòng chuyển sang trạng thái đã đặt (BOOKED), hóa đơn PDF tự động sinh |
| **Luồng sự kiện chính** | 1. Khách hàng chọn phương thức (VNPay QR, Thẻ ATM nội địa hoặc Quét mã VietQR).<br>2. Hệ thống tạo mã giao dịch thanh toán và hiển thị giao diện cổng thanh toán kèm mã QR động.<br>3. Khách hàng thực hiện quét mã hoặc xác nhận thanh toán trên ứng dụng ngân hàng.<br>4. Cổng thanh toán trả về phản hồi IPN (Instant Payment Notification) thành công.<br>5. Hệ thống cập nhật trạng thái đơn thành "Đã xác nhận - CONFIRMED".<br>6. Hệ thống tạo hóa đơn điện tử định dạng PDF và hiển thị màn hình thanh toán thành công. |
| **Ngoại lệ** | 1. Quá thời gian thanh toán (Timeout 15 phút): Hệ thống tự động hủy giữ phòng và báo "Giao dịch hết hạn thanh toán".<br>2. Tài khoản không đủ số dư hoặc người dùng bấm hủy: Báo "Giao dịch không thành công, vui lòng thử lại". |
| **Quy tắc nghiệp vụ** | Giao dịch phải được mã hóa chữ ký số checksum để chống giả mạo số tiền thanh toán. |
| **Độ ưu tiên** | **High** |

---

#### Phân hệ 4: Hội viên VIP và ưu đãi khuyến mãi
```plantuml
@startuml
skinparam packageStyle rect
skinparam defaultFontName "Segoe UI"
left to right direction

title Use Case Phân hệ 4: Hội viên VIP và ưu đãi khuyến mãi

actor "Khách hàng hội viên" as Customer
actor "Quản trị viên (Admin)" as Admin

rectangle "Phân hệ Hội viên VIP & Ưu đãi" {
    usecase "Xem hạng thành viên & điểm tích lũy" as UC4_1
    usecase "Tự động nâng hạng (Silver, Gold, Diamond)" as UC4_2
    usecase "Áp dụng chiết khấu đặc quyền VIP khi thanh toán" as UC4_3
    usecase "Nhập mã Voucher khuyến mãi" as UC4_4
    usecase "Gửi nhận xét & đánh giá sao kèm ảnh" as UC4_5
    usecase "Tạo mới mã Voucher & thiết lập điều kiện áp dụng" as UC4_6
    usecase "Cấu hình hạn mức chi tiêu xét hạng VIP" as UC4_7
    usecase "Kiểm duyệt & phản hồi nhận xét của khách" as UC4_8
}

Customer --> UC4_1
Customer --> UC4_3
Customer --> UC4_4
Customer --> UC4_5

Admin --> UC4_6
Admin --> UC4_7
Admin --> UC4_8

UC4_1 <.. UC4_2 : <<extend>>
@enduml
```

##### Bảng đặc tả Use Case tiêu biểu (Phân hệ 4)

**Bảng 3.9: Đặc tả Use Case Tự động tích lũy và nâng hạng hội viên VIP**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC4.2: Tự động tích lũy và nâng hạng hội viên VIP** |
| **Tác nhân** | Khách hàng hội viên (Customer), Hệ thống tự động (System Scheduler) |
| **Kích hoạt** | Đơn đặt phòng của khách hàng hoàn tất thủ tục Check-out (Trạng thái chuyển thành `COMPLETED`) |
| **Mô tả** | Hệ thống tự động cập nhật tổng chi tiêu tích lũy, số lượt đặt phòng thành công của khách hàng và tự động nâng hạng VIP (Silver, Gold, Diamond) khi đạt mốc quy định |
| **Tiền điều kiện** | Khách hàng sở hữu tài khoản thành viên và có ít nhất 01 đơn đặt phòng hoàn tất thành công |
| **Hậu điều kiện** | Điểm tích lũy và hạng hội viên mới của khách hàng được cập nhật trong cơ sở dữ liệu, email chúc mừng thăng hạng được tự động gửi |
| **Luồng sự kiện chính** | 1. Hệ thống tiếp nhận sự kiện đơn phòng hoàn tất lưu trú (`COMPLETED`).<br>2. Hệ thống cộng giá trị thực thu của đơn phòng vào trường tổng chi tiêu (`totalSpent`) và tăng số lượt hoàn tất (`completedBookings`).<br>3. Hệ thống đối chiếu các mốc định mức: Bạc (Silver), Vàng (Gold), Kim Cương (Diamond).<br>4. Nếu khách hàng đủ điều kiện vượt ngưỡng hạng cao hơn, hệ thống cập nhật trường `vipTier` mới.<br>5. Hệ thống kích hoạt dịch vụ Email gửi thư chúc mừng thăng hạng kèm mã voucher đặc quyền của hạng mới.<br>6. Khách hàng đăng nhập vào hệ thống sẽ thấy huy hiệu (Badge) VIP mới trên giao diện cá nhân. |
| **Ngoại lệ** | Lỗi kết nối dịch vụ gửi Email (SMTP Timeout): Hệ thống ghi nhật ký lỗi (Error Log) nhưng vẫn đảm bảo giao dịch nâng hạng trong Database thành công trọn vẹn (Transaction safe). |
| **Quy tắc nghiệp vụ** | 1. Hạng hội viên chỉ nâng dần theo thành tích tích lũy, không tự động hạ hạng trong kỳ.<br>2. Mốc thăng hạng: Silver (tối thiểu 3.000.000 VNĐ hoặc 3 đơn), Gold (tối thiểu 7.000.000 VNĐ hoặc 7 đơn), Diamond (tối thiểu 15.000.000 VNĐ hoặc 15 đơn). |
| **Độ ưu tiên** | **Medium** |

<br>

**Bảng 3.10: Đặc tả Use Case Đánh giá & nhận xét phòng lưu trú**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC4.5: Gửi nhận xét & đánh giá sao kèm ảnh** |
| **Tác nhân** | Khách hàng hội viên (Customer) |
| **Kích hoạt** | Khách hàng nhấn nút "Viết đánh giá" tại đơn đặt phòng đã hoàn tất trong Lịch sử đặt phòng |
| **Mô tả** | Hệ thống cho phép khách hàng chấm điểm chất lượng phòng (từ 1 đến 5 sao), viết phản hồi trải nghiệm thực tế và đăng tải hình ảnh không gian lưu trú |
| **Tiền điều kiện** | Khách hàng đã hoàn thành kỳ lưu trú tương ứng với đơn phòng đó |
| **Hậu điều kiện** | Đánh giá mới được lưu trữ, điểm đánh giá trung bình của homestay được tính toán lại |
| **Luồng sự kiện chính** | 1. Khách hàng chọn số sao đánh giá (1-5 sao).<br>2. Nhập nội dung cảm nhận chi tiết về buồng phòng, thái độ phục vụ và mức độ hài lòng.<br>3. Tải lên từ 1 đến 3 ảnh chụp thực tế (tùy chọn).<br>4. Nhấn nút "Gửi đánh giá".<br>5. Hệ thống kiểm tra nội dung và tệp đính kèm hợp lệ.<br>6. Hệ thống lưu bản ghi Review và tự động tính toán lại điểm rating trung bình của buồng phòng.<br>7. Hệ thống hiển thị thông báo "Cảm ơn bạn đã gửi đánh giá trải nghiệm!". |
| **Ngoại lệ** | Khách hàng chưa lưu trú: Nếu cố tình gửi đánh giá cho đơn phòng chưa Check-out hoặc đã bị hủy, hệ thống từ chối và báo "Bạn chỉ có thể đánh giá phòng sau khi đã hoàn thành kỳ lưu trú". |
| **Quy tắc nghiệp vụ** | Mỗi đơn đặt phòng hoàn tất chỉ được gửi đánh giá tối đa 01 lần duy nhất. |
| **Độ ưu tiên** | **Low** |

---

#### Phân hệ 5: Trợ lý ảo AI tư vấn thông minh (Hình 3.7)
```plantuml
@startuml
skinparam packageStyle rect
skinparam defaultFontName "Segoe UI"
left to right direction

title Use Case Phân hệ 5: Trợ lý ảo AI tư vấn thông minh (Hình 3.7)

actor "Khách hàng / Khách vãng lai" as Customer
actor "Quản trị viên (Admin)" as Admin
actor "Google Gemini AI API" as GeminiAI <<System>>

rectangle "Phân hệ Trợ lý ảo AI tư vấn thông minh" {
    usecase "Gửi câu hỏi tư vấn lịch trình & điểm đến" as UC5_1
    usecase "Nhận gợi ý buồng phòng phù hợp ngân sách" as UC5_2
    usecase "Xem lịch sử trò chuyện cùng trợ lý ảo" as UC5_3
    usecase "Kích hoạt cơ chế Fallback khi API mất kết nối" as UC5_4
    usecase "Tùy chỉnh System Prompt & tham số AI" as UC5_5
    usecase "Theo dõi nhật ký truy vấn AI (AI Analytics)" as UC5_6
}

Customer --> UC5_1
Customer --> UC5_2
Customer --> UC5_3

Admin --> UC5_5
Admin --> UC5_6

UC5_1 ..> GeminiAI : <<interacts>>
UC5_1 ..> UC5_3 : <<include>>
UC5_1 <.. UC5_4 : <<extend>>
@enduml
```

##### Bảng đặc tả Use Case tiêu biểu (Phân hệ 5)

**Bảng 3.11: Đặc tả Use Case Trò chuyện & nhận gợi ý phòng từ AI Gemini**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC5.1: Gửi câu hỏi tư vấn & nhận gợi ý phòng từ AI Gemini** |
| **Tác nhân** | Khách hàng (Customer), Khách vãng lai (Guest), Google Gemini AI API |
| **Kích hoạt** | Người dùng mở cửa sổ chat AI tại góc dưới màn hình và gửi câu hỏi tư vấn |
| **Mô tả** | Trợ lý ảo sử dụng mô hình ngôn ngữ lớn Google Gemini để phân tích nhu cầu du lịch của khách, gợi ý homestay phù hợp ngân sách và giải đáp chính sách hệ thống tức thời |
| **Tiền điều kiện** | Người dùng truy cập hệ thống và có kết nối mạng Internet |
| **Hậu điều kiện** | Phản hồi của AI được hiển thị trong khung chat, toàn bộ lịch sử hội thoại được lưu vào bảng `chat_history` |
| **Luồng sự kiện chính** | 1. Người dùng nhập câu hỏi (ví dụ: "Tìm giúp tôi phòng homestay ở Đà Lạt cho 4 người giá dưới 1 triệu/đêm").<br>2. Giao diện gửi yêu cầu AJAX POST tới controller `/api/chat`.<br>3. Hệ thống nạp System Prompt đã cấu hình (bổ sung thông tin danh mục phòng hiện có) và gửi tới Gemini REST API.<br>4. Mô hình Gemini sinh câu trả lời tư vấn chi tiết, tự động kèm liên kết dẫn đến trang đặt phòng.<br>5. Hệ thống lưu nội dung hội thoại vào bảng `chat_history` (phân loại theo Session ID hoặc User ID).<br>6. Giao diện render tin nhắn phản hồi của AI với hiệu ứng gõ chữ mượt mà. |
| **Ngoại lệ** | Mất kết nối API hoặc Timeout (>5 giây): Hệ thống tự động kích hoạt cơ chế Fallback (Rule-based), trích xuất câu trả lời chuẩn bị sẵn và hiển thị hotline hỗ trợ khẩn cấp. |
| **Quy tắc nghiệp vụ** | 1. Giới hạn tối đa 500 ký tự cho mỗi tin nhắn người dùng để tránh lạm dụng token.<br>2. Trợ lý ảo không đưa ra thông tin giả mạo về giá phòng ngoài cơ sở dữ liệu. |
| **Độ ưu tiên** | **High** |

<br>

**Bảng 3.12: Đặc tả Use Case Tùy chỉnh System Prompt & tham số AI (Admin)**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC5.5: Tùy chỉnh System Prompt & tham số AI** |
| **Tác nhân** | Quản trị viên (Admin) |
| **Kích hoạt** | Quản trị viên truy cập mục "Cấu hình AI" trong bảng điều khiển Quản trị |
| **Mô tả** | Hệ thống cho phép quản trị viên tinh chỉnh câu lệnh định hướng nhân cách (System Prompt), nhiệt độ sinh từ (Temperature), số token tối đa cho mô hình Gemini |
| **Tiền điều kiện** | Quản trị viên đã đăng nhập tài khoản có quyền `ROLE_ADMIN` |
| **Hậu điều kiện** | Cấu hình AI mới được lưu vào bảng `ai_prompts` và áp dụng ngay lập tức cho các phiên chat tiếp theo mà không cần khởi động lại máy chủ |
| **Luồng sự kiện chính** | 1. Quản trị viên mở trang Cấu hình AI Prompt.<br>2. Hệ thống hiển thị Prompt hiện tại đang được kích hoạt (Is Active = true).<br>3. Quản trị viên chỉnh sửa nội dung chỉ dẫn nghiệp vụ (cách xưng hô, chính sách ưu đãi mùa lễ hội...).<br>4. Nhấn nút "Lưu cấu hình Prompt".<br>5. Hệ thống kiểm tra cú pháp và tính hợp lệ.<br>6. Hệ thống cập nhật bản ghi trong cơ sở dữ liệu và làm mới bộ nhớ đệm (Cache).<br>7. Hệ thống thông báo "Cập nhật chỉ dẫn AI thành công". |
| **Ngoại lệ** | Nội dung Prompt để trống: Hệ thống báo lỗi "System Prompt không được để trống". |
| **Quy tắc nghiệp vụ** | Tại một thời điểm chỉ có duy nhất 01 bản ghi System Prompt được đặt cờ `is_active = true`. |
| **Độ ưu tiên** | **Medium** |

---

#### Phân hệ 6: Quản trị hệ thống và báo cáo thống kê (Hình 3.8)
```plantuml
@startuml
skinparam packageStyle rect
skinparam defaultFontName "Segoe UI"
left to right direction

title Use Case Phân hệ 6: Quản trị hệ thống và báo cáo thống kê (Hình 3.8)

actor "Quản trị viên (Admin)" as Admin
actor "Nhân viên lễ tân (Staff)" as Staff

rectangle "Phân hệ Quản trị & Báo cáo" {
    usecase "Xem Dashboard tổng quan (Doanh thu, ADR, Lấp phòng)" as UC6_1
    usecase "Lọc doanh thu theo ngày, tháng, năm" as UC6_2
    usecase "Xem biểu đồ xu hướng doanh thu Chart.js" as UC6_3
    usecase "Xuất file báo cáo tài chính Excel (Apache POI)" as UC6_4
    usecase "Xuất văn bản báo cáo doanh thu PDF (OpenPDF)" as UC6_5
    usecase "Quản lý danh mục tiện ích, thành phố & ảnh banner" as UC6_6
    usecase "Theo dõi nhật ký truy cập & hoạt động hệ thống" as UC6_7
}

Admin --> UC6_1
Admin --> UC6_2
Admin --> UC6_3
Admin --> UC6_4
Admin --> UC6_5
Admin --> UC6_6
Admin --> UC6_7

Staff --> UC6_1
Staff --> UC6_2
Staff --> UC6_3
Staff --> UC6_4

UC6_1 ..> UC6_3 : <<include>>
UC6_2 <.. UC6_4 : <<extend>>
UC6_2 <.. UC6_5 : <<extend>>
@enduml
```

##### Bảng đặc tả Use Case tiêu biểu (Phân hệ 6)

**Bảng 3.13: Đặc tả Use Case Xem Dashboard tổng quan chỉ số KPI**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC6.1: Xem Dashboard tổng quan chỉ số KPI** |
| **Tác nhân** | Quản trị viên (Admin), Nhân viên (Staff) |
| **Kích hoạt** | Người dùng có thẩm quyền truy cập vào đường dẫn `/admin/dashboard` |
| **Mô tả** | Hệ thống thống kê và trực quan hóa các chỉ số hiệu suất kinh doanh cốt lõi (Tổng doanh thu, Giá phòng trung bình ngày ADR, Tỷ lệ lấp đầy phòng, Số phòng trống hôm nay) kèm biểu đồ biến động doanh thu |
| **Tiền điều kiện** | Người dùng đã xác thực thành công và sở hữu vai trò `ROLE_ADMIN` hoặc `ROLE_STAFF` |
| **Hậu điều kiện** | Dữ liệu thống kê mới nhất được truy vấn, tính toán và render trực quan lên giao diện Dashboard |
| **Luồng sự kiện chính** | 1. Quản trị viên đăng nhập và truy cập trang Tổng quan quản trị.<br>2. Hệ thống thực thi các câu lệnh truy vấn tổng hợp (Aggregation Queries) từ bảng `bookings` và `rooms`.<br>3. Hệ thống tính toán các chỉ số: Doanh thu thực tế, Doanh thu dự kiến, ADR, Room Occupancy Rate.<br>4. Hệ thống tải dữ liệu doanh thu 7 ngày gần nhất và khởi tạo biểu đồ dạng đường / cột với thư viện Chart.js.<br>5. Hiển thị danh sách khách dự kiến Check-in / Check-out trong ngày hôm nay. |
| **Ngoại lệ** | Cơ sở dữ liệu chưa có đơn hàng nào: Hệ thống gán giá trị mặc định là 0 VNĐ và hiển thị thông báo "Chưa có dữ liệu giao dịch trong kỳ này". |
| **Quy tắc nghiệp vụ** | 1. Nhân viên (Staff) chỉ được xem số liệu thống kê tại cơ sở homestay được phân công phụ trách.<br>2. Doanh thu thực thu chỉ tính trên các đơn có trạng thái `CONFIRMED`, `CHECKED_IN` hoặc `COMPLETED`. |
| **Độ ưu tiên** | **High** |

<br>

**Bảng 3.14: Đặc tả Use Case Xuất báo cáo tài chính định dạng Excel**

| Trường | Mô tả |
| :--- | :--- |
| **ID: UC Name** | **UC6.4: Xuất báo cáo tài chính định dạng Excel** |
| **Tác nhân** | Quản trị viên (Admin), Nhân viên (Staff) |
| **Kích hoạt** | Người dùng chọn khoảng thời gian và nhấn nút "Xuất Excel" trên trang Báo cáo |
| **Mô tả** | Hệ thống sử dụng thư viện Apache POI để kết xuất toàn bộ dữ liệu đơn phòng, doanh thu, thông tin khách hàng và trạng thái thanh toán ra tệp bảng tính `.xlsx` chuẩn định dạng |
| **Tiền điều kiện** | Người dùng đã đăng nhập tài khoản có thẩm quyền quản trị |
| **Hậu điều kiện** | Tệp Excel (`Bao_Cao_Doanh_Thu_Homestay.xlsx`) được tạo động trong bộ nhớ và tải xuống máy trạm của người dùng |
| **Luồng sự kiện chính** | 1. Quản trị viên chọn mốc thời gian báo cáo (Theo ngày, theo tháng, hoặc khoảng từ ngày - đến ngày).<br>2. Quản trị viên nhấn nút "Xuất báo cáo Excel".<br>3. Hệ thống gọi phương thức `ExcelExportService.exportBookingsToExcel()`.<br>4. Hệ thống truy vấn danh sách đơn phòng thỏa mãn điều kiện thời gian.<br>5. Apache POI tạo Workbook, định dạng tiêu đề, style ô tính (in đậm, màu nền, định dạng tiền tệ VNĐ, căn lề).<br>6. Hệ thống đổ dữ liệu từng dòng và tính dòng tổng cộng (SUM) ở cuối bảng.<br>7. Hệ thống thiết lập Header HTTP `Content-Disposition: attachment; filename=...` và truyền luồng Byte xuống trình duyệt. |
| **Ngoại lệ** | Không có dữ liệu trong kỳ chọn: Hệ thống vẫn xuất tệp Excel với tiêu đề cột và dòng thông báo "Không có dữ liệu phát sinh trong giai đoạn này". |
| **Quy tắc nghiệp vụ** | Chỉ người dùng có vai trò `ROLE_ADMIN` mới có quyền xuất đầy đủ thông tin doanh thu toàn hệ thống. |
| **Độ ưu tiên** | **Medium** |

---

## 2. SƠ ĐỒ HOẠT ĐỘNG (ACTIVITY DIAGRAMS - PLANTUML CHO DRAW.IO)

### 2.1. Sơ đồ hoạt động chức năng Đăng ký, đăng nhập và phân quyền (Hình 3.20)

#### 2.1.1. Sơ đồ hoạt động chức năng Đăng ký tài khoản (Hình 3.20a)
```plantuml
@startuml
<style>
activityDiagram {
  swimlane {
    LineThickness 3.0
    LineColor #000000
    FontSize 30
    FontStyle bold
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam defaultFontColor #000000
skinparam shadowing false
skinparam roundcorner 6

skinparam titleFontSize 34
skinparam titleFontStyle bold

skinparam ActivityBorderColor #000000
skinparam ActivityBackgroundColor #FFFFFF
skinparam ActivityBorderThickness 3.0
skinparam ActivityFontSize 30
skinparam ActivityFontStyle bold

skinparam ActivityDiamondBorderColor #000000
skinparam ActivityDiamondBackgroundColor #FFFFFF
skinparam ActivityDiamondBorderThickness 3.0
skinparam ActivityDiamondFontSize 30
skinparam ActivityDiamondFontStyle bold

skinparam ArrowColor #000000
skinparam ArrowFontColor #000000
skinparam ArrowFontSize 28
skinparam ArrowFontStyle bold
skinparam ArrowThickness 3.0

skinparam ActivityStartColor #000000
skinparam ActivityEndColor #000000
skinparam ActivityStopColor #000000

skinparam swimlane {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

skinparam partition {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

title Sơ đồ hoạt động: Quy trình Đăng ký tài khoản người dùng (Hình 3.20a)

|Người dùng (User)|
start
-> \n;
:Yêu cầu đăng ký tài khoản mới;

|Hệ thống (Server)|
-> \n;
:Xem xét yêu cầu;
-> \n;
:Phản hồi form đăng ký thông tin;

|Người dùng (User)|
-> \n;
:Nhập thông tin tài khoản theo yêu cầu\n(Họ tên, email, tên đăng nhập, mật khẩu);
-> \n;
:Gửi yêu cầu đăng ký;

|Hệ thống (Server)|
-> \n;
:Tiếp nhận và kiểm tra tính hợp lệ dữ liệu\n(Định dạng email, độ dài mật khẩu, trùng lặp);

-> \n;
if (Thông tin đăng\nký hợp lệ?) then (Không thỏa mãn)
  |Người dùng (User)|
  :Hiển thị thông báo lỗi nhập liệu;
  stop
else (Thỏa mãn)
  |Hệ thống (Server)|
  :Xác nhận thông tin người dùng;
  -> \n;
  :Mã hóa mật khẩu bằng BCrypt;
  -> \n;
  :Lưu thông tin người dùng mới vào CSDL;
  -> \n;
  :Tạo hạng hội viên STANDARD (0 điểm);
  -> \n;
  :Gửi email kích hoạt / thông báo thành công;

  |Người dùng (User)|
  -> \n;
  :Nhận thông báo đăng ký thành công;
  -> \n;
  :Chuyển hướng tới trang Đăng nhập;
  stop
endif
@enduml
```

#### 2.1.2. Sơ đồ hoạt động chức năng Đăng nhập và phân quyền (Hình 3.20b)
```plantuml
@startuml
<style>
activityDiagram {
  swimlane {
    LineThickness 3.0
    LineColor #000000
    FontSize 30
    FontStyle bold
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam defaultFontColor #000000
skinparam shadowing false
skinparam roundcorner 6

skinparam titleFontSize 34
skinparam titleFontStyle bold

skinparam ActivityBorderColor #000000
skinparam ActivityBackgroundColor #FFFFFF
skinparam ActivityBorderThickness 3.0
skinparam ActivityFontSize 30
skinparam ActivityFontStyle bold

skinparam ActivityDiamondBorderColor #000000
skinparam ActivityDiamondBackgroundColor #FFFFFF
skinparam ActivityDiamondBorderThickness 3.0
skinparam ActivityDiamondFontSize 30
skinparam ActivityDiamondFontStyle bold

skinparam ArrowColor #000000
skinparam ArrowFontColor #000000
skinparam ArrowFontSize 28
skinparam ArrowFontStyle bold
skinparam ArrowThickness 3.0

skinparam ActivityStartColor #000000
skinparam ActivityEndColor #000000
skinparam ActivityStopColor #000000

skinparam swimlane {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

skinparam partition {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

title Sơ đồ hoạt động: Quy trình Đăng nhập và Phân quyền người dùng (Hình 3.20b)

|Người dùng|
start
-> \n;
:Truy cập form đăng nhập (/login);
-> \n;
:Nhập thông tin username và password;
-> \n;
:Gửi yêu cầu đăng nhập (POST /login);

|Spring Security|
-> \n;
:SecurityFilterChain tiếp nhận request;
-> \n;
:Tìm kiếm tài khoản theo username trong CSDL;

-> \n;
if (Tìm thấy\ntài khoản?) then (Không)
  |Người dùng|
  :Hiển thị lỗi: "Tài khoản không tồn tại";
  stop
endif

|Spring Security|
-> \n;
if (Trạng thái tài khoản\nđang kích hoạt (enabled)?) then (Bị khóa)
  |Người dùng|
  :Hiển thị lỗi: "Tài khoản đã bị tạm khóa";
  stop
endif

|Spring Security|
-> \n;
:So khớp mật khẩu với mã băm BCrypt;
-> \n;
if (Mật khẩu\nchính xác?) then (Không khớp)
  |Người dùng|
  :Hiển thị lỗi: "Mật khẩu không chính xác";
  stop
endif

|Spring Security|
-> \n;
:Khởi tạo Authentication và SecurityContext;
-> \n;
:Truy vấn vai trò người dùng (Roles);

-> \n;
if (Kiểm tra vai\ntrò người dùng?) then (ROLE_ADMIN\n/ ROLE_STAFF)
  |Người dùng|
  :Điều hướng tới Bảng điều khiển Quản trị (/admin);
else (ROLE_USER)
  |Người dùng|
  :Điều hướng tới Trang chủ dịch vụ (/home);
endif
stop
@enduml
```


---

### 2.2. Sơ đồ hoạt động chức năng Quản lý người dùng và nâng hạng VIP (Hình 3.21)
```plantuml
@startuml
<style>
activityDiagram {
  swimlane {
    LineThickness 3.0
    LineColor #000000
    FontSize 30
    FontStyle bold
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam defaultFontColor #000000
skinparam shadowing false
skinparam roundcorner 6

skinparam titleFontSize 34
skinparam titleFontStyle bold

skinparam ActivityBorderColor #000000
skinparam ActivityBackgroundColor #FFFFFF
skinparam ActivityBorderThickness 3.0
skinparam ActivityFontSize 30
skinparam ActivityFontStyle bold

skinparam ActivityDiamondBorderColor #000000
skinparam ActivityDiamondBackgroundColor #FFFFFF
skinparam ActivityDiamondBorderThickness 3.0
skinparam ActivityDiamondFontSize 30
skinparam ActivityDiamondFontStyle bold

skinparam ArrowColor #000000
skinparam ArrowFontColor #000000
skinparam ArrowFontSize 28
skinparam ArrowFontStyle bold
skinparam ArrowThickness 3.0

skinparam ActivityStartColor #000000
skinparam ActivityEndColor #000000
skinparam ActivityStopColor #000000

skinparam swimlane {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

skinparam partition {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

title Sơ đồ hoạt động: Quản lý người dùng và nâng hạng hội viên VIP (Hình 3.21)

|Khách hàng / Nhân viên|
start
-> \n;
:Xác nhận hoàn tất lưu trú (Check-out thành công);

|Hệ thống (Membership Service)|
-> \n;
:Cộng điểm tích lũy (1.000 VNĐ = 1 điểm);
-> \n;
:Cập nhật tổng chi tiêu tích lũy (totalSpent);
-> \n;
:Đối chiếu mốc định mức thăng hạng hội viên\n(Diamond >= 20tr | Gold >= 10tr | Silver >= 5tr);

-> \n;
if (Đủ điều kiện nâng\nhạng VIP cao hơn?) then (Chưa đổi hạng)
  |Khách hàng / Nhân viên|
  :Hiển thị điểm tích lũy mới và giữ nguyên hạng;
  stop
endif

|Hệ thống (Membership Service)|
-> \n;
:Xác định hạng mới (Silver, Gold hoặc Diamond);
-> \n;
:Cập nhật vip_tier_id mới vào bảng users;
-> \n;
:Kích hoạt quyền lợi chiết khấu đặc quyền;
-> \n;
:Tự động sinh mã voucher tri ân thăng hạng;
-> \n;
:Gửi email chúc mừng khách hàng thăng hạng VIP;

|Khách hàng / Nhân viên|
-> \n;
:Nhận email chúc mừng thăng hạng kèm voucher;
-> \n;
:Hiển thị huy hiệu VIP mới trên trang cá nhân;
stop
@enduml
```

---

### 2.3. Sơ đồ hoạt động chức năng Quản lý homestay và buồng phòng (Hình 3.22)
```plantuml
@startuml
<style>
activityDiagram {
  swimlane {
    LineThickness 3.0
    LineColor #000000
    FontSize 30
    FontStyle bold
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam defaultFontColor #000000
skinparam shadowing false
skinparam roundcorner 6

skinparam titleFontSize 34
skinparam titleFontStyle bold

skinparam ActivityBorderColor #000000
skinparam ActivityBackgroundColor #FFFFFF
skinparam ActivityBorderThickness 3.0
skinparam ActivityFontSize 30
skinparam ActivityFontStyle bold

skinparam ActivityDiamondBorderColor #000000
skinparam ActivityDiamondBackgroundColor #FFFFFF
skinparam ActivityDiamondBorderThickness 3.0
skinparam ActivityDiamondFontSize 30
skinparam ActivityDiamondFontStyle bold

skinparam ArrowColor #000000
skinparam ArrowFontColor #000000
skinparam ArrowFontSize 28
skinparam ArrowFontStyle bold
skinparam ArrowThickness 3.0

skinparam ActivityStartColor #000000
skinparam ActivityEndColor #000000
skinparam ActivityStopColor #000000

skinparam swimlane {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

skinparam partition {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

title Sơ đồ hoạt động: Quản lý homestay và buồng phòng (Hình 3.22)

|Quản trị viên (Admin)|
start
-> \n;
:Truy cập menu "Quản lý buồng phòng";
-> \n;
:Chọn thao tác "Thêm mới / Cập nhật phòng";
-> \n;
:Nhập thông tin chi tiết buồng phòng\n(Tên phòng, loại phòng, đơn giá, sức chứa);
-> \n;
:Tải lên tập tin hình ảnh thực tế;
-> \n;
:Gửi yêu cầu lưu dữ liệu buồng phòng;

|Hệ thống (Backend)|
-> \n;
:Tiếp nhận request và kiểm tra dữ liệu (Validation);

-> \n;
if (Tên hoặc số\nphòng đã tồn tại?) then (Trùng lặp)
  |Quản trị viên (Admin)|
  :Hiển thị lỗi: "Buồng phòng đã tồn tại";
  stop
endif

|Hệ thống (Backend)|
-> \n;
if (Giá phòng và\nsức chứa hợp lệ?) then (Không hợp lệ)
  |Quản trị viên (Admin)|
  :Hiển thị lỗi: "Đơn giá và sức chứa phải > 0";
  stop
endif

|Hệ thống (Backend)|
-> \n;
:Lưu trữ tập tin hình ảnh vào hệ thống file;
-> \n;
:Lưu thông tin phòng vào bảng rooms trong CSDL;
-> \n;
:Làm mới bộ nhớ đệm (Cache) danh mục phòng;

|Quản trị viên (Admin)|
-> \n;
:Hiển thị thông báo: "Thao tác thành công";
-> \n;
:Quan sát danh sách phòng mới nhất trên giao diện;
stop
@enduml
```

---

### 2.4. Sơ đồ hoạt động chức năng Đặt phòng và thanh toán trực tuyến (Hình 3.23)
```plantuml
@startuml
<style>
activityDiagram {
  swimlane {
    LineThickness 3.0
    LineColor #000000
    FontSize 30
    FontStyle bold
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam defaultFontColor #000000
skinparam shadowing false
skinparam roundcorner 6

skinparam titleFontSize 34
skinparam titleFontStyle bold

skinparam ActivityBorderColor #000000
skinparam ActivityBackgroundColor #FFFFFF
skinparam ActivityBorderThickness 3.0
skinparam ActivityFontSize 30
skinparam ActivityFontStyle bold

skinparam ActivityDiamondBorderColor #000000
skinparam ActivityDiamondBackgroundColor #FFFFFF
skinparam ActivityDiamondBorderThickness 3.0
skinparam ActivityDiamondFontSize 30
skinparam ActivityDiamondFontStyle bold

skinparam ArrowColor #000000
skinparam ArrowFontColor #000000
skinparam ArrowFontSize 28
skinparam ArrowFontStyle bold
skinparam ArrowThickness 3.0

skinparam ActivityStartColor #000000
skinparam ActivityEndColor #000000
skinparam ActivityStopColor #000000

skinparam swimlane {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

skinparam partition {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

title Sơ đồ hoạt động: Quy trình Đặt phòng và Thanh toán trực tuyến (Hình 3.23)

|Khách hàng|
start
-> \n;
:Chọn ngày Check-in/Check-out và buồng phòng;
-> \n;
:Nhấn nút "Tiến hành đặt phòng";

|Hệ thống (Booking Engine)|
-> \n;
:Kiểm tra xung đột lịch buồng phòng (Booking Collision);

-> \n;
if (Phòng còn trống\ntrong khoảng ngày chọn?) then (Đã có khách đặt)
  |Khách hàng|
  :Hiển thị thông báo: "Phòng đã kín lịch trong thời gian này";
  -> \n;
  :Gợi ý chọn khoảng ngày khác hoặc buồng phòng khác;
  stop
endif

|Khách hàng|
-> \n;
:Nhập thông tin người lưu trú và mã ưu đãi (Voucher);
-> \n;
:Xác nhận tổng tiền thanh toán sau chiết khấu;
-> \n;
:Chọn cổng thanh toán điện tử (VNPay / VietQR);

|Hệ thống (Booking Engine)|
-> \n;
:Tạo giao diện thanh toán kèm chữ ký số bảo mật;
-> \n;
:Chuyển hướng sang Cổng thanh toán trực tuyến;

|Khách hàng|
-> \n;
:Thực hiện quét mã QR hoặc nhập thông tin thẻ;

|Hệ thống (Booking Engine)|
-> \n;
:Nhận kết quả giao dịch thanh toán (IPN Webhook);

-> \n;
if (Giao dịch thanh\ntoán thành công?) then (Thất bại / Hết hạn)
  |Khách hàng|
  :Hiển thị thông báo: "Giao dịch thanh toán thất bại";
  -> \n;
  :Giữ trạng thái đơn chờ và cho phép thanh toán lại;
  stop
endif

|Hệ thống (Booking Engine)|
-> \n;
:Cập nhật trạng thái đơn: CONFIRMED (Đã xác nhận);
-> \n;
:Tạo bản ghi thanh toán trạng thái SUCCESS;
-> \n;
:Khóa lịch buồng phòng trong CSDL;
-> \n;
:Tự động sinh hóa đơn điện tử PDF & mã QR nhận phòng;
-> \n;
:Gửi email xác nhận đặt phòng kèm tệp PDF;

|Khách hàng|
-> \n;
:Nhận email xác nhận kèm hóa đơn điện tử;
-> \n;
:Xem chi tiết đơn đặt phòng tại trang Lịch sử;
stop
@enduml
```

---

### 2.5. Sơ đồ hoạt động chức năng Trợ lý ảo AI tư vấn thông minh (Hình 3.24)
```plantuml
@startuml
<style>
activityDiagram {
  swimlane {
    LineThickness 3.0
    LineColor #000000
    FontSize 30
    FontStyle bold
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam defaultFontColor #000000
skinparam shadowing false
skinparam roundcorner 6

skinparam titleFontSize 34
skinparam titleFontStyle bold

skinparam ActivityBorderColor #000000
skinparam ActivityBackgroundColor #FFFFFF
skinparam ActivityBorderThickness 3.0
skinparam ActivityFontSize 30
skinparam ActivityFontStyle bold

skinparam ActivityDiamondBorderColor #000000
skinparam ActivityDiamondBackgroundColor #FFFFFF
skinparam ActivityDiamondBorderThickness 3.0
skinparam ActivityDiamondFontSize 30
skinparam ActivityDiamondFontStyle bold

skinparam ArrowColor #000000
skinparam ArrowFontColor #000000
skinparam ArrowFontSize 28
skinparam ArrowFontStyle bold
skinparam ArrowThickness 3.0

skinparam ActivityStartColor #000000
skinparam ActivityEndColor #000000
skinparam ActivityStopColor #000000

skinparam swimlane {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

skinparam partition {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

title Sơ đồ hoạt động: Trợ lý ảo AI tư vấn thông minh Google Gemini (Hình 3.24)

|Khách hàng|
start
-> \n;
:Nhập câu hỏi tư vấn nhu cầu du lịch\nvào cửa sổ chat AI;
-> \n;
:Gửi yêu cầu AJAX (POST /api/chat);

|Hệ thống (AiService)|
-> \n;
:Tiếp nhận request và tải lịch sử đàm thoại;
-> \n;
:Kiểm tra API Key và trạng thái kết nối Gemini;

-> \n;
if (Kết nối Google\nGemini khả dụng?) then (Kết nối thành công)
  :Tích hợp System Prompt\n& thông tin phòng hiện có;
  -> \n;
  :Gửi payload tới mô hình\nGemini 1.5 Flash;
  -> \n;
  :Nhận chuỗi phản hồi\ntư vấn thông minh;
else (Timeout / Mất kết\nnối / Hết Quota)
  :Kích hoạt bộ máy dự phòng\n(Rule-based Fallback);
  -> \n;
  :Trích xuất từ khóa tìm kiếm\n(Địa điểm, ngân sách, số khách);
  -> \n;
  :Truy vấn CSDL tìm phòng phù hợp;
  -> \n;
  :Tạo thông điệp phản hồi dự phòng;
endif

-> \n;
:Lưu hội thoại vào bảng chat_history;
-> \n;
:Đóng gói JSON phản hồi cho Client;

|Khách hàng|
-> \n;
:Hiển thị tin nhắn trả lời và thẻ gợi ý phòng;
stop
@enduml
```

---

### 2.6. Sơ đồ hoạt động chức năng Quản trị hệ thống và xuất báo cáo (Hình 3.25)
```plantuml
@startuml
<style>
activityDiagram {
  swimlane {
    LineThickness 3.0
    LineColor #000000
    FontSize 30
    FontStyle bold
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam defaultFontColor #000000
skinparam shadowing false
skinparam roundcorner 6

skinparam titleFontSize 34
skinparam titleFontStyle bold

skinparam ActivityBorderColor #000000
skinparam ActivityBackgroundColor #FFFFFF
skinparam ActivityBorderThickness 3.0
skinparam ActivityFontSize 30
skinparam ActivityFontStyle bold

skinparam ActivityDiamondBorderColor #000000
skinparam ActivityDiamondBackgroundColor #FFFFFF
skinparam ActivityDiamondBorderThickness 3.0
skinparam ActivityDiamondFontSize 30
skinparam ActivityDiamondFontStyle bold

skinparam ArrowColor #000000
skinparam ArrowFontColor #000000
skinparam ArrowFontSize 28
skinparam ArrowFontStyle bold
skinparam ArrowThickness 3.0

skinparam ActivityStartColor #000000
skinparam ActivityEndColor #000000
skinparam ActivityStopColor #000000

skinparam swimlane {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

skinparam partition {
    BorderColor #000000
    BorderThickness 3.0
    FontColor #000000
    FontSize 30
    FontStyle bold
}

title Sơ đồ hoạt động: Quản trị hệ thống và xuất báo cáo tài chính (Hình 3.25)

|Quản trị viên (Admin)|
start
-> \n;
:Truy cập phân hệ "Báo cáo doanh thu";
-> \n;
:Chọn bộ lọc chu kỳ\n(Ngày / Tháng / Quý / Năm);

|Hệ thống (Report Service)|
-> \n;
:Truy vấn CSDL gom nhóm dữ liệu doanh thu;
-> \n;
:Tính toán chỉ số KPI kinh doanh\n(Doanh thu thực thu, tỷ lệ lấp phòng, ADR);
-> \n;
:Khởi tạo dữ liệu biểu đồ xu hướng (Chart.js);

|Quản trị viên (Admin)|
-> \n;
:Theo dõi báo cáo và lựa chọn định dạng xuất file;

-> \n;
if (Định dạng báo\ncáo lựa chọn?) then (Excel .xlsx)
  |Hệ thống (Report Service)|
  :Gọi Apache POI (XSSFWorkbook);
  -> \n;
  :Tạo bảng tính, định dạng tiền tệ VNĐ\nvà tính tổng doanh thu (SUM);
  -> \n;
  :Ghi luồng Byte tải xuống tệp .xlsx;
else (PDF .pdf)
  |Hệ thống (Report Service)|
  :Gọi thư viện OpenPDF / iText;
  -> \n;
  :Chèn tiêu đề, bảng số liệu chi tiết\nvà thông tin thương hiệu SANG Homestay;
  -> \n;
  :Ghi luồng Byte tải xuống tệp .pdf;
endif

|Quản trị viên (Admin)|
-> \n;
:Trình duyệt tiếp nhận luồng dữ liệu\nvà lưu file báo cáo về máy trạm;
stop
@enduml
```

---

## 3. SƠ ĐỒ TRÌNH TỰ (SEQUENCE DIAGRAMS - PLANTUML CHO DRAW.IO)

### 3.1. Sơ đồ trình tự chức năng Đăng ký, đăng nhập và phân quyền (Hình 3.14)
```plantuml
@startuml
autonumber

<style>
sequenceDiagram {
  lifeline {
    LineThickness 3.5
    LineColor #000000
  }
  actor {
    LineThickness 3.5
    LineColor #000000
  }
  participant {
    LineThickness 3.5
    LineColor #000000
  }
  database {
    LineThickness 3.5
    LineColor #000000
  }
  arrow {
    LineThickness 3.0
    LineColor #000000
  }
  group {
    LineThickness 3.0
    LineColor #000000
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam titleFontSize 34
skinparam titleFontStyle bold
skinparam participantFontSize 30
skinparam participantFontStyle bold
skinparam actorFontSize 30
skinparam actorFontStyle bold
skinparam databaseFontSize 30
skinparam databaseFontStyle bold
skinparam arrowFontSize 30
skinparam arrowFontStyle bold
skinparam noteFontSize 28
skinparam noteFontStyle bold
skinparam sequenceGroupFontSize 28
skinparam sequenceGroupFontStyle bold

skinparam maxMessageSize 320
skinparam sequenceArrowThickness 3.0
skinparam sequenceParticipantBorderThickness 3.5
skinparam sequenceLifeLineBorderThickness 3.5
skinparam sequenceGroupBorderThickness 3.0
skinparam noteBorderThickness 3.0

skinparam actorBorderColor #000000
skinparam actorBackgroundColor #FFFFFF
skinparam actorBorderThickness 3.5

skinparam databaseBorderColor #000000
skinparam databaseBackgroundColor #FFFFFF
skinparam databaseBorderThickness 3.5

skinparam defaultFontColor #000000
skinparam sequenceArrowColor #000000
skinparam sequenceParticipantBorderColor #000000
skinparam sequenceParticipantBackgroundColor #FFFFFF
skinparam sequenceLifeLineBorderColor #000000
skinparam sequenceGroupBorderColor #000000
skinparam noteBorderColor #000000

skinparam responseMessageBelowArrow true
skinparam sequenceMessageAlign center
skinparam shadowing false
skinparam roundcorner 6

title Sơ đồ trình tự chức năng Đăng nhập và phân quyền (Hình 3.14)

actor User as "Người dùng"
participant UI as "Giao diện (/login)"
participant SecFilter as "SecurityFilterChain"
participant AuthMgr as "AuthenticationManager"
participant UserDetails as "CustomUserDetailsService"
participant PasswordEnc as "BCryptPasswordEncoder"
database DB as "MySQL Database"

User -> UI : Nhập username và password,\nnhấn Đăng nhập
activate UI
UI -> SecFilter : POST /login\n(username, password)
activate SecFilter
SecFilter -> AuthMgr : authenticate\n(UsernamePasswordToken)
activate AuthMgr
AuthMgr -> UserDetails : loadUserByUsername\n(username)
activate UserDetails
UserDetails -> DB : SELECT * FROM users\nWHERE username = ?
activate DB
DB --> UserDetails : Trả về thực thể User\n(hashed_password, roles)
deactivate DB
UserDetails --> AuthMgr : Trả về UserDetails\nđối tượng
deactivate UserDetails
AuthMgr -> PasswordEnc : matches(rawPassword,\nencodedPassword)
activate PasswordEnc

alt Mật khẩu khớp đúng
    PasswordEnc --> AuthMgr : true
    AuthMgr --> SecFilter : Authentication thành công\n(gắn Role)
    SecFilter -> SecFilter : Lưu Authentication\nvào SecurityContext
    SecFilter --> UI : Redirect 302\n(/admin hoặc /home theo Role)
    UI --> User : Hiển thị giao diện\ntrang đích tương ứng
else Mật khẩu không đúng hoặc User bị khóa
    PasswordEnc --> AuthMgr : false
    deactivate PasswordEnc
    AuthMgr --> SecFilter : BadCredentialsException
    deactivate AuthMgr
    SecFilter --> UI : Redirect 302\n(/login?error=true)
    deactivate SecFilter
    UI --> User : Hiển thị thông báo:\n"Tên đăng nhập hoặc mật khẩu không đúng"
    deactivate UI
end
@enduml
```

---

### 3.2. Sơ đồ trình tự chức năng Quản lý người dùng và nâng hạng VIP (Hình 3.15)
```plantuml
@startuml
autonumber

<style>
sequenceDiagram {
  lifeline {
    LineThickness 3.5
    LineColor #000000
  }
  actor {
    LineThickness 3.5
    LineColor #000000
  }
  participant {
    LineThickness 3.5
    LineColor #000000
  }
  database {
    LineThickness 3.5
    LineColor #000000
  }
  arrow {
    LineThickness 3.0
    LineColor #000000
  }
  group {
    LineThickness 3.0
    LineColor #000000
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam titleFontSize 34
skinparam titleFontStyle bold
skinparam participantFontSize 30
skinparam participantFontStyle bold
skinparam actorFontSize 30
skinparam actorFontStyle bold
skinparam databaseFontSize 30
skinparam databaseFontStyle bold
skinparam arrowFontSize 30
skinparam arrowFontStyle bold
skinparam noteFontSize 28
skinparam noteFontStyle bold
skinparam sequenceGroupFontSize 28
skinparam sequenceGroupFontStyle bold

skinparam maxMessageSize 320
skinparam sequenceArrowThickness 3.0
skinparam sequenceParticipantBorderThickness 3.5
skinparam sequenceLifeLineBorderThickness 3.5
skinparam sequenceGroupBorderThickness 3.0
skinparam noteBorderThickness 3.0

skinparam actorBorderColor #000000
skinparam actorBackgroundColor #FFFFFF
skinparam actorBorderThickness 3.5

skinparam databaseBorderColor #000000
skinparam databaseBackgroundColor #FFFFFF
skinparam databaseBorderThickness 3.5

skinparam defaultFontColor #000000
skinparam sequenceArrowColor #000000
skinparam sequenceParticipantBorderColor #000000
skinparam sequenceParticipantBackgroundColor #FFFFFF
skinparam sequenceLifeLineBorderColor #000000
skinparam sequenceGroupBorderColor #000000
skinparam noteBorderColor #000000

skinparam responseMessageBelowArrow true
skinparam sequenceMessageAlign center
skinparam shadowing false
skinparam roundcorner 6

title Sơ đồ trình tự chức năng Quản lý người dùng và nâng hạng VIP (Hình 3.15)

actor Staff as "Nhân viên lễ tân"
participant UI as "Admin Dashboard"
participant BookingCtrl as "AdminBookingController"
participant BookingService as "BookingService"
participant VipService as "VipTierService"
participant UserRepo as "UserRepository"
database DB as "MySQL Database"

Staff -> UI : Nhấn "Xác nhận\nCheck-out thành công"
activate UI
UI -> BookingCtrl : POST /admin/bookings/{id}/complete
activate BookingCtrl
BookingCtrl -> BookingService : completeBooking(bookingId)
activate BookingService
BookingService -> DB : UPDATE bookings\nSET status = 'COMPLETED'\nWHERE id = ?
activate DB
DB --> BookingService : Updated (1 row)
deactivate DB

BookingService -> VipService : recalculateUserVipTier\n(userId, totalSpent)
activate VipService
VipService -> UserRepo : findById(userId)
activate UserRepo
UserRepo -> DB : SELECT * FROM users\nWHERE id = ?
activate DB
DB --> UserRepo : Return User Record
deactivate UserRepo
UserRepo --> VipService : User Entity
deactivate UserRepo

note over VipService : Tính tổng chi tiêu tích lũy:\n- Cũ + Đơn mới\n- So khớp: >=20tr (Diamond), >=10tr (Gold)
VipService -> VipService : Xác định hạng mới\n(Ví dụ: Lên GOLD)
VipService -> UserRepo : save(updatedUserWithNewTier)
activate UserRepo
UserRepo -> DB : UPDATE users SET\nvip_tier_id = ?, total_spent = ?\nWHERE id = ?
activate DB
DB --> UserRepo : Updated
deactivate DB
UserRepo --> VipService : User Entity đã cập nhật
deactivate UserRepo

VipService --> BookingService : VipTierUpdatedEvent
deactivate VipService
BookingService --> BookingCtrl : Success
deactivate BookingService
BookingCtrl --> UI : Trả về JSON 200 OK
deactivate BookingCtrl
UI --> Staff : Hiển thị thông báo:\n"Hoàn tất check-out và nâng hạng VIP"
deactivate UI
@enduml
```

---

### 3.3. Sơ đồ trình tự chức năng Quản lý homestay và buồng phòng (Hình 3.16)
```plantuml
@startuml
autonumber

<style>
sequenceDiagram {
  lifeline {
    LineThickness 3.5
    LineColor #000000
  }
  actor {
    LineThickness 3.5
    LineColor #000000
  }
  participant {
    LineThickness 3.5
    LineColor #000000
  }
  database {
    LineThickness 3.5
    LineColor #000000
  }
  arrow {
    LineThickness 3.0
    LineColor #000000
  }
  group {
    LineThickness 3.0
    LineColor #000000
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam titleFontSize 34
skinparam titleFontStyle bold
skinparam participantFontSize 30
skinparam participantFontStyle bold
skinparam actorFontSize 30
skinparam actorFontStyle bold
skinparam databaseFontSize 30
skinparam databaseFontStyle bold
skinparam arrowFontSize 30
skinparam arrowFontStyle bold
skinparam noteFontSize 28
skinparam noteFontStyle bold
skinparam sequenceGroupFontSize 28
skinparam sequenceGroupFontStyle bold

skinparam maxMessageSize 320
skinparam sequenceArrowThickness 3.0
skinparam sequenceParticipantBorderThickness 3.5
skinparam sequenceLifeLineBorderThickness 3.5
skinparam sequenceGroupBorderThickness 3.0
skinparam noteBorderThickness 3.0

skinparam actorBorderColor #000000
skinparam actorBackgroundColor #FFFFFF
skinparam actorBorderThickness 3.5

skinparam databaseBorderColor #000000
skinparam databaseBackgroundColor #FFFFFF
skinparam databaseBorderThickness 3.5

skinparam defaultFontColor #000000
skinparam sequenceArrowColor #000000
skinparam sequenceParticipantBorderColor #000000
skinparam sequenceParticipantBackgroundColor #FFFFFF
skinparam sequenceLifeLineBorderColor #000000
skinparam sequenceGroupBorderColor #000000
skinparam noteBorderColor #000000

skinparam responseMessageBelowArrow true
skinparam sequenceMessageAlign center
skinparam shadowing false
skinparam roundcorner 6

title Sơ đồ trình tự chức năng Quản lý homestay và buồng phòng (Hình 3.16)

actor Admin as "Quản trị viên"
participant UI as "Admin Room View"
participant Ctrl as "AdminRoomController"
participant Service as "RoomService"
participant Repo as "RoomRepository"
database DB as "MySQL Database"

Admin -> UI : Điền thông tin phòng mới\nvà chọn tiện nghi, bấm "Lưu"
activate UI
UI -> Ctrl : POST /admin/rooms/save\n(RoomDTO, MultipartFile images)
activate Ctrl
Ctrl -> Service : saveRoom(roomDTO, images)
activate Service
Service -> Repo : existsByHomestayIdAndRoomNumber\n(homestayId, roomNumber)
activate Repo
Repo -> DB : SELECT COUNT(*) FROM rooms\nWHERE homestay_id = ? AND room_number = ?
activate DB
DB --> Repo : 0 (Chưa tồn tại)
deactivate DB
Repo --> Service : false (Hợp lệ)
deactivate Repo

Service -> Service : Upload file ảnh vào\nthư mục tĩnh /uploads/rooms
Service -> Repo : save(RoomEntity)
activate Repo
Repo -> DB : INSERT INTO rooms (...)\nVALUES (...)
activate DB
DB --> Repo : Return saved Room (ID)
deactivate DB
Repo --> Service : Room Entity hoàn tất
deactivate Repo

Service -> DB : INSERT INTO room_amenities\n(room_id, amenity_id) VALUES (...)
activate DB
DB --> Service : Saved amenities
deactivate DB

Service --> Ctrl : Success
deactivate Service
Ctrl --> UI : Redirect 302\n(/admin/rooms?success=created)
deactivate Ctrl
UI --> Admin : Hiển thị danh sách phòng\ncó kèm phòng vừa tạo
deactivate UI
@enduml
```

---

### 3.4. Sơ đồ trình tự chức năng Đặt phòng và thanh toán trực tuyến (Hình 3.17)
```plantuml
@startuml
autonumber

<style>
sequenceDiagram {
  lifeline {
    LineThickness 3.5
    LineColor #000000
  }
  actor {
    LineThickness 3.5
    LineColor #000000
  }
  participant {
    LineThickness 3.5
    LineColor #000000
  }
  database {
    LineThickness 3.5
    LineColor #000000
  }
  arrow {
    LineThickness 3.0
    LineColor #000000
  }
  group {
    LineThickness 3.0
    LineColor #000000
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam titleFontSize 34
skinparam titleFontStyle bold
skinparam participantFontSize 30
skinparam participantFontStyle bold
skinparam actorFontSize 30
skinparam actorFontStyle bold
skinparam databaseFontSize 30
skinparam databaseFontStyle bold
skinparam arrowFontSize 30
skinparam arrowFontStyle bold
skinparam noteFontSize 28
skinparam noteFontStyle bold
skinparam sequenceGroupFontSize 28
skinparam sequenceGroupFontStyle bold

skinparam maxMessageSize 320
skinparam sequenceArrowThickness 3.0
skinparam sequenceParticipantBorderThickness 3.5
skinparam sequenceLifeLineBorderThickness 3.5
skinparam sequenceGroupBorderThickness 3.0
skinparam noteBorderThickness 3.0

skinparam actorBorderColor #000000
skinparam actorBackgroundColor #FFFFFF
skinparam actorBorderThickness 3.5

skinparam databaseBorderColor #000000
skinparam databaseBackgroundColor #FFFFFF
skinparam databaseBorderThickness 3.5

skinparam defaultFontColor #000000
skinparam sequenceArrowColor #000000
skinparam sequenceParticipantBorderColor #000000
skinparam sequenceParticipantBackgroundColor #FFFFFF
skinparam sequenceLifeLineBorderColor #000000
skinparam sequenceGroupBorderColor #000000
skinparam noteBorderColor #000000

skinparam responseMessageBelowArrow true
skinparam sequenceMessageAlign center
skinparam shadowing false
skinparam roundcorner 6

title Sơ đồ trình tự chức năng Đặt phòng và thanh toán trực tuyến (Hình 3.17)

actor Customer as "Khách hàng"
participant UI as "Checkout Page"
participant BookingCtrl as "BookingController"
participant BookingService as "BookingService"
participant PaymentService as "PaymentService"
participant BookingRepo as "BookingRepository"
database DB as "MySQL Database"

Customer -> UI : Nhập ngày check-in/out, voucher\nvà bấm "Xác nhận đặt & Thanh toán"
activate UI
UI -> BookingCtrl : POST /booking/create\n(BookingRequestDTO)
activate BookingCtrl
BookingCtrl -> BookingService : createBooking\n(requestDTO, currentUser)
activate BookingService

BookingService -> BookingRepo : checkRoomAvailability\n(roomId, checkIn, checkOut)
activate BookingRepo
BookingRepo -> DB : SELECT COUNT(*) FROM bookings\nWHERE room_id = ? AND overlaps(...)
activate DB
DB --> BookingRepo : 0 (Phòng hoàn toàn trống)
deactivate DB
BookingRepo --> BookingService : true (Khả dụng)
deactivate BookingRepo

BookingService -> BookingService : Tính tiền: Giá phòng\n- Giảm giá VIP - Giảm Voucher
BookingService -> BookingRepo : save(newBooking, status = 'PENDING')
activate BookingRepo
BookingRepo -> DB : INSERT INTO bookings (...)\nVALUES (...)
activate DB
DB --> BookingRepo : Saved Booking Record
deactivate DB
BookingRepo --> BookingService : Saved Booking Entity
deactivate BookingRepo

BookingService -> PaymentService : processPayment(bookingId, method)
activate PaymentService
PaymentService -> DB : INSERT INTO payments\n(booking_id, amount, status = 'SUCCESS')
activate DB
DB --> PaymentService : Payment Record
deactivate DB
PaymentService --> BookingService : Payment Success
deactivate PaymentService

BookingService -> DB : UPDATE bookings\nSET status = 'CONFIRMED' WHERE id = ?
activate DB
DB --> BookingService : Updated
deactivate DB

BookingService --> BookingCtrl : BookingResponseDTO\n(Mã đơn: SHS-88234)
deactivate BookingService
BookingCtrl --> UI : Redirect 302\n(/booking/success?code=SHS-88234)
deactivate BookingCtrl
UI --> Customer : Hiển thị màn hình thành công,\nmã QR nhận phòng & nút In hóa đơn
deactivate UI
@enduml
```

---

### 3.5. Sơ đồ trình tự chức năng Trợ lý ảo AI tư vấn thông minh (Hình 3.18)
```plantuml
@startuml
autonumber

<style>
sequenceDiagram {
  lifeline {
    LineThickness 3.5
    LineColor #000000
  }
  actor {
    LineThickness 3.5
    LineColor #000000
  }
  participant {
    LineThickness 3.5
    LineColor #000000
  }
  database {
    LineThickness 3.5
    LineColor #000000
  }
  arrow {
    LineThickness 3.0
    LineColor #000000
  }
  group {
    LineThickness 3.0
    LineColor #000000
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam titleFontSize 34
skinparam titleFontStyle bold
skinparam participantFontSize 30
skinparam participantFontStyle bold
skinparam actorFontSize 30
skinparam actorFontStyle bold
skinparam databaseFontSize 30
skinparam databaseFontStyle bold
skinparam arrowFontSize 30
skinparam arrowFontStyle bold
skinparam noteFontSize 28
skinparam noteFontStyle bold
skinparam sequenceGroupFontSize 28
skinparam sequenceGroupFontStyle bold

skinparam maxMessageSize 320
skinparam sequenceArrowThickness 3.0
skinparam sequenceParticipantBorderThickness 3.5
skinparam sequenceLifeLineBorderThickness 3.5
skinparam sequenceGroupBorderThickness 3.0
skinparam noteBorderThickness 3.0

skinparam actorBorderColor #000000
skinparam actorBackgroundColor #FFFFFF
skinparam actorBorderThickness 3.5

skinparam databaseBorderColor #000000
skinparam databaseBackgroundColor #FFFFFF
skinparam databaseBorderThickness 3.5

skinparam defaultFontColor #000000
skinparam sequenceArrowColor #000000
skinparam sequenceParticipantBorderColor #000000
skinparam sequenceParticipantBackgroundColor #FFFFFF
skinparam sequenceLifeLineBorderColor #000000
skinparam sequenceGroupBorderColor #000000
skinparam noteBorderColor #000000

skinparam responseMessageBelowArrow true
skinparam sequenceMessageAlign center
skinparam shadowing false
skinparam roundcorner 6

title Sơ đồ trình tự chức năng Trợ lý ảo AI tư vấn thông minh (Hình 3.18)

actor Customer as "Khách hàng"
participant Widget as "AI Chat Widget (JS)"
participant Ctrl as "ChatApiController"
participant Service as "AiService"
participant Repo as "ChatHistoryRepository"
participant Gemini as "Google Gemini REST API\n(gemini-1.5-flash)"
database DB as "MySQL Database"

Customer -> Widget : Gửi câu hỏi: "Tìm homestay view đồi thông\nở Đà Lạt cho 2 người"
activate Widget
Widget -> Ctrl : POST /api/chat\n(message, userId)
activate Ctrl
Ctrl -> Service : processChat(message, userId)
activate Service

Service -> Repo : findRecentHistoryByUserId(userId)
activate Repo
Repo -> DB : SELECT * FROM chat_history\nWHERE user_id = ? ORDER BY timestamp DESC LIMIT 5
activate DB
DB --> Repo : Return 5 tin nhắn gần nhất
deactivate DB
Repo --> Service : History Context
deactivate Repo

alt Kết nối Google Gemini API khả dụng
    Service -> Gemini : POST /v1beta/models/gemini-1.5-flash:generateContent\n(System Prompt + History + User Msg)
    activate Gemini
    Gemini --> Service : HTTP 200 OK\n(Nội dung tư vấn & gợi ý homestay)
    deactivate Gemini
else Mất mạng hoặc Quá hạn mức (Quota Exceeded)
    Service -> Service : Fallback Rule-Based: Query MySQL\ntìm homestay theo tag "Đà Lạt", "2 người"
end

Service -> Repo : saveChat(userId, message, aiReply)
activate Repo
Repo -> DB : INSERT INTO chat_history (...)\nVALUES (...)
activate DB
DB --> Repo : Saved
deactivate DB
Repo --> Service : OK
deactivate Repo

Service --> Ctrl : ChatResponseDTO
deactivate Service
Ctrl --> Widget : HTTP 200 OK (JSON response)
deactivate Ctrl
Widget --> Customer : Hiển thị câu trả lời Markdown\n& thẻ Card phòng homestay
deactivate Widget
@enduml
```

---

### 3.6. Sơ đồ trình tự chức năng Quản trị hệ thống và xuất báo cáo (Hình 3.19)
```plantuml
@startuml
autonumber

<style>
sequenceDiagram {
  lifeline {
    LineThickness 3.5
    LineColor #000000
  }
  actor {
    LineThickness 3.5
    LineColor #000000
  }
  participant {
    LineThickness 3.5
    LineColor #000000
  }
  database {
    LineThickness 3.5
    LineColor #000000
  }
  arrow {
    LineThickness 3.0
    LineColor #000000
  }
  group {
    LineThickness 3.0
    LineColor #000000
  }
}
</style>

skinparam dpi 300
skinparam defaultFontName "Segoe UI"
skinparam defaultFontSize 30
skinparam defaultFontStyle bold
skinparam titleFontSize 34
skinparam titleFontStyle bold
skinparam participantFontSize 30
skinparam participantFontStyle bold
skinparam actorFontSize 30
skinparam actorFontStyle bold
skinparam databaseFontSize 30
skinparam databaseFontStyle bold
skinparam arrowFontSize 30
skinparam arrowFontStyle bold
skinparam noteFontSize 28
skinparam noteFontStyle bold
skinparam sequenceGroupFontSize 28
skinparam sequenceGroupFontStyle bold

skinparam maxMessageSize 320
skinparam sequenceArrowThickness 3.0
skinparam sequenceParticipantBorderThickness 3.5
skinparam sequenceLifeLineBorderThickness 3.5
skinparam sequenceGroupBorderThickness 3.0
skinparam noteBorderThickness 3.0

skinparam actorBorderColor #000000
skinparam actorBackgroundColor #FFFFFF
skinparam actorBorderThickness 3.5

skinparam databaseBorderColor #000000
skinparam databaseBackgroundColor #FFFFFF
skinparam databaseBorderThickness 3.5

skinparam defaultFontColor #000000
skinparam sequenceArrowColor #000000
skinparam sequenceParticipantBorderColor #000000
skinparam sequenceParticipantBackgroundColor #FFFFFF
skinparam sequenceLifeLineBorderColor #000000
skinparam sequenceGroupBorderColor #000000
skinparam noteBorderColor #000000

skinparam responseMessageBelowArrow true
skinparam sequenceMessageAlign center
skinparam shadowing false
skinparam roundcorner 6

title Sơ đồ trình tự chức năng Quản trị hệ thống và xuất báo cáo (Hình 3.19)

actor Admin as "Quản trị viên"
participant UI as "Admin Analytics Page"
participant Ctrl as "AdminReportController"
participant Service as "ReportExportService"
participant BookingRepo as "BookingRepository"
database DB as "MySQL Database"
participant POI as "Apache POI Engine\n(XSSF)"

Admin -> UI : Chọn khoảng ngày\nvà nhấn "Xuất file Excel"
activate UI
UI -> Ctrl : GET /admin/reports/export-excel\n?startDate=...&endDate=...
activate Ctrl
Ctrl -> Service : generateRevenueExcel\n(startDate, endDate)
activate Service

Service -> BookingRepo : findCompletedBookingsBetween\n(startDate, endDate)
activate BookingRepo
BookingRepo -> DB : SELECT * FROM bookings b\nJOIN payments p ON ... WHERE ...
activate DB
DB --> BookingRepo : List<Booking>
deactivate DB
BookingRepo --> Service : List<Booking>
deactivate BookingRepo

Service -> POI : Khởi tạo XSSFWorkbook,\ntạo Sheet "Doanh thu Homestay"
activate POI
Service -> POI : Tạo HeaderRow, định dạng CellStyle\n(Font đậm, nền xanh navy, viền kẻ)
loop Từng đơn đặt phòng
    Service -> POI : Ghi mã đơn, tên khách, số đêm,\ntổng tiền, phương thức
end
Service -> POI : Tính tổng cộng SUM(total_price)\nở hàng cuối
POI --> Service : Workbook hoàn chỉnh
deactivate POI

Service --> Ctrl : byte[] excelData\n(MIME: openxmlformats-officedocument...)
deactivate Service
Ctrl --> UI : HttpServletResponse\n(Gửi luồng nhị phân đính kèm file)
deactivate Ctrl
UI --> Admin : Trình duyệt tự động tải file:\n"Bao_Cao_Doanh_Thu_SANG_Homestay.xlsx"
deactivate UI
@enduml
```

---

## 4. SƠ ĐỒ LỚP CHI TIẾT (CLASS DIAGRAM - HÌNH 3.9 - PLANTUML CHO DRAW.IO)

```plantuml
@startuml
skinparam classAttributeIconSize 0
skinparam linetype ortho
skinparam nodesep 55
skinparam ranksep 45

title Sơ đồ lớp hệ thống đặt phòng homestay cao cấp & trợ lý AI (SANG Homestay)

' ===== MASTER DATA =====
class Homestay {
  +id
  name
  city
  address
  rating_avg
}

class RoomType {
  +id
  name
  description
}

class Voucher {
  +id
  code
  discount_percent
  min_order_amount
}

' ===== CORE USER & VIP =====
class User {
  +id
  username
  full_name
  email
  role
}

class VipTier {
  +id
  name
  min_spent
  discount_rate
}

' ===== OPERATIONAL & TRANSACTIONS =====
class Room {
  +id
  room_number
  name
  price_per_night
  capacity
  available
}

class Booking {
  +id
  booking_code
  check_in
  check_out
  total_amount
  status
}

class Review {
  +id
  rating
  comment
  created_at
}

class ChatHistory {
  +id
  user_message
  ai_response
  created_at
}

' ===== DETAILS & SETTLEMENTS =====
class RoomImage {
  +id
  image_url
  is_primary
}

class Amenity {
  +id
  name
  category
}

class Payment {
  +id
  transaction_no
  payment_method
  amount
  status
}

' Layout alignment (Top Row)
Homestay -[hidden]right- RoomType
RoomType -[hidden]right- Voucher
Voucher -[hidden]right- User
User -[hidden]right- VipTier

' Layout alignment (Middle Row)
Room -[hidden]right- Booking
Booking -[hidden]right- Review
Review -[hidden]right- ChatHistory

' Layout alignment (Bottom Row)
RoomImage -[hidden]right- Amenity
Amenity -[hidden]right- Payment

' ===== RELATIONSHIPS =====

Homestay "1" --> "0..*" Room : contains
RoomType "1" --> "0..*" Room : classifies

Voucher "0..1" --> "0..*" Booking : applies_to
VipTier "1" --> "0..*" User : classifies

User "1" --> "0..*" Booking : places
User "1" --> "0..*" Review : writes
User "1" --> "0..*" ChatHistory : engages

Room "1" --> "0..*" Booking : reserved_in
Room "1" --> "0..*" RoomImage : displays
Room "*" --> "*" Amenity : features

Booking "1" --> "0..1" Payment : settled_by
Homestay "1" --> "0..*" Review : receives

@enduml
```

---

## 5. SƠ ĐỒ THỰC THỂ LIÊN KẾT ERD (ENTITY RELATIONSHIP DIAGRAM - PLANTUML CHO DRAW.IO)

```plantuml
@startuml
skinparam defaultFontName "Segoe UI"
skinparam shadowing false
skinparam roundcorner 0
skinparam linetype ortho

hide circle

skinparam entity {
    BackgroundColor #FFFFFF
    BorderColor #1E293B
    BorderThickness 1.2
}

title Sơ đồ thực thể liên kết ERD hệ thống SANG Homestay (Hình 3.10)

entity "USERS" as USERS {
    * id : BIGINT <<PK>>
    --
    * username : VARCHAR(50) <<UK>>
    * password : VARCHAR(255)
    * email : VARCHAR(100) <<UK>>
    full_name : VARCHAR(100)
    phone : VARCHAR(20)
    avatar : VARCHAR(255)
    total_spent : DECIMAL(15,2)
    vip_tier_id : BIGINT <<FK>>
    enabled : BOOLEAN
    created_at : DATETIME
}

entity "ROLES" as ROLES {
    * id : BIGINT <<PK>>
    --
    * name : VARCHAR(50) <<UK>>
    description : VARCHAR(255)
}

entity "USER_ROLES" as USER_ROLES {
    * user_id : BIGINT <<PK, FK>>
    * role_id : BIGINT <<PK, FK>>
}

entity "VIP_TIERS" as VIP_TIERS {
    * id : BIGINT <<PK>>
    --
    * tier_name : VARCHAR(50)
    min_spent : DECIMAL(15,2)
    discount_percent : DECIMAL(5,2)
    perks : TEXT
}

entity "HOMESTAYS" as HOMESTAYS {
    * id : BIGINT <<PK>>
    --
    * name : VARCHAR(255)
    * slug : VARCHAR(255) <<UK>>
    address : VARCHAR(255)
    city : VARCHAR(100)
    description : TEXT
    rating_avg : DECIMAL(3,2)
    map_url : VARCHAR(500)
    active : BOOLEAN
}

entity "ROOMS" as ROOMS {
    * id : BIGINT <<PK>>
    --
    homestay_id : BIGINT <<FK>>
    room_type_id : BIGINT <<FK>>
    * room_number : VARCHAR(50)
    name : VARCHAR(255)
    price_per_night : DECIMAL(15,2)
    capacity : INT
    room_size : DECIMAL(5,2)
    available : BOOLEAN
}

entity "ROOM_TYPES" as ROOM_TYPES {
    * id : BIGINT <<PK>>
    --
    * type_name : VARCHAR(100)
    description : VARCHAR(255)
}

entity "AMENITIES" as AMENITIES {
    * id : BIGINT <<PK>>
    --
    * name : VARCHAR(100)
    icon_class : VARCHAR(100)
    category : VARCHAR(100)
}

entity "ROOM_AMENITIES" as ROOM_AMENITIES {
    * room_id : BIGINT <<PK, FK>>
    * amenity_id : BIGINT <<PK, FK>>
}

entity "ROOM_IMAGES" as ROOM_IMAGES {
    * id : BIGINT <<PK>>
    --
    room_id : BIGINT <<FK>>
    * image_url : VARCHAR(500)
    is_primary : BOOLEAN
}

entity "BOOKINGS" as BOOKINGS {
    * id : BIGINT <<PK>>
    --
    * booking_code : VARCHAR(50) <<UK>>
    user_id : BIGINT <<FK>>
    room_id : BIGINT <<FK>>
    voucher_id : BIGINT <<FK>>
    check_in_date : DATE
    check_out_date : DATE
    total_guests : INT
    room_price : DECIMAL(15,2)
    discount_amount : DECIMAL(15,2)
    total_price : DECIMAL(15,2)
    status : VARCHAR(30)
    created_at : DATETIME
}

entity "PAYMENTS" as PAYMENTS {
    * id : BIGINT <<PK>>
    --
    booking_id : BIGINT <<FK, UK>>
    * transaction_code : VARCHAR(100) <<UK>>
    amount : DECIMAL(15,2)
    payment_method : VARCHAR(50)
    payment_status : VARCHAR(50)
    paid_at : DATETIME
}

entity "VOUCHERS" as VOUCHERS {
    * id : BIGINT <<PK>>
    --
    * code : VARCHAR(50) <<UK>>
    discount_value : DECIMAL(15,2)
    discount_type : VARCHAR(20)
    min_order_amount : DECIMAL(15,2)
    expiry_date : DATE
    quantity : INT
    active : BOOLEAN
}

entity "REVIEWS" as REVIEWS {
    * id : BIGINT <<PK>>
    --
    user_id : BIGINT <<FK>>
    homestay_id : BIGINT <<FK>>
    rating_stars : INT
    comment : TEXT
    created_at : DATETIME
}

entity "CHAT_HISTORY" as CHAT_HISTORY {
    * id : BIGINT <<PK>>
    --
    user_id : BIGINT <<FK>>
    user_message : TEXT
    ai_response : TEXT
    timestamp : DATETIME
}

' Relationships
USERS ||--o{ USER_ROLES : "has"
ROLES ||--o{ USER_ROLES : "assigned_to"
VIP_TIERS ||--o{ USERS : "classifies"
USERS ||--o{ BOOKINGS : "places"
USERS ||--o{ REVIEWS : "writes"
USERS ||--o{ CHAT_HISTORY : "owns"

HOMESTAYS ||--o{ ROOMS : "has"
HOMESTAYS ||--o{ REVIEWS : "receives"
ROOM_TYPES ||--o{ ROOMS : "defines"
ROOMS ||--o{ ROOM_AMENITIES : "equips"
AMENITIES ||--o{ ROOM_AMENITIES : "included_in"
ROOMS ||--o{ ROOM_IMAGES : "contains"
ROOMS ||--o{ BOOKINGS : "reserved_in"

BOOKINGS ||--|| PAYMENTS : "settled_by"
VOUCHERS ||--o{ BOOKINGS : "discounts"

@enduml
```

---

## 6. SƠ ĐỒ THÀNH PHẦN VÀ TRIỂN KHAI (COMPONENT & DEPLOYMENT - PLANTUML CHO DRAW.IO)

### 6.1. Sơ đồ thành phần hệ thống (Hình 3.26)
```plantuml
@startuml
skinparam defaultFontName "Segoe UI"
skinparam shadowing false
skinparam componentStyle uml2
skinparam packageStyle rect
skinparam roundcorner 4
skinparam arrowColor #1E293B

title Sơ đồ thành phần hệ thống SANG Homestay (Hình 3.26)

package "1. Client Tier (Trình duyệt người dùng)" as ClientTier {
    [Thymeleaf HTML5 Templates] as HTML
    [Bootstrap 5 + Custom Glassmorphism CSS] as CSS
    [Vanilla JS + Fetch API + WebSocket/EventSource] as JS
}

package "2. Presentation Layer (Spring MVC Controllers)" as PresLayer {
    [HomeController / RoomController] as HomeCtrl
    [AuthController (Spring Security)] as AuthCtrl
    [BookingController] as BookCtrl
    [ChatApiController (@RestController)] as ChatCtrl
    [AdminDashboardController / ReportController] as AdminCtrl
}

package "3. Business Logic Layer (Services)" as ServLayer {
    [UserService & CustomUserDetailsService] as AuthService
    [RoomService & HomestayService] as RoomService
    [BookingService & PricingEngine] as BookService
    [VipTierService] as VipService
    [GeminiAiService & FallbackEngine] as AiService
    [ReportExportService (Apache POI / OpenPDF)] as ReportService
}

package "4. Data Access Layer (Spring Data JPA)" as DataLayer {
    [UserRepository / RoleRepository] as UserRepo
    [RoomRepository / HomestayRepository] as RoomRepo
    [BookingRepository / PaymentRepository] as BookRepo
    [ChatHistoryRepository] as ChatRepo
}

cloud "5. External Integrations" as ExtLayer {
    [Google Gemini 1.5 Flash API] as GeminiAPI
    [VNPay Sandbox / VietQR Payment Gateway] as VNPayMock
    database "MySQL 8.0 Community Database" as MySQL_DB
}

' Inter-layer connections
ClientTier --> PresLayer : HTTP / AJAX Requests
PresLayer --> ServLayer : DTO / Service Calls
ServLayer --> DataLayer : Domain Entities / Repositories
DataLayer --> MySQL_DB : JDBC / SQL Queries
AiService --> GeminiAPI : REST API (JSON)
BookService --> VNPayMock : Payment Gateway API

@enduml
```

---

### 6.2. Sơ đồ triển khai hệ thống (Hình 3.27)
```plantuml
@startuml
skinparam defaultFontName "Segoe UI"
skinparam shadowing false
skinparam roundcorner 4
skinparam arrowColor #1E293B
left to right direction

title Sơ đồ triển khai hệ thống SANG Homestay (Hình 3.27)

node "Thiết bị người dùng\n(PC / Mobile / Tablet)" as ClientDevice {
    artifact "Trình duyệt Web\n(Chrome, Safari, Edge, Firefox)" as Browser
}

node "Máy chủ ứng dụng (Application Server)\nUbuntu Linux / Windows Server" as AppServer {
    frame "Reverse Proxy" as NginxFrame {
        component "Nginx Web Server\nPort: 80 / 443 (SSL/TLS Let's Encrypt)" as Nginx
    }
    
    frame "Java Virtual Machine (JVM 17 LTS)" as JVMFrame {
        component "Embedded Apache Tomcat 10.1\nPort: 8080" as Tomcat
        artifact "SANG Homestay Application\n(.jar / Spring Boot 3.x)" as AppJar
    }
}

node "Máy chủ cơ sở dữ liệu" as DBServer {
    database "MySQL Server 8.0.36\nPort: 3306 (InnoDB, utf8mb4)" as MySQL
}

cloud "Dịch vụ đám mây bên thứ ba (Third-party Cloud)" as CloudServices {
    component "Google Cloud Vertex / AI Studio\n(Gemini 1.5 Flash REST API)" as GoogleAI
    component "Cổng thanh toán điện tử\n(VNPay / VietQR Bank Host)" as PaymentGateway
}

Browser --> Nginx : HTTPS (Port 443)
Nginx --> Tomcat : Reverse Proxy HTTP (Port 8080)
Tomcat .. AppJar
AppJar --> MySQL : JDBC Connection Pool (HikariCP : 3306)
AppJar --> GoogleAI : REST API HTTPS (TLS 1.3)
AppJar --> PaymentGateway : HTTPS API Gateway

@enduml
```
