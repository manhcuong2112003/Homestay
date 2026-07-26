package com.sang.homestay.controller;

import com.sang.homestay.entity.Booking;
import com.sang.homestay.entity.Payment;
import com.sang.homestay.service.BookingService;
import com.sang.homestay.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final ReviewService reviewService;

    @PostMapping("/new")
    public String createBooking(@AuthenticationPrincipal UserDetails userDetails,
                                @RequestParam("roomId") Long roomId,
                                @RequestParam("checkInDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
                                @RequestParam("checkOutDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut,
                                @RequestParam("numGuests") Integer numGuests,
                                @RequestParam("customerName") String name,
                                @RequestParam("customerEmail") String email,
                                @RequestParam("customerPhone") String phone,
                                @RequestParam(value = "specialRequests", required = false) String requests,
                                @RequestParam(value = "promotionCode", required = false) String promotionCode,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        try {
            Booking booking = bookingService.createBooking(userDetails.getUsername(), roomId, checkIn, checkOut, numGuests, name, email, phone, requests, promotionCode);
            return "redirect:/bookings/pay/" + booking.getId();
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/homestays";
        }
    }

    @GetMapping("/pay/{id}")
    public String showPaymentPage(@PathVariable("id") Long id, Model model) {
        Booking booking = bookingService.getBookingById(id);
        model.addAttribute("booking", booking);
        return "customer/payment";
    }

    @PostMapping("/pay/process")
    public String processPayment(@RequestParam("bookingId") Long bookingId,
                                 @RequestParam("paymentMethod") String paymentMethod,
                                 RedirectAttributes redirectAttributes) {
        Payment payment = bookingService.processPayment(bookingId, paymentMethod);
        redirectAttributes.addFlashAttribute("successMessage", "Thanh toán mô phỏng thành công! Mã giao dịch: " + payment.getTransactionNo());
        Booking booking = bookingService.getBookingById(bookingId);
        return "redirect:/bookings/invoice/" + booking.getBookingCode();
    }

    @GetMapping("/history")
    public String bookingHistory(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("bookings", bookingService.getBookingsByUsername(userDetails.getUsername()));
        return "customer/booking-history";
    }

    @GetMapping("/invoice/{code}")
    public String showInvoice(@PathVariable("code") String code, Model model) {
        Booking booking = bookingService.getBookingByCode(code);
        model.addAttribute("booking", booking);
        return "customer/invoice";
    }

    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable("id") Long id,
                                @AuthenticationPrincipal UserDetails userDetails,
                                RedirectAttributes redirectAttributes) {
        try {
            bookingService.cancelBooking(id, userDetails.getUsername());
            redirectAttributes.addFlashAttribute("successMessage", "Đã hủy đơn đặt phòng thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/bookings/history";
    }

    @PostMapping("/review/add")
    public String addReview(@AuthenticationPrincipal UserDetails userDetails,
                            @RequestParam("homestayId") Long homestayId,
                            @RequestParam(value = "bookingId", required = false) Long bookingId,
                            @RequestParam("rating") Integer rating,
                            @RequestParam("comment") String comment,
                            RedirectAttributes redirectAttributes) {
        try {
            reviewService.addReview(userDetails.getUsername(), homestayId, bookingId, rating, comment);
            redirectAttributes.addFlashAttribute("successMessage", "Cảm ơn bạn đã gửi đánh giá cho SANG Homestay!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/bookings/history";
    }
}
