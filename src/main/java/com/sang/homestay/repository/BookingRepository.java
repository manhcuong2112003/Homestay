package com.sang.homestay.repository;

import com.sang.homestay.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingCode(String bookingCode);
    List<Booking> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    @Query("SELECT SUM(b.totalPrice) FROM Booking b WHERE b.status = 'CONFIRMED' OR b.status = 'COMPLETED'")
    BigDecimal calculateTotalRevenue();

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.status = 'CONFIRMED' OR b.status = 'COMPLETED'")
    Long countSuccessfulBookings();

    @Query("SELECT SUM(b.totalPrice) FROM Booking b WHERE (b.status = 'CONFIRMED' OR b.status = 'COMPLETED') AND b.createdAt >= :startDate AND b.createdAt < :endDate")
    BigDecimal calculateTotalRevenueByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT SUM(b.totalNights) FROM Booking b WHERE (b.status = 'CONFIRMED' OR b.status = 'COMPLETED') AND b.createdAt >= :startDate AND b.createdAt < :endDate")
    Integer sumTotalNightsByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT b.bookingChannel, SUM(b.totalPrice) FROM Booking b WHERE (b.status = 'CONFIRMED' OR b.status = 'COMPLETED') GROUP BY b.bookingChannel")
    List<Object[]> getRevenueByChannel();
    
    @Query("SELECT COUNT(b) FROM Booking b WHERE b.status = :status AND b.createdAt >= :startDate AND b.createdAt < :endDate")
    Long countBookingsByStatusAndDateRange(@Param("status") String status, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT b FROM Booking b WHERE (b.checkInDate = :date OR b.checkOutDate = :date) AND b.status IN ('CONFIRMED', 'COMPLETED') ORDER BY b.checkInDate ASC")
    List<Booking> findCheckInOutToday(@Param("date") LocalDate date);

    @Query("SELECT b FROM Booking b WHERE b.status IN ('CONFIRMED', 'COMPLETED') AND b.createdAt >= :startDate AND b.createdAt <= :endDate ORDER BY b.createdAt ASC")
    List<Booking> findSuccessfulBookingsByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
