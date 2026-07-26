# TÀI LIỆU SƠ ĐỒ HỆ THỐNG (SYSTEM DIAGRAMS)
## HỆ THỐNG ĐẶT THUÊ PHÒNG HOMESTAY KẾT HỢP AI TƯ VẤN (SANG HOMESTAY)

Tài liệu này tổng hợp toàn bộ các sơ đồ thiết kế hệ thống theo tiêu chuẩn UML và ERD, phục vụ quá trình phân tích, lập trình và thuyết minh đồ án tốt nghiệp.

---

## 1. SƠ ĐỒ USE CASE (USE CASE DIAGRAM)

Sơ đồ thể hiện tương tác giữa 3 tác nhân (**Guest**, **Customer**, **Admin**) với các chức năng chính của hệ thống SANG Homestay.

```mermaid
graph TD
    %% Actors
    Guest(("Khách (Guest)"))
    Customer(("Khách hàng (Customer)"))
    Admin(("Quản trị viên (Admin)"))

    %% Guest Use Cases
    subgraph System_Boundary["SANG Homestay System"]
        UC1["Xem Trang Chủ & SANG Identity"]
        UC2["Tìm Kiếm & Lọc Homestay"]
        UC3["Xem Chi Tiết Homestay & Phòng"]
        UC4["Đăng Ký Tài Khoản"]
        UC5["Tư Vấn Cùng AI Assistant"]

        %% Customer Use Cases
        UC6["Đăng Nhập / Đăng Xuất"]
        UC7["Quản Lý Hồ Sơ Cá Nhân"]
        UC8["Đặt Phòng Homestay"]
        UC9["Thanh Toán Mô Phỏng (VNPay Mock)"]
        UC10["Xem Lịch Sử & In Hóa Đơn"]
        UC11["Hủy Đơn Đặt Phòng"]
        UC12["Quản Lý Wishlist"]
        UC13["Đánh Giá & Chấm Điểm Sao"]

        %% Admin Use Cases
        UC14["Xem Dashboard & Thống Kê Doanh Thu"]
        UC15["Quản Lý Homestay & Phòng"]
        UC16["Quản Lý Tiện Nghi & Hình Ảnh"]
        UC17["Quản Lý Đơn Đặt Phòng & Thanh Toán"]
        UC18["Quản Lý Người Dùng & Phân Quyền"]
        UC19["Quản Lý Đánh Giá & Banner"]
        UC20["Cấu Hình System Prompt AI"]
    end

    %% Guest Relationships
    Guest --> UC1
    Guest --> UC2
    Guest --> UC3
    Guest --> UC4
    Guest --> UC5

    %% Customer Relationships
    Customer --> UC6
    Customer --> UC7
    Customer --> UC8
    Customer --> UC9
    Customer --> UC10
    Customer --> UC11
    Customer --> UC12
    Customer --> UC13
    Customer --> UC5

    %% Admin Relationships
    Admin --> UC6
    Admin --> UC14
    Admin --> UC15
    Admin --> UC16
    Admin --> UC17
    Admin --> UC18
    Admin --> UC19
    Admin --> UC20

    %% Includes & Extends
    UC8 -.->|includes| UC9
    UC10 -.->|extends| UC11
```

---

## 2. SƠ ĐỒ HOẠT ĐỘNG (ACTIVITY DIAGRAM)

### 2.1 Luồng hoạt động Đặt phòng & Thanh toán (Booking & Payment Workflow)

```mermaid
stateDiagram-v2
    [*] --> TimKiemHomestay: Nhập từ khóa / Lọc tiêu chí
    TimKiemHomestay --> XemChiTiet: Chọn Homestay ưng ý
    XemChiTiet --> ChonNgayVaPhong: Chọn ngày check-in/out & số lượng phòng
    ChonNgayVaPhong --> KiemTraKhaDung: Hệ thống kiểm tra lịch phòng trống

    state KiemTraKhaDung {
        [*] --> Checking
        Checking --> ConPhong: Phòng trống
        Checking --> HetPhong: Hết phòng
    }

    HetPhong --> XemChiTiet: Chọn ngày khác / Phòng khác
    ConPhong --> XacNhanThongTin: Điền thông tin người đặt

    XacNhanThongTin --> ThanhToan: Chọn phương thức thanh toán
    ThanhToan --> VNPayMockup: Thanh toán VNPay / Chuyển khoản
    VNPayMockup --> KetQuaThanhToan

    if (Thanh toán Thành công?) then
        --> TaoBookingPending: Tạo Đơn hàng (Status = CONFIRMED)
        TaoBookingPending --> GuiNotification: Hiển thị hóa đơn & Gửi thông báo
        GuiNotification --> [*]
    else
        --> HuyGiaoDich: Báo lỗi thanh toán thất bại
        HuyGiaoDich --> ThanhToan: Thử lại
    end
```

---

## 3. SƠ ĐỒ TRÌNH TỰ (SEQUENCE DIAGRAM)

### 3.1 Trình tự Tư vấn AI Assistant (AI Consultation Sequence)

