package com.sang.homestay.service.impl;

import com.sang.homestay.entity.*;
import com.sang.homestay.repository.*;
import com.sang.homestay.service.BookingService;
import com.sang.homestay.service.EmailService;
import com.sang.homestay.service.PdfInvoiceService;
import com.sang.homestay.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final PromotionRepository promotionRepository;
    private final EmailService emailService;
    private final PdfInvoiceService pdfInvoiceService;

    @Override
    @Transactional
    public Booking createBooking(String username, Long roomId, LocalDate checkIn, LocalDate checkOut, Integer guests, String name, String email, String phone, String requests) {
        return createBooking(username, roomId, checkIn, checkOut, guests, name, email, phone, requests, null);
    }

    @Override
    @Transactional
    public Booking createBooking(String username, Long roomId, LocalDate checkIn, LocalDate checkOut, Integer guests, String name, String email, String phone, String requests, String promotionCode) {
        User user = userService.findByUsername(username);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Phòng không tồn tại với ID: " + roomId));

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights <= 0) {
            throw new IllegalArgumentException("Ngày Check-out phải sau ngày Check-in ít nhất 1 đêm!");
        }

        BigDecimal originalPrice = room.getPricePerNight().multiply(BigDecimal.valueOf(nights));
        BigDecimal totalPrice = originalPrice;
        Integer discountPercent = 0;
        BigDecimal discountAmount = BigDecimal.ZERO;
        String validPromoCode = null;

        if (promotionCode != null && !promotionCode.isBlank()) {
            Promotion promo = promotionRepository.findByCode(promotionCode.trim().toUpperCase()).orElse(null);
            if (promo != null && promo.isActive()) {
                // Enforce VIP Voucher Privilege Check
                if ("VIP_ONLY".equalsIgnoreCase(promo.getTargetAudience())) {
                    if (user == null || !user.isVipQualified()) {
                        throw new IllegalArgumentException("Mã giảm giá " + promo.getCode() + " (" + promo.getTitle() + ") chỉ dành riêng cho Khách Hàng Thân Thiết (VIP)!");
                    }
                }

                discountPercent = promo.getDiscountPercent() != null ? promo.getDiscountPercent() : 0;
                if (discountPercent > 0) {
                    discountAmount = originalPrice.multiply(BigDecimal.valueOf(discountPercent)).divide(BigDecimal.valueOf(100), 0, java.math.RoundingMode.HALF_UP);
                    totalPrice = originalPrice.subtract(discountAmount);
                    if (totalPrice.compareTo(BigDecimal.ZERO) < 0) totalPrice = BigDecimal.ZERO;
                    validPromoCode = promo.getCode();
                }
            }
        }

        String code = "BK-SANG-" + System.currentTimeMillis() % 1000000;

        Booking booking = Booking.builder()
                .bookingCode(code)
                .user(user)
                .customerName(name)
                .customerEmail(email)
                .customerPhone(phone)
                .checkInDate(checkIn)
                .checkOutDate(checkOut)
                .numGuests(guests)
                .totalNights((int) nights)
                .originalPrice(originalPrice)
                .promotionCode(validPromoCode)
                .discountPercent(discountPercent)
                .discountAmount(discountAmount)
                .totalPrice(totalPrice)
                .specialRequests(requests)
                .status("PENDING")
                .build();

        BookingDetail detail = BookingDetail.builder()
                .booking(booking)
                .room(room)
                .pricePerNight(room.getPricePerNight())
                .subtotal(originalPrice)
                .build();

        booking.setDetails(Collections.singletonList(detail));
        Booking savedBooking = bookingRepository.save(booking);

        // Check & update user booking stats
        if (user != null) {
            String oldRank = user.getMemberRank();
            List<Booking> userBookings = bookingRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
            int realCount = userBookings.size();
            user.setBookingCount(realCount);

            String calculatedRank = user.getCalculatedRankCode();
            user.setMemberRank(calculatedRank);

            // Send rank up email if rank upgraded or reached 5 bookings
            if (realCount >= 5 || !calculatedRank.equals(oldRank) || (!"SILVER".equals(oldRank) && !"GOLD".equals(oldRank) && !"DIAMOND".equals(oldRank) && user.isVipQualified())) {
                emailService.sendVipUpgradeEmail(user.getEmail(), user.getFullName(), user.getCalculatedRankTitle());
            }
            userRepository.save(user);
        }

        // Generate PDF Invoice
        byte[] pdfBytes = pdfInvoiceService.generateBookingInvoicePdf(savedBooking);

        // Send Email to Customer with PDF Attachment
        emailService.sendBookingConfirmationWithPdf(savedBooking, pdfBytes);

        // Send Notification Email to Admin vincent.hym.3@gmail.com
        String promoInfo = (validPromoCode != null) ? " (Áp dụng Voucher " + validPromoCode + " - Giảm " + discountPercent + "% = -" + String.format("%,.0f VNĐ", discountAmount) + ")" : "";
        emailService.sendAdminNotificationEmail(
                "Đơn đặt phòng mới - " + savedBooking.getBookingCode(),
                "<p>Có đơn đặt phòng mới trên hệ thống:</p><ul>" +
                        "<li><b>Mã đặt phòng:</b> " + savedBooking.getBookingCode() + "</li>" +
                        "<li><b>Khách hàng:</b> " + savedBooking.getCustomerName() + " (" + savedBooking.getCustomerEmail() + ")</li>" +
                        "<li><b>Phòng:</b> " + room.getName() + " - " + room.getHomestay().getName() + "</li>" +
                        "<li><b>Thời gian:</b> " + savedBooking.getCheckInDate() + " đến " + savedBooking.getCheckOutDate() + " (" + savedBooking.getTotalNights() + " đêm)</li>" +
                        "<li><b>Giá gốc:</b> " + String.format("%,.0f VNĐ", originalPrice) + "</li>" +
                        "<li><b>Tổng thanh toán:</b> " + String.format("%,.0f VNĐ", totalPrice) + promoInfo + "</li>" +
                        "</ul>"
        );

        return savedBooking;
    }

    @Override
    @Transactional
    public Payment processPayment(Long bookingId, String paymentMethod) {
        return processPayment(bookingId, paymentMethod, "TXN-" + System.currentTimeMillis());
    }

    @Transactional
    public Payment processPayment(Long bookingId, String paymentMethod, String transactionId) {
        Booking booking = getBookingById(bookingId);
        if ("CONFIRMED".equals(booking.getStatus()) || "COMPLETED".equals(booking.getStatus())) {
            throw new IllegalStateException("Đơn hàng này đã được xác nhận thanh toán trước đó!");
        }

        Payment payment = Payment.builder()
                .booking(booking)
                .amount(booking.getTotalPrice())
                .paymentMethod(paymentMethod)
                .transactionNo(transactionId != null ? transactionId : "TXN-" + System.currentTimeMillis())
                .paymentStatus("PAID")
                .paidAt(LocalDateTime.now())
                .build();

        booking.setStatus("CONFIRMED");
        bookingRepository.save(booking);

        // Update Customer Loyalty Stats & VIP Membership Upgrade
        User bookingUser = booking.getUser();
        if (bookingUser != null) {
            String oldRank = bookingUser.getMemberRank();
            List<Booking> userBookings = bookingRepository.findByUserIdOrderByCreatedAtDesc(bookingUser.getId());
            int realCount = userBookings.size();
            bookingUser.setBookingCount(realCount);
            
            BigDecimal totalSpent = userBookings.stream()
                    .filter(b -> "CONFIRMED".equalsIgnoreCase(b.getStatus()) || "COMPLETED".equalsIgnoreCase(b.getStatus()))
                    .map(Booking::getTotalPrice)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            bookingUser.setTotalSpent(totalSpent);
            bookingUser.setLoyaltyPoints(totalSpent.divide(new BigDecimal(100000), 0, java.math.RoundingMode.DOWN).intValue());

            String newRank = bookingUser.getCalculatedRankCode();
            bookingUser.setMemberRank(newRank);

            if (realCount >= 5 || !newRank.equals(oldRank) || (!"SILVER".equals(oldRank) && !"GOLD".equals(oldRank) && !"DIAMOND".equals(oldRank) && bookingUser.isVipQualified())) {
                emailService.sendVipUpgradeEmail(bookingUser.getEmail(), bookingUser.getFullName(), bookingUser.getCalculatedRankTitle());
            }
            userRepository.save(bookingUser);
        }

        return paymentRepository.save(payment);
    }

    @Override
    public List<Booking> getBookingsByUsername(String username) {
        User user = userService.findByUsername(username);
        return bookingRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
    }

    @Override
    public Booking getBookingByCode(String bookingCode) {
        return bookingRepository.findByBookingCode(bookingCode)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn hàng với mã: " + bookingCode));
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn hàng với ID: " + id));
    }

    @Override
    @Transactional
    public void cancelBooking(Long bookingId, String username) {
        Booking booking = getBookingById(bookingId);
        if (!booking.getUser().getUsername().equals(username)) {
            throw new IllegalStateException("Bạn không có quyền hủy đơn đặt phòng này!");
        }
        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);

        // Sync count
        User user = booking.getUser();
        if (user != null) {
            List<Booking> userBookings = bookingRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
            user.setBookingCount(userBookings.size());
            userRepository.save(user);
        }

        // Send Notification Email to Admin vincent.hym.3@gmail.com
        emailService.sendAdminNotificationEmail(
                "Đơn đặt phòng đã bị HỦY - " + booking.getBookingCode(),
                "<p>Khách hàng đã hủy đơn đặt phòng:</p><ul>" +
                        "<li><b>Mã đơn:</b> " + booking.getBookingCode() + "</li>" +
                        "<li><b>Khách hàng:</b> " + booking.getCustomerName() + " (" + booking.getCustomerEmail() + ")</li>" +
                        "<li><b>Số tiền hoàn/trả:</b> " + String.format("%,.0f VNĐ", booking.getTotalPrice()) + "</li>" +
                        "</ul>"
        );
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public List<Booking> getAllBookings(String sortOrder) {
        if ("newest".equalsIgnoreCase(sortOrder)) {
            return bookingRepository.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "createdAt"));
        } else {
            return bookingRepository.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.ASC, "createdAt"));
        }
    }

    @Override
    @Transactional
    public void updateBookingStatus(Long id, String status) {
        Booking booking = getBookingById(id);

        LocalDate today = LocalDate.now();
        // Business Rule: Check-in date in the future
        if (booking.getCheckInDate() != null && booking.getCheckInDate().isAfter(today)) {
            if ("COMPLETED".equalsIgnoreCase(status) || "CHECKED_IN".equalsIgnoreCase(status)) {
                throw new IllegalArgumentException("Không thể chuyển đơn mã " + booking.getBookingCode() + " sang trạng thái '" + status + "' vì ngày nhận phòng (" + booking.getCheckInDate() + ") ở trong tương lai!");
            }
        }

        booking.setStatus(status);
        bookingRepository.save(booking);

        User user = booking.getUser();
        if (user != null) {
            String oldRank = user.getMemberRank();
            List<Booking> userBookings = bookingRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
            int realCount = userBookings.size();
            user.setBookingCount(realCount);

            BigDecimal totalSpent = userBookings.stream()
                    .filter(b -> "CONFIRMED".equalsIgnoreCase(b.getStatus()) || "COMPLETED".equalsIgnoreCase(b.getStatus()))
                    .map(Booking::getTotalPrice)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            user.setTotalSpent(totalSpent);
            user.setLoyaltyPoints(totalSpent.divide(new BigDecimal(100000), 0, java.math.RoundingMode.DOWN).intValue());

            String newRank = user.getCalculatedRankCode();
            user.setMemberRank(newRank);

            if (realCount >= 5 || !newRank.equals(oldRank) || (!"SILVER".equals(oldRank) && !"GOLD".equals(oldRank) && !"DIAMOND".equals(oldRank) && user.isVipQualified())) {
                emailService.sendVipUpgradeEmail(user.getEmail(), user.getFullName(), user.getCalculatedRankTitle());
            }
            userRepository.save(user);
        }

        // Send Notification Email to Admin vincent.hym.3@gmail.com
        emailService.sendAdminNotificationEmail(
                "Cập nhật trạng thái đơn đặt phòng - " + booking.getBookingCode(),
                "<p>Trạng thái đơn hàng " + booking.getBookingCode() + " đã được chuyển sang: <b>" + status + "</b></p>"
        );
    }
}
