package com.sang.homestay.service;

import com.sang.homestay.entity.Booking;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class VipRankUpgradeIntegrationTest {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Kiểm tra hệ thống tự động nâng hạng VIP và kích hoạt gửi Mail khi đạt 5 đơn")
    void testVipUpgradeOnFifthBooking() {
        User user = userRepository.findByEmail("vumanhcuongret2k3@gmail.com").orElse(null);
        assertNotNull(user, "Tài khoản vumanhcuongret2k3@gmail.com phải tồn tại");

        System.out.println("\n=======================================================");
        System.out.println("=== TRƯỚC KHI THÊM ĐƠN THỨ 5 (KỊCH BẢN THỰC TẾ) ===");
        System.out.println("Username: " + user.getUsername());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Số lần đặt phòng: " + user.getBookingCount());
        System.out.println("Tổng chi tiêu tích lũy: " + user.getTotalSpent());
        System.out.println("Hạng thành viên ban đầu: " + user.getMemberRank());
        System.out.println("=======================================================\n");

        // Gọi đúng phương thức nghiệp vụ của hệ thống (system code) để tạo đơn thứ 5
        Booking fifthBooking = bookingService.createBooking(
                user.getUsername(),
                1L, // Room ID 1 (Deluxe Mountain View Suite)
                LocalDate.now().plusDays(15),
                LocalDate.now().plusDays(17),
                2,
                user.getFullName(),
                user.getEmail(),
                "0912345678",
                "Đơn đặt phòng thứ 5 - Kích hoạt tự động nâng hạng VIP Silver & Gửi Mail",
                null
        );

        assertNotNull(fifthBooking, "Đơn đặt phòng thứ 5 phải được hệ thống tạo thành công");

        // Lấy lại dữ liệu người dùng từ CSDL sau khi hệ thống tự xử lý
        User updatedUser = userRepository.findById(user.getId()).orElseThrow();

        System.out.println("\n=======================================================");
        System.out.println("=== KẾT QUẢ TỰ ĐỘNG XỬ LÝ BỞI HỆ THỐNG (SYSTEM CODE) ===");
        System.out.println("Số đơn đặt phòng mới: " + updatedUser.getBookingCount());
        System.out.println("Tổng chi tiêu mới: " + updatedUser.getTotalSpent());
        System.out.println("Hạng hội viên mới: " + updatedUser.getMemberRank());
        System.out.println("Danh hiệu VIP: " + updatedUser.getCalculatedRankTitle());
        System.out.println("Xác nhận trạng thái VIP: " + updatedUser.isVipQualified());
        System.out.println("=======================================================\n");

        assertEquals(5, updatedUser.getBookingCount(), "Số đơn đặt phòng trong CSDL phải bằng 5");
        assertEquals("SILVER", updatedUser.getMemberRank(), "Hạng thành viên phải được tự động chuyển sang SILVER");
        assertTrue(updatedUser.isVipQualified(), "Tài khoản phải chính thức đạt quyền lợi VIP");
    }
}