```mermaid
sequenceDiagram
    autonumber
    actor Customer as Khách Hàng (Browser)
    participant Widget as AI Chat Widget (JS)
    participant Controller as ChatApiController
    participant Service as AiService
    participant Repo as ChatHistoryRepository
    participant Gemini as Google Gemini REST API / Rule-Engine
    participant DB as MySQL Database

    Customer->>Widget: Gửi câu hỏi ("Gợi ý homestay Đà Lạt giá < 2tr")
    Widget->>Controller: POST /api/chat (prompt, userId)
    Controller->>Service: processUserChat(prompt, userId)
    Service->>Repo: findRecentHistoryByUserId(userId)
    Repo->>DB: SELECT * FROM chat_history WHERE user_id = ...
    DB-->>Repo: Return History List
    Repo-->>Service: Return History List

    alt Gemini API Key Available
        Service->>Gemini: POST /v1beta/models/gemini-pro:generateContent
        Gemini-->>Service: Return AI Response text
    else API Key Missing / Internet Down
        Service->>Service: Call Fallback Rule-Based Engine (Search Database match)
    end

    Service->>Repo: saveChatHistory(userId, prompt, response)
    Repo->>DB: INSERT INTO chat_history & ai_logs
    Service-->>Controller: Return ChatResponseDTO
    Controller-->>Widget: HTTP 200 OK (JSON)
    Widget-->>Customer: Hiển thị tin nhắn trả lời & gợi ý homestay
```

---

## 4. SƠ ĐỒ LỚP (CLASS DIAGRAM)

Sơ đồ minh họa cấu trúc các Lớp chính trong kiến trúc Spring Boot (Entities & Core Services).

```mermaid
classDiagram
    class User {
        +Long id
        +String username
        +String email
        +String password
        +String fullName
        +String phone
        +String avatar
        +Boolean enabled
        +Set~Role~ roles
    }

    class Role {
        +Long id
        +String name
    }

    class Homestay {
        +Long id
        +String name
        +String slug
        +String description
        +String address
        +String city
        +Double ratingAvg
        +String mapUrl
        +Boolean active
        +List~Room~ rooms
    }

    class Room {
        +Long id
        +String roomNumber
        +String name
        +Double pricePerNight
        +Integer capacity
        +Boolean available
        +Homestay homestay
        +RoomType roomType
        +Set~Amenity~ amenities
    }

    class RoomType {
        +Long id
        +String name
        +String description
    }

    class Amenity {
        +Long id
        +String name
        +String iconClass
    }

    class Booking {
        +Long id
        +String bookingCode
        +LocalDate checkInDate
        +LocalDate checkOutDate
        +Double totalPrice
        +String status
        +User user
        +Payment payment
    }

    class Review {
        +Long id
        +Integer rating
        +String comment
        +LocalDateTime createdAt
        +User user
        +Homestay homestay
    }

    class ChatHistory {
        +Long id
        +String userMessage
        +String aiResponse
        +LocalDateTime timestamp
        +User user
    }

    User "1" -- "*" Role : has
    Homestay "1" *-- "*" Room : contains
    Room "*" -- "1" RoomType : belongs to
    Room "*" -- "*" Amenity : features
    User "1" -- "*" Booking : creates
    Booking "1" -- "1" Payment : has
    User "1" -- "*" Review : writes
    Homestay "1" -- "*" Review : receives
    User "1" -- "*" ChatHistory : engages
```

---

## 5. SƠ ĐỒ THỰC THỂ LIÊN KẾT ERD (ENTITY RELATIONSHIP DIAGRAM)

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : assigned
    USERS ||--o{ BOOKINGS : places
    USERS ||--o{ REVIEWS : writes
    USERS ||--o{ FAVORITES : marks
    USERS ||--o{ CHAT_HISTORY : engages
    HOMESTAYS ||--o{ ROOMS : has
    HOMESTAYS ||--o{ REVIEWS : receives
    HOMESTAYS ||--o{ FAVORITES : saved_in
    HOMESTAYS ||--o{ ROOM_IMAGES : contains
    ROOM_TYPES ||--o{ ROOMS : classifies
    ROOMS ||--o{ ROOM_AMENITIES : has
    AMENITIES ||--o{ ROOM_AMENITIES : feature_in
    BOOKINGS ||--o{ BOOKING_DETAILS : includes
    ROOMS ||--o{ BOOKING_DETAILS : booked_in
    BOOKINGS ||--|| PAYMENTS : settled_by

    USERS {
        bigint id PK
        varchar username
        varchar email
        varchar password
        varchar full_name
        varchar phone
        varchar avatar
        boolean enabled
        datetime created_at
    }

    ROLES {
        bigint id PK
        varchar name
    }

    HOMESTAYS {
        bigint id PK
        varchar name
        varchar slug
        text description
        varchar address
        varchar city
        decimal rating_avg
        varchar map_url
        boolean active
    }

    ROOMS {
        bigint id PK
        bigint homestay_id FK
        bigint room_type_id FK
        varchar room_number
        varchar name
        decimal price_per_night
        int capacity
        boolean available
    }

    BOOKINGS {
        bigint id PK
        varchar booking_code
        bigint user_id FK
        date check_in_date
        date check_out_date
        decimal total_price
        varchar status
        datetime created_at
    }

    PAYMENTS {
        bigint id PK
        bigint booking_id FK
        varchar transaction_no
        decimal amount
        varchar payment_method
        varchar payment_status
        datetime paid_at
    }

    REVIEWS {
        bigint id PK
        bigint user_id FK
        bigint homestay_id FK
        int rating
        text comment
        datetime created_at
    }

    CHAT_HISTORY {
        bigint id PK
        bigint user_id FK
        text user_message
        text ai_response
        datetime timestamp
    }
```
