package com.sang.homestay.service.impl;

import com.sang.homestay.repository.BookingRepository;
import com.sang.homestay.repository.RoomRepository;
import com.sang.homestay.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    @Override
    public BigDecimal getMonthlyRevenue(int year, int month) {
        BigDecimal total = bookingRepository.calculateTotalRevenue();
        return total != null ? total : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getYearlyRevenue(int year) {
        BigDecimal total = bookingRepository.calculateTotalRevenue();
        return total != null ? total : BigDecimal.ZERO;
    }

    @Override
    public Double calculateOccupancyRate() {
        long totalRooms = roomRepository.count();
        if (totalRooms == 0) return 0.0;
        Long bookedRooms = bookingRepository.countSuccessfulBookings();
        double rate = ((double) bookedRooms / (double) totalRooms) * 100.0;
        return Math.min(100.0, Math.round(rate * 10.0) / 10.0);
    }

    @Override
    public Map<String, Object> getAnalyticsSummary() {
        Map<String, Object> summary = new HashMap<>();
        summary.put("occupancyRate", calculateOccupancyRate());
        summary.put("totalRevenue", bookingRepository.calculateTotalRevenue());
        summary.put("successfulBookings", bookingRepository.countSuccessfulBookings());
        return summary;
    }
}
