package com.sang.homestay.service;

import java.math.BigDecimal;
import java.util.Map;

public interface ReportService {
    BigDecimal getMonthlyRevenue(int year, int month);
    BigDecimal getYearlyRevenue(int year);
    Double calculateOccupancyRate();
    Map<String, Object> getAnalyticsSummary();
}
