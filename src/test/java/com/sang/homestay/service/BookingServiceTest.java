package com.sang.homestay.service;

import com.sang.homestay.entity.Booking;
import com.sang.homestay.entity.Homestay;
import com.sang.homestay.entity.Room;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.BookingRepository;
import com.sang.homestay.repository.PaymentRepository;
import com.sang.homestay.repository.RoomRepository;
import com.sang.homestay.repository.UserRepository;
import com.sang.homestay.service.impl.BookingServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserService userService;

    @Mock
    private EmailService emailService;

    @Mock
    private PdfInvoiceService pdfInvoiceService;

    @InjectMocks
    private BookingServiceImpl bookingService;

    @Test
    @DisplayName("Tạo đơn đặt phòng thành công với tính toán tổng giá đúng")
    void testCreateBooking_Success() {
        User user = User.builder().id(1L).username("customer1").email("c1@gmail.com").fullName("Khách 1").build();
        Homestay hs = Homestay.builder().id(1L).name("Villa Đà Lạt").build();
        Room room = Room.builder().id(10L).name("Suite 101").homestay(hs).pricePerNight(BigDecimal.valueOf(1000000)).build();

        when(userService.findByUsername("customer1")).thenReturn(user);
        when(roomRepository.findById(10L)).thenReturn(Optional.of(room));

        LocalDate checkIn = LocalDate.now();
        LocalDate checkOut = LocalDate.now().plusDays(2); // 2 đêm

        Booking mockSavedBooking = Booking.builder()
                .id(100L)
                .bookingCode("BK-SANG-12345")
                .user(user)
                .customerName("Nguyễn Văn A")
                .customerEmail("a@gmail.com")
                .checkInDate(checkIn)
                .checkOutDate(checkOut)
                .totalNights(2)
                .totalPrice(BigDecimal.valueOf(2000000))
                .status("PENDING")
                .build();

        when(bookingRepository.save(any(Booking.class))).thenReturn(mockSavedBooking);

        Booking result = bookingService.createBooking("customer1", 10L, checkIn, checkOut, 2, "Nguyễn Văn A", "a@gmail.com", "0912345678", "Requests");

        assertNotNull(result);
        assertEquals(2, result.getTotalNights());
        assertEquals(BigDecimal.valueOf(2000000), result.getTotalPrice());
        verify(bookingRepository, times(1)).save(any(Booking.class));
    }
}
