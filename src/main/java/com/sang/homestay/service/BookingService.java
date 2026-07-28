package com.sang.homestay.service;

import com.sang.homestay.entity.Booking;
import com.sang.homestay.entity.Payment;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    Booking createBooking(String username, Long roomId, LocalDate checkIn, LocalDate checkOut, Integer guests, String name, String email, String phone, String requests, String promotionCode);
    Booking createBooking(String username, Long roomId, LocalDate checkIn, LocalDate checkOut, Integer guests, String name, String email, String phone, String requests);
    Payment processPayment(Long bookingId, String paymentMethod);
    List<Booking> getBookingsByUsername(String username);
    Booking getBookingByCode(String bookingCode);
    Booking getBookingById(Long id);
    void cancelBooking(Long bookingId, String username);
    List<Booking> getAllBookings();
    List<Booking> getAllBookings(String sortOrder);
    void updateBookingStatus(Long id, String status);
}
