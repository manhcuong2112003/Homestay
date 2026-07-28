package com.sang.homestay.service;

import com.sang.homestay.entity.*;
import com.sang.homestay.repository.BookingRepository;
import com.sang.homestay.repository.RoomRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExcelExportService {

    private final UserService userService;
    private final HomestayService homestayService;
    private final BookingService bookingService;
    private final ReviewService reviewService;
    private final PromotionService promotionService;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public ExcelExportService(UserService userService, HomestayService homestayService, BookingService bookingService, ReviewService reviewService, PromotionService promotionService, RoomRepository roomRepository, BookingRepository bookingRepository) {
        this.userService = userService;
        this.homestayService = homestayService;
        this.bookingService = bookingService;
        this.reviewService = reviewService;
        this.promotionService = promotionService;
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
    }

    public void exportAllDataToExcel(HttpServletResponse response) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            
            // Sheet 1: Dashboard Thong Ke
            Sheet dashboardSheet = workbook.createSheet("Dashboard Thong Ke");
            createDashboardSheet(dashboardSheet);

            // Sheet 2: Quản Lý Nhân Viên
            Sheet staffSheet = workbook.createSheet("Quản Lý Nhân Viên");
            createStaffSheet(staffSheet, userService.getAllUsers());

            // Sheet 3: Quản Lý Homestay
            Sheet homestaySheet = workbook.createSheet("Quản Lý Homestay");
            createHomestaySheet(homestaySheet, homestayService.getAllHomestays());

            // Sheet 4: Quản Lý Phòng
            Sheet roomSheet = workbook.createSheet("Quản Lý Phòng");
            createRoomSheet(roomSheet, roomRepository.findAll());

            // Sheet 5: Quản Lý Bookings
            Sheet bookingSheet = workbook.createSheet("Quản Lý Bookings");
            createBookingSheet(bookingSheet, bookingService.getAllBookings());

            // Sheet 6: Quản Lý Khách Hàng
            Sheet customerSheet = workbook.createSheet("Quản Lý Khách Hàng");
            createCustomerSheet(customerSheet, userService.getAllUsers());

            // Sheet 7: Quản Lý Đánh Giá
            Sheet reviewSheet = workbook.createSheet("Quản Lý Đánh Giá");
            createReviewSheet(reviewSheet, reviewService.getAllReviews());

            // Sheet 8: Quản Lý Khuyến Mãi
            Sheet promotionSheet = workbook.createSheet("Quản Lý Khuyến Mãi");
            createPromotionSheet(promotionSheet, promotionService.getAllPromotions());

            // Write to response
            workbook.write(response.getOutputStream());
        }
    }

    private void createDashboardSheet(Sheet sheet) {
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("Chỉ số");
        row.createCell(1).setCellValue("Giá trị");

        sheet.createRow(1).createCell(0).setCellValue("Tổng Khách Hàng");
        sheet.getRow(1).createCell(1).setCellValue(userService.getAllUsers().size());

        sheet.createRow(2).createCell(0).setCellValue("Homestay Vận Hành");
        sheet.getRow(2).createCell(1).setCellValue(homestayService.getAllHomestays().size());

        sheet.createRow(3).createCell(0).setCellValue("Tổng Đơn Booking");
        sheet.getRow(3).createCell(1).setCellValue(bookingService.getAllBookings().size());

        sheet.createRow(4).createCell(0).setCellValue("Tổng Doanh Thu");
        Object totalRev = bookingRepository.calculateTotalRevenue();
        sheet.getRow(4).createCell(1).setCellValue(totalRev != null ? totalRev.toString() : "0");
    }

    private void createStaffSheet(Sheet sheet, List<User> users) {
        List<User> staffsAndAdmins = users.stream()
                .filter(u -> u.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_STAFF") || r.getName().equals("ROLE_ADMIN")))
                .collect(Collectors.toList());
        
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Username");
        header.createCell(2).setCellValue("Họ tên");
        header.createCell(3).setCellValue("Email");
        header.createCell(4).setCellValue("Vai trò");

        int rowNum = 1;
        for (User u : staffsAndAdmins) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(u.getId());
            row.createCell(1).setCellValue(u.getUsername());
            row.createCell(2).setCellValue(u.getFullName());
            row.createCell(3).setCellValue(u.getEmail());
            row.createCell(4).setCellValue(u.getRoles().stream().map(Role::getName).collect(Collectors.joining(", ")));
        }
    }
    
    private void createCustomerSheet(Sheet sheet, List<User> users) {
        List<User> customers = users.stream()
                .filter(u -> u.getRoles().stream().noneMatch(r -> r.getName().equals("ROLE_STAFF") || r.getName().equals("ROLE_ADMIN")))
                .collect(Collectors.toList());
        
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Họ tên");
        header.createCell(2).setCellValue("Email");
        header.createCell(3).setCellValue("SĐT");
        header.createCell(4).setCellValue("Hạng");

        int rowNum = 1;
        for (User u : customers) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(u.getId());
            row.createCell(1).setCellValue(u.getFullName());
            row.createCell(2).setCellValue(u.getEmail());
            row.createCell(3).setCellValue(u.getPhone());
            row.createCell(4).setCellValue(u.getMemberRank());
        }
    }

    private void createHomestaySheet(Sheet sheet, List<Homestay> homestays) {
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Tên Homestay");
        header.createCell(2).setCellValue("Thành phố");
        header.createCell(3).setCellValue("Địa chỉ");

        int rowNum = 1;
        for (Homestay h : homestays) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(h.getId());
            row.createCell(1).setCellValue(h.getName());
            row.createCell(2).setCellValue(h.getCity());
            row.createCell(3).setCellValue(h.getAddress());
        }
    }

    private void createRoomSheet(Sheet sheet, List<Room> rooms) {
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Số phòng");
        header.createCell(2).setCellValue("Homestay");
        header.createCell(3).setCellValue("Giá/đêm");

        int rowNum = 1;
        for (Room r : rooms) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(r.getId());
            row.createCell(1).setCellValue(r.getRoomNumber());
            row.createCell(2).setCellValue(r.getHomestay() != null ? r.getHomestay().getName() : "");
            row.createCell(3).setCellValue(r.getPricePerNight() != null ? r.getPricePerNight().doubleValue() : 0.0);
        }
    }

    private void createBookingSheet(Sheet sheet, List<Booking> bookings) {
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Mã Booking");
        header.createCell(2).setCellValue("Khách hàng");
        header.createCell(3).setCellValue("Tổng tiền");
        header.createCell(4).setCellValue("Trạng thái");

        int rowNum = 1;
        for (Booking b : bookings) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(b.getId());
            row.createCell(1).setCellValue(b.getBookingCode());
            row.createCell(2).setCellValue(b.getCustomerName());
            row.createCell(3).setCellValue(b.getTotalPrice() != null ? b.getTotalPrice().doubleValue() : 0.0);
            row.createCell(4).setCellValue(b.getStatus());
        }
    }

    private void createReviewSheet(Sheet sheet, List<Review> reviews) {
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Homestay");
        header.createCell(2).setCellValue("Khách hàng");
        header.createCell(3).setCellValue("Điểm");
        header.createCell(4).setCellValue("Nội dung");

        int rowNum = 1;
        for (Review r : reviews) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(r.getId());
            row.createCell(1).setCellValue(r.getHomestay() != null ? r.getHomestay().getName() : "");
            row.createCell(2).setCellValue(r.getUser() != null ? r.getUser().getFullName() : "");
            row.createCell(3).setCellValue(r.getRating());
            row.createCell(4).setCellValue(r.getComment());
        }
    }

    private void createPromotionSheet(Sheet sheet, List<Promotion> promotions) {
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Mã KM");
        header.createCell(2).setCellValue("Tên KM");
        header.createCell(3).setCellValue("Giảm (%)");
        header.createCell(4).setCellValue("Hết hạn");

        int rowNum = 1;
        for (Promotion p : promotions) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(p.getId());
            row.createCell(1).setCellValue(p.getCode());
            row.createCell(2).setCellValue(p.getTitle());
            row.createCell(3).setCellValue(p.getDiscountPercent());
            row.createCell(4).setCellValue(p.getEndDate() != null ? p.getEndDate().toString() : "");
        }
    }
}
