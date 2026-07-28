package com.sang.homestay.controller;

import com.sang.homestay.dto.RegisterDTO;
import com.sang.homestay.entity.*;
import com.sang.homestay.repository.*;
import com.sang.homestay.service.*;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.time.format.DateTimeFormatter;

import java.math.BigDecimal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import com.sang.homestay.security.CustomUserDetailsService;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final HomestayService homestayService;
    private final BookingService bookingService;
    private final ReviewService reviewService;
    private final RoomRepository roomRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final BookingRepository bookingRepository;
    private final RoomImageRepository roomImageRepository;
    private final EmailService emailService;
    private final PromotionService promotionService;
    private final ExcelExportService excelExportService;

    @Value("${app.upload.dir:src/main/resources/static/uploads}")
    private String uploadDir;

    @GetMapping
    public String dashboard(@RequestParam(value = "filterType", defaultValue = "month") String filterType,
                            @RequestParam(value = "startDate", required = false) String paramStartDateStr,
                            @RequestParam(value = "endDate", required = false) String paramEndDateStr,
                            Model model) {
        
        LocalDate paramStartDate = null;
        if (paramStartDateStr != null && !paramStartDateStr.isBlank()) {
            try {
                paramStartDate = LocalDate.parse(paramStartDateStr);
            } catch (Exception e) {}
        }
        
        LocalDate paramEndDate = null;
        if (paramEndDateStr != null && !paramEndDateStr.isBlank()) {
            try {
                paramEndDate = LocalDate.parse(paramEndDateStr);
            } catch (Exception e) {}
        }
        
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start;
        LocalDateTime end;

        if (paramStartDate != null) {
            start = paramStartDate.atStartOfDay();
        } else {
            // Default based on filterType
            if ("day".equals(filterType)) {
                start = now.minusDays(30).toLocalDate().atStartOfDay();
            } else if ("year".equals(filterType)) {
                start = now.minusYears(5).toLocalDate().atStartOfDay();
            } else {
                start = now.minusMonths(11).withDayOfMonth(1).toLocalDate().atStartOfDay(); // Default to last 12 months
            }
        }

        if (paramEndDate != null) {
            end = paramEndDate.plusDays(1).atStartOfDay();
        } else {
            end = now.plusDays(1).toLocalDate().atStartOfDay();
        }

        model.addAttribute("filterType", filterType);
        model.addAttribute("startDate", start.toLocalDate());
        model.addAttribute("endDate", end.minusDays(1).toLocalDate());

        List<Booking> filteredBookings = bookingRepository.findSuccessfulBookingsByDateRange(start, end);

        // Calculate KPIs based on the filtered period
        BigDecimal filteredRevenue = filteredBookings.stream().map(Booking::getTotalPrice).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        Integer filteredNights = filteredBookings.stream().map(Booking::getTotalNights).filter(Objects::nonNull).mapToInt(Integer::intValue).sum();
        BigDecimal filteredAdr = (filteredNights > 0) ? filteredRevenue.divide(new BigDecimal(filteredNights), 0, java.math.RoundingMode.HALF_UP) : BigDecimal.ZERO;
        
        // Group by Date for Chart
        Map<String, BigDecimal> groupedRevenue = new LinkedHashMap<>();
        DateTimeFormatter dtf;
        if ("day".equals(filterType)) {
            dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        } else if ("year".equals(filterType)) {
            dtf = DateTimeFormatter.ofPattern("yyyy");
        } else {
            dtf = DateTimeFormatter.ofPattern("yyyy-MM");
        }
        
        for (Booking b : filteredBookings) {
            if (b.getCreatedAt() != null && b.getTotalPrice() != null) {
                String key = b.getCreatedAt().format(dtf);
                groupedRevenue.merge(key, b.getTotalPrice(), BigDecimal::add);
            }
        }
        
        // Convert to sorted lists for Chart.js
        List<String> chartLabels = new ArrayList<>(groupedRevenue.keySet());
        Collections.sort(chartLabels);
        List<BigDecimal> chartData = new ArrayList<>();
        for (String label : chartLabels) {
            chartData.add(groupedRevenue.get(label));
        }

        Long newBookings = bookingRepository.countBookingsByStatusAndDateRange("CONFIRMED", start, end);
        Long cancelledBookings = bookingRepository.countBookingsByStatusAndDateRange("CANCELLED", start, end);

        model.addAttribute("filteredRevenue", filteredRevenue);
        model.addAttribute("filteredAdr", filteredAdr);
        
        // Provide the Chart data
        model.addAttribute("chartLabels", chartLabels);
        model.addAttribute("chartData", chartData);
        model.addAttribute("newBookings", newBookings != null ? newBookings : 0);
        model.addAttribute("cancelledBookings", cancelledBookings != null ? cancelledBookings : 0);

        // Static KPIs
        model.addAttribute("totalUsers", userService.getAllUsers().size());
        model.addAttribute("totalHomestays", homestayService.getAllHomestays().size());
        model.addAttribute("totalBookings", bookingService.getAllBookings().size());
        model.addAttribute("totalRevenueAllTime", bookingRepository.calculateTotalRevenue() != null ? bookingRepository.calculateTotalRevenue() : 0);

        Long occupiedRooms = roomRepository.countOccupiedRoomsToday(now.toLocalDate());
        Long totalRooms = (long) roomRepository.findAll().size();
        Long availableRooms = totalRooms - (occupiedRooms != null ? occupiedRooms : 0L);
        Double occupancyRate = totalRooms > 0 ? (occupiedRooms != null ? occupiedRooms.doubleValue() : 0.0) / totalRooms * 100 : 0.0;

        // Top Homestays by Booking Count
        Map<String, Long> topHomestaysCount = new HashMap<>();
        List<Homestay> allHomestays = homestayService.getAllHomestays();
        if (allHomestays != null) {
            for (Homestay hs : allHomestays) {
                if (hs.getName() != null) {
                    topHomestaysCount.put(hs.getName(), 0L);
                }
            }
        }

        for (Booking b : filteredBookings) {
            if (b.getDetails() != null) {
                Set<String> homestayNames = new HashSet<>();
                for (com.sang.homestay.entity.BookingDetail detail : b.getDetails()) {
                    if (detail.getRoom() != null && detail.getRoom().getHomestay() != null) {
                        homestayNames.add(detail.getRoom().getHomestay().getName());
                    }
                }
                for (String hsName : homestayNames) {
                    topHomestaysCount.put(hsName, topHomestaysCount.getOrDefault(hsName, 0L) + 1);
                }
            }
        }
        
        List<Map.Entry<String, Long>> sortedHomestays = new ArrayList<>(topHomestaysCount.entrySet());
        sortedHomestays.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        
        List<String> topHomestayLabels = new ArrayList<>();
        List<Long> topHomestayData = new ArrayList<>();
        for (int i = 0; i < sortedHomestays.size(); i++) {
            topHomestayLabels.add(sortedHomestays.get(i).getKey());
            topHomestayData.add(sortedHomestays.get(i).getValue());
        }

        model.addAttribute("topHomestayLabels", topHomestayLabels);
        model.addAttribute("topHomestayData", topHomestayData);

        List<Booking> todayCheckInOut = bookingRepository.findCheckInOutToday(now.toLocalDate());

        model.addAttribute("availableRooms", availableRooms);
        model.addAttribute("occupancyRate", occupancyRate);
        model.addAttribute("todayCheckInOut", todayCheckInOut);

        return "admin/dashboard";
    }

    // ==========================================
    // STAFF MANAGEMENT (Quản lý Nhân Viên & Quản Trị Viên)
    // ==========================================
    @GetMapping("/staffs")
    public String listStaffs(@RequestParam(value = "roleFilter", required = false) String roleFilter,
                             Authentication authentication, Model model) {
        List<User> allUsers = userService.getAllUsers();
        List<User> staffsAndAdmins = allUsers.stream()
                .filter(u -> u.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_STAFF") || r.getName().equals("ROLE_ADMIN")))
                .filter(u -> {
                    if ("ADMIN".equalsIgnoreCase(roleFilter)) {
                        return u.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_ADMIN"));
                    } else if ("STAFF".equalsIgnoreCase(roleFilter)) {
                        return u.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_STAFF")) && 
                               u.getRoles().stream().noneMatch(r -> r.getName().equals("ROLE_ADMIN"));
                    }
                    return true;
                })
                .collect(Collectors.toList());

        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ADMIN"));

        model.addAttribute("staffs", staffsAndAdmins);
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("roleFilter", roleFilter != null ? roleFilter : "");
        return "admin/staffs";
    }

    @GetMapping("/staffs/new")
    public String newStaffForm(Model model) {
        model.addAttribute("staffDTO", new RegisterDTO());
        return "admin/staff-form";
    }

    @PostMapping("/staffs/save")
    public String saveStaff(@ModelAttribute("staffDTO") RegisterDTO dto,
                            @RequestParam(value = "roleName", defaultValue = "ROLE_STAFF") String roleName,
                            RedirectAttributes redirectAttributes) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            redirectAttributes.addFlashAttribute("errorMessage", "Tên đăng nhập '" + dto.getUsername() + "' đã tồn tại!");
            return "redirect:/admin/staffs/new";
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            redirectAttributes.addFlashAttribute("errorMessage", "Email '" + dto.getEmail() + "' đã tồn tại!");
            return "redirect:/admin/staffs/new";
        }

        Set<Role> roles = new HashSet<>();
        if ("ROLE_ADMIN".equalsIgnoreCase(roleName)) {
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ADMIN").build()));
            roles.add(adminRole);
        } else {
            Role staffRole = roleRepository.findByName("ROLE_STAFF")
                    .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_STAFF").build()));
            roles.add(staffRole);
        }

        User staff = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .password(passwordEncoder.encode(dto.getPassword()))
                .enabled(true)
                .oauth2Provider("LOCAL")
                .roles(roles)
                .avatar("/images/avatars/default-avatar.png")
                .build();

        userRepository.save(staff);
        String roleText = "ROLE_ADMIN".equalsIgnoreCase(roleName) ? "Quản Trị Viên (Admin)" : "Nhân Viên (Staff)";
        redirectAttributes.addFlashAttribute("successMessage", "Thêm tài khoản '" + staff.getUsername() + "' với vai trò " + roleText + " thành công!");
        return "redirect:/admin/staffs";
    }

    @PostMapping("/staffs/toggle-role/{id}")
    public String toggleStaffRole(@PathVariable("id") Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ADMIN"));
        if (!isAdmin) {
            redirectAttributes.addFlashAttribute("errorMessage", "Chỉ Quản Trị Viên (Admin) mới có quyền đổi vai trò tài khoản!");
            return "redirect:/admin/staffs";
        }

        User user = userService.getUserById(id);
        if (authentication != null && user.getUsername().equalsIgnoreCase(authentication.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "Bạn không thể tự chuyển đổi vai trò Admin của chính tài khoản đang đăng nhập!");
            return "redirect:/admin/staffs";
        }

        boolean hasAdminRole = user.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_ADMIN"));
        Set<Role> newRoles = new HashSet<>();


        if (hasAdminRole) {
            Role staffRole = roleRepository.findByName("ROLE_STAFF")
                    .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_STAFF").build()));
            newRoles.add(staffRole);
            user.setRoles(newRoles);
            userRepository.save(user);
            redirectAttributes.addFlashAttribute("successMessage", "Đã chuyển tài khoản '" + user.getUsername() + "' sang vai trò Nhân Viên (ROLE_STAFF) thành công!");
        } else {
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ADMIN").build()));
            newRoles.add(adminRole);
            user.setRoles(newRoles);
            userRepository.save(user);
            redirectAttributes.addFlashAttribute("successMessage", "Đã nâng cấp tài khoản '" + user.getUsername() + "' lên vai trò Quản Trị Viên (ROLE_ADMIN) thành công!");
        }

        return "redirect:/admin/staffs";
    }

    @PostMapping("/staffs/reset-password")
    public String resetStaffPassword(@RequestParam("userId") Long userId,
                                     @RequestParam(value = "newPassword", required = false) String newPassword,
                                     Authentication authentication,
                                     RedirectAttributes redirectAttributes) {
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ADMIN"));
        if (!isAdmin) {
            redirectAttributes.addFlashAttribute("errorMessage", "Chỉ Quản Trị Viên (Admin) mới có quyền đổi mật khẩu cho tài khoản!");
            return "redirect:/admin/staffs";
        }

        User user = userService.getUserById(userId);

        String rawPassword = (newPassword != null && !newPassword.isBlank()) ? newPassword.trim() : UUID.randomUUID().toString().substring(0, 8);
        user.setPassword(passwordEncoder.encode(rawPassword));
        userRepository.save(user);

        try {
            emailService.sendAdminPasswordChangedEmail(user.getEmail(), user.getFullName(), rawPassword);
            redirectAttributes.addFlashAttribute("successMessage", "Đã đổi mật khẩu cho tài khoản '" + user.getUsername() + "' thành công! Mật khẩu mới (" + rawPassword + ") đã được gửi trực tiếp tới email '" + user.getEmail() + "'.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("successMessage", "Đã cập nhật mật khẩu mới cho tài khoản '" + user.getUsername() + "' thành công!");
        }

        return "redirect:/admin/staffs";
    }

    private final CustomUserDetailsService userDetailsService;

    @ModelAttribute("currentUser")
    public User populateCurrentUser(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated() && !authentication.getName().equals("anonymousUser")) {
            return userRepository.findByUsername(authentication.getName())
                    .orElseGet(() -> userRepository.findByEmail(authentication.getName()).orElse(null));
        }
        return null;
    }

    @PostMapping("/profile/update-self")
    public String updateSelfProfile(@RequestParam("fullName") String fullName,
                                    @RequestParam("username") String username,
                                    @RequestParam("phone") String phone,
                                    @RequestParam(value = "avatarFile", required = false) MultipartFile avatarFile,
                                    @RequestParam(value = "currentPassword", required = false) String currentPassword,
                                    @RequestParam(value = "newPassword", required = false) String newPassword,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User currentUser = userRepository.findByUsername(authentication.getName())
                .orElseGet(() -> userRepository.findByEmail(authentication.getName()).orElse(null));

        if (currentUser == null) {
            return "redirect:/login";
        }

        // Check if username changed and is taken by someone else
        if (!currentUser.getUsername().equalsIgnoreCase(username) && userRepository.existsByUsername(username)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Tên đăng nhập '" + username + "' đã được sử dụng bởi tài khoản khác!");
            return "redirect:/admin";
        }

        currentUser.setFullName(fullName);
        currentUser.setUsername(username);
        currentUser.setPhone(phone);

        // Upload avatar image if provided
        if (avatarFile != null && !avatarFile.isEmpty()) {
            try {
                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                String filename = UUID.randomUUID().toString() + "_" + avatarFile.getOriginalFilename();
                Path filePath = uploadPath.resolve(filename);
                Files.copy(avatarFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                currentUser.setAvatar("/uploads/" + filename);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Password change logic
        if (newPassword != null && !newPassword.isBlank()) {
            if (currentPassword == null || currentPassword.isBlank() || !passwordEncoder.matches(currentPassword, currentUser.getPassword())) {
                redirectAttributes.addFlashAttribute("errorMessage", "Mật khẩu hiện tại không chính xác! Không thể thay đổi mật khẩu mới.");
                return "redirect:/admin";
            }
            currentUser.setPassword(passwordEncoder.encode(newPassword.trim()));
        }

        userRepository.save(currentUser);

        // If username changed, update SecurityContext authentication
        var userDetails = userDetailsService.loadUserByUsername(currentUser.getUsername());
        var newAuth = new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities());
        org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(newAuth);

        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thông tin cá nhân thành công!");
        return "redirect:/admin";
    }

    @PostMapping("/staffs/delete/{id}")
    public String deleteStaff(@PathVariable("id") Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ADMIN"));
        if (!isAdmin) {
            redirectAttributes.addFlashAttribute("errorMessage", "Chỉ Quản Trị Viên (Admin) mới có quyền xóa tài khoản!");
            return "redirect:/admin/staffs";
        }

        User user = userService.getUserById(id);
        if (authentication != null && user.getUsername().equalsIgnoreCase(authentication.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "Bạn không thể xóa chính tài khoản Admin đang đăng nhập của bản thân!");
            return "redirect:/admin/staffs";
        }

        userRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa tài khoản '" + user.getUsername() + "' (" + user.getFullName() + ") thành công!");
        return "redirect:/admin/staffs";
    }

    // ==========================================
    // USER MANAGEMENT
    // ==========================================
    @GetMapping("/users")
    public String listUsers(@RequestParam(value = "vipFilter", required = false) String vipFilter, Model model) {
        List<User> customersOnly = userService.getAllUsers().stream()
                .filter(u -> u.getRoles().stream()
                        .noneMatch(r -> "ROLE_ADMIN".equals(r.getName()) || "ROLE_STAFF".equals(r.getName())))
                .collect(Collectors.toList());

        if (vipFilter != null && !vipFilter.isBlank()) {
            if ("VIP".equalsIgnoreCase(vipFilter)) {
                customersOnly = customersOnly.stream().filter(User::isVipQualified).collect(Collectors.toList());
            } else if ("MEMBER".equalsIgnoreCase(vipFilter)) {
                customersOnly = customersOnly.stream().filter(u -> !u.isVipQualified()).collect(Collectors.toList());
            } else {
                customersOnly = customersOnly.stream()
                        .filter(u -> vipFilter.equalsIgnoreCase(u.getCalculatedRankCode()))
                        .collect(Collectors.toList());
            }
        }

        model.addAttribute("users", customersOnly);
        model.addAttribute("vipFilter", vipFilter != null ? vipFilter : "");
        return "admin/users";
    }

    @GetMapping("/users/{id}/bookings-json")
    @ResponseBody
    public List<Map<String, Object>> getUserBookingsJson(@PathVariable("id") Long userId) {
        List<Booking> list = bookingRepository.findByUserIdOrderByCreatedAtDesc(userId);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Booking b : list) {
            Map<String, Object> map = new HashMap<>();
            map.put("bookingCode", b.getBookingCode());
            map.put("checkIn", b.getCheckInDate() != null ? b.getCheckInDate().toString() : "");
            map.put("checkOut", b.getCheckOutDate() != null ? b.getCheckOutDate().toString() : "");
            map.put("nights", b.getTotalNights());
            map.put("totalPrice", b.getTotalPrice() != null ? String.format("%,.0f VNĐ", b.getTotalPrice()) : "0 VNĐ");
            map.put("status", b.getStatus());
            result.add(map);
        }
        return result;
    }

    @PostMapping("/users/toggle/{id}")
    public String toggleUser(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        userService.toggleUserStatus(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã cập nhật trạng thái người dùng!");
        return "redirect:/admin/users";
    }

    // ==========================================
    // HOMESTAY MANAGEMENT
    // ==========================================
    @GetMapping("/homestays")
    public String listHomestays(@RequestParam(value = "keyword", required = false) String keyword,
                                @RequestParam(value = "city", required = false) String city,
                                @RequestParam(value = "roomTypeId", required = false) Long roomTypeId,
                                @RequestParam(value = "priceRange", required = false) String priceRange,
                                Model model) {
        String cleanKeyword = (keyword != null && !keyword.isBlank()) ? keyword.trim() : null;
        String cleanCity = (city != null && !city.isBlank()) ? city.trim() : null;

        BigDecimal minPrice = null;
        BigDecimal maxPrice = null;
        if ("under2".equalsIgnoreCase(priceRange)) {
            maxPrice = new BigDecimal(2000000);
        } else if ("2to5".equalsIgnoreCase(priceRange)) {
            minPrice = new BigDecimal(2000000);
            maxPrice = new BigDecimal(5000000);
        } else if ("over5".equalsIgnoreCase(priceRange)) {
            minPrice = new BigDecimal(5000000);
        }

        Pageable pageable = PageRequest.of(0, 1000, Sort.by(Sort.Direction.DESC, "ratingAvg"));
        Page<Homestay> pageRes = homestayService.searchHomestaysFiltered(cleanKeyword, cleanCity, roomTypeId, minPrice, maxPrice, pageable);

        model.addAttribute("homestays", pageRes.getContent());
        model.addAttribute("roomTypes", roomTypeRepository.findAll());
        model.addAttribute("keyword", keyword != null ? keyword : "");
        model.addAttribute("city", city != null ? city : "");
        model.addAttribute("roomTypeId", roomTypeId);
        model.addAttribute("priceRange", priceRange != null ? priceRange : "");
        return "admin/homestays";
    }

    @GetMapping("/homestays/new")
    public String newHomestayForm(Model model) {
        model.addAttribute("homestay", new Homestay());
        return "admin/homestay-form";
    }

    @PostMapping("/homestays/save")
    public String saveHomestay(@ModelAttribute("homestay") Homestay homestay, RedirectAttributes redirectAttributes) {
        if (homestay.getSlug() == null || homestay.getSlug().isBlank()) {
            homestay.setSlug("homestay-" + System.currentTimeMillis());
        }
        if (homestay.getFeaturedImage() == null || homestay.getFeaturedImage().isBlank()) {
            homestay.setFeaturedImage("/images/homestays/homestay-dalat-1.jpg");
        }
        homestayService.saveHomestay(homestay);
        redirectAttributes.addFlashAttribute("successMessage", "Lưu Homestay thành công!");
        return "redirect:/admin/homestays";
    }

    @GetMapping("/homestays/edit/{id}")
    public String editHomestayForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("homestay", homestayService.getHomestayById(id));
        return "admin/homestay-form";
    }

    @PostMapping("/homestays/delete/{id}")
    public String deleteHomestay(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        homestayService.deleteHomestay(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa Homestay!");
        return "redirect:/admin/homestays";
    }

    // ==========================================
    // ROOMS MANAGEMENT
    // ==========================================
    @GetMapping("/rooms")
    public String listRooms(@RequestParam(value = "keyword", required = false) String keyword,
                            @RequestParam(value = "city", required = false) String city,
                            @RequestParam(value = "roomTypeId", required = false) Long roomTypeId,
                            @RequestParam(value = "priceRange", required = false) String priceRange,
                            Model model) {
        List<Room> allRooms = roomRepository.findAll();

        BigDecimal minPrice = null;
        BigDecimal maxPrice = null;
        if ("under2".equalsIgnoreCase(priceRange)) {
            maxPrice = new BigDecimal(2000000);
        } else if ("2to5".equalsIgnoreCase(priceRange)) {
            minPrice = new BigDecimal(2000000);
            maxPrice = new BigDecimal(5000000);
        } else if ("over5".equalsIgnoreCase(priceRange)) {
            minPrice = new BigDecimal(5000000);
        }

        BigDecimal finalMinPrice = minPrice;
        BigDecimal finalMaxPrice = maxPrice;
        String cleanKeyword = (keyword != null && !keyword.isBlank()) ? keyword.trim().toLowerCase() : null;
        String cleanCity = (city != null && !city.isBlank()) ? city.trim().toLowerCase() : null;

        List<Room> filteredRooms = allRooms.stream().filter(r -> {
            if (cleanKeyword != null) {
                boolean matchKeyword = (r.getName() != null && r.getName().toLowerCase().contains(cleanKeyword))
                        || (r.getRoomNumber() != null && r.getRoomNumber().toLowerCase().contains(cleanKeyword))
                        || (r.getHomestay() != null && r.getHomestay().getName() != null && r.getHomestay().getName().toLowerCase().contains(cleanKeyword));
                if (!matchKeyword) return false;
            }
            if (cleanCity != null) {
                if (r.getHomestay() == null || r.getHomestay().getCity() == null || !r.getHomestay().getCity().equalsIgnoreCase(cleanCity)) {
                    return false;
                }
            }
            if (roomTypeId != null) {
                if (r.getRoomType() == null || !r.getRoomType().getId().equals(roomTypeId)) {
                    return false;
                }
            }
            if (finalMinPrice != null && (r.getPricePerNight() == null || r.getPricePerNight().compareTo(finalMinPrice) < 0)) {
                return false;
            }
            if (finalMaxPrice != null && (r.getPricePerNight() == null || r.getPricePerNight().compareTo(finalMaxPrice) > 0)) {
                return false;
            }
            return true;
        }).collect(Collectors.toList());

        LocalDate today = LocalDate.now();
        for (Room r : allRooms) {
            r.setCurrentlyOccupied(roomRepository.isRoomOccupiedToday(r.getId(), today));
        }

        model.addAttribute("rooms", filteredRooms);
        model.addAttribute("roomTypes", roomTypeRepository.findAll());
        model.addAttribute("keyword", keyword != null ? keyword : "");
        model.addAttribute("city", city != null ? city : "");
        model.addAttribute("roomTypeId", roomTypeId);
        model.addAttribute("priceRange", priceRange != null ? priceRange : "");
        return "admin/rooms";
    }

    @GetMapping("/rooms/new")
    public String newRoomForm(Model model) {
        model.addAttribute("room", new Room());
        model.addAttribute("homestays", homestayService.getAllHomestays());
        model.addAttribute("roomTypes", roomTypeRepository.findAll());
        return "admin/room-form";
    }

    @PostMapping("/rooms/save")
    public String saveRoom(@ModelAttribute("room") Room room,
                           @RequestParam(value = "imageUrl", required = false) String imageUrl,
                           @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                           RedirectAttributes redirectAttributes) {
        Room savedRoom = roomRepository.save(room);

        String finalImageUrl = null;
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path uploadPath = Paths.get(uploadDir, "rooms");
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                finalImageUrl = "/uploads/rooms/" + fileName;
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (imageUrl != null && !imageUrl.isBlank()) {
            finalImageUrl = imageUrl;
        } else {
            finalImageUrl = "/images/rooms/room-dalat-1.jpg";
        }

        if (finalImageUrl != null) {
            RoomImage roomImage = RoomImage.builder()
                    .room(savedRoom)
                    .homestay(savedRoom.getHomestay())
                    .imageUrl(finalImageUrl)
                    .isPrimary(true)
                    .build();
            roomImageRepository.save(roomImage);
        }

        redirectAttributes.addFlashAttribute("successMessage", "Lưu thông tin phòng và hình ảnh thành công!");
        return "redirect:/admin/rooms";
    }

    // ==========================================
    // BOOKINGS MANAGEMENT
    // ==========================================
    @GetMapping("/bookings")
    public String listBookings(
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "sortOrder", required = false, defaultValue = "newest") String sortOrder,
            Model model) {
        List<Booking> list = bookingService.getAllBookings(sortOrder);

        if (status != null && !status.isBlank()) {
            list = list.stream()
                    .filter(b -> status.equalsIgnoreCase(b.getStatus()))
                    .collect(Collectors.toList());
        }

        if (keyword != null && !keyword.isBlank()) {
            String kw = keyword.toLowerCase().trim();
            list = list.stream().filter(b -> {
                boolean matchCode = b.getBookingCode() != null && b.getBookingCode().toLowerCase().contains(kw);
                boolean matchName = b.getCustomerName() != null && b.getCustomerName().toLowerCase().contains(kw);
                boolean matchEmail = b.getCustomerEmail() != null && b.getCustomerEmail().toLowerCase().contains(kw);
                boolean matchPhone = b.getCustomerPhone() != null && b.getCustomerPhone().toLowerCase().contains(kw);

                boolean matchRoom = false;
                if (b.getDetails() != null) {
                    matchRoom = b.getDetails().stream().anyMatch(d -> d.getRoom() != null && (
                            (d.getRoom().getRoomNumber() != null && d.getRoom().getRoomNumber().toLowerCase().contains(kw)) ||
                            (d.getRoom().getName() != null && d.getRoom().getName().toLowerCase().contains(kw)) ||
                            (d.getRoom().getHomestay() != null && d.getRoom().getHomestay().getName() != null && d.getRoom().getHomestay().getName().toLowerCase().contains(kw))
                    ));
                }
                return matchCode || matchName || matchEmail || matchPhone || matchRoom;
            }).collect(Collectors.toList());
        }

        model.addAttribute("bookings", list);
        model.addAttribute("statusFilter", status != null ? status : "");
        model.addAttribute("keyword", keyword != null ? keyword : "");
        model.addAttribute("sortOrder", sortOrder);
        return "admin/bookings";
    }

    @PostMapping("/bookings/status/{id}")
    public String updateBookingStatus(@PathVariable("id") Long id, @RequestParam("status") String status, RedirectAttributes redirectAttributes) {
        bookingService.updateBookingStatus(id, status);
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật trạng thái đơn đặt phòng thành công!");
        return "redirect:/admin/bookings";
    }

    @PostMapping("/bookings/bulk-status")
    public String bulkUpdateBookingStatus(
            @RequestParam(value = "bookingIds", required = false) List<Long> bookingIds,
            @RequestParam("bulkStatus") String bulkStatus,
            RedirectAttributes redirectAttributes) {
        if (bookingIds == null || bookingIds.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Vui lòng chọn ít nhất 1 đơn đặt phòng để thực hiện thao tác hàng loạt!");
            return "redirect:/admin/bookings";
        }

        int count = 0;
        for (Long id : bookingIds) {
            try {
                bookingService.updateBookingStatus(id, bulkStatus);
                count++;
            } catch (Exception e) {
                // skip if failed
            }
        }

        redirectAttributes.addFlashAttribute("successMessage", "Đã cập nhật đồng thời trạng thái '" + bulkStatus + "' cho " + count + " đơn đặt phòng thành công!");
        return "redirect:/admin/bookings";
    }

    // ==========================================
    // REVIEWS MANAGEMENT
    // ==========================================
    @GetMapping("/reviews")
    public String listReviews(Model model) {
        model.addAttribute("reviews", reviewService.getAllReviews());
        return "admin/reviews";
    }

    @PostMapping("/reviews/delete/{id}")
    public String deleteReview(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        reviewService.deleteReview(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa đánh giá!");
        return "redirect:/admin/reviews";
    }

    // ==========================================
    // EXPORT FILE FEATURES (Excel/CSV với UTF-8 BOM)
    // ==========================================
    @GetMapping("/export/excel-all")
    public void exportAllExcel(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=SangHomestay_Report_All.xlsx");
        excelExportService.exportAllDataToExcel(response);
    }

    @GetMapping("/export/dashboard")
    public void exportDashboard(HttpServletResponse response) throws IOException {
        setupCsvHeader(response, "Baocao_DoanhThu_SangHomestay.csv");
        PrintWriter w = response.getWriter();
        w.write('\uFEFF'); // UTF-8 BOM
        w.println("BÁO CÁO TỔNG QUAN DOANH THU & ĐẶT PHÒNG SANG HOMESTAY");
        w.println("Thời gian xuất report:," + new Date());
        w.println();
        w.println("Tổng số khách hàng," + userService.getAllUsers().size());
        w.println("Tổng số Homestay," + homestayService.getAllHomestays().size());
        w.println("Tổng số đơn đặt phòng," + bookingService.getAllBookings().size());
        w.println("Tổng doanh thu (VNĐ)," + (bookingRepository.calculateTotalRevenue() != null ? bookingRepository.calculateTotalRevenue() : 0));
        w.println();
        w.println("Mã Đặt Phòng,Khách Hàng,Email,Số Điện Thoại,Ngày Nhận,Ngày Trả,Tổng Tiền (VNĐ),Trạng Thái");
        for (Booking b : bookingService.getAllBookings()) {
            w.println(String.format("\"%s\",\"%s\",\"%s\",\"%s\",%s,%s,%.0f,\"%s\"",
                    b.getBookingCode(), b.getCustomerName(), b.getCustomerEmail(), b.getCustomerPhone(),
                    b.getCheckInDate(), b.getCheckOutDate(), b.getTotalPrice(), b.getStatus()));
        }
    }

    @GetMapping("/export/homestays")
    public void exportHomestays(HttpServletResponse response) throws IOException {
        setupCsvHeader(response, "DanhSach_Homestays.csv");
        PrintWriter w = response.getWriter();
        w.write('\uFEFF');
        w.println("DANH SÁCH HOMESTAY SANG HOMESTAY");
        w.println("ID,Tên Homestay,Thành Phố,Địa Chỉ,Tiêu Đề");
        for (Homestay h : homestayService.getAllHomestays()) {
            w.println(String.format("%d,\"%s\",\"%s\",\"%s\",\"%s\"",
                    h.getId(), h.getName(), h.getCity(), h.getAddress(), h.getHeadline()));
        }
    }

    @GetMapping("/export/rooms")
    public void exportRooms(HttpServletResponse response) throws IOException {
        setupCsvHeader(response, "DanhSach_Phong.csv");
        PrintWriter w = response.getWriter();
        w.write('\uFEFF');
        w.println("DANH SÁCH PHÒNG SANG HOMESTAY");
        w.println("ID,Mã Phòng,Tên Phòng,Homestay,Giá/Đêm (VNĐ),Sức Chứa,Trạng Thái");
        for (Room r : roomRepository.findAll()) {
            w.println(String.format("%d,\"%s\",\"%s\",\"%s\",%.0f,%d,\"%s\"",
                    r.getId(), r.getRoomNumber(), r.getName(),
                    r.getHomestay() != null ? r.getHomestay().getName() : "N/A",
                    r.getPricePerNight(), r.getCapacity(),
                    r.getAvailable() ? "Còn trống" : "Đã đặt"));
        }
    }

    @GetMapping("/export/bookings")
    public void exportBookings(HttpServletResponse response) throws IOException {
        setupCsvHeader(response, "DanhSach_DonDatPhong.csv");
        PrintWriter w = response.getWriter();
        w.write('\uFEFF');
        w.println("DANH SÁCH ĐƠN ĐẶT PHÒNG SANG HOMESTAY");
        w.println("ID,Mã Đặt Phòng,Tên Khách Hàng,Email,Số Điện Thoại,Ngày Nhận,Ngày Trả,Tổng Tiền (VNĐ),Trạng Thái");
        for (Booking b : bookingService.getAllBookings()) {
            w.println(String.format("%d,\"%s\",\"%s\",\"%s\",\"%s\",%s,%s,%.0f,\"%s\"",
                    b.getId(), b.getBookingCode(), b.getCustomerName(), b.getCustomerEmail(), b.getCustomerPhone(),
                    b.getCheckInDate(), b.getCheckOutDate(), b.getTotalPrice(), b.getStatus()));
        }
    }

    @GetMapping("/export/users")
    public void exportUsers(HttpServletResponse response) throws IOException {
        setupCsvHeader(response, "DanhSach_NguoiDung_NhanVien.csv");
        PrintWriter w = response.getWriter();
        w.write('\uFEFF');
        w.println("DANH SÁCH NGUỜI DÙNG VÀ NHÂN VIÊN");
        w.println("ID,Tên Đăng Nhập,Họ và Tên,Email,Số Điện Thoại,Quyền Hạn,Trạng Thái");
        for (User u : userService.getAllUsers()) {
            String rolesStr = u.getRoles().stream().map(Role::getName).collect(Collectors.joining("; "));
            w.println(String.format("%d,\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\"",
                    u.getId(), u.getUsername(), u.getFullName(), u.getEmail(),
                    u.getPhone() != null ? u.getPhone() : "N/A",
                    rolesStr, u.getEnabled() ? "Hoạt động" : "Khóa"));
        }
    }

    @GetMapping("/export/reviews")
    public void exportReviews(HttpServletResponse response) throws IOException {
        setupCsvHeader(response, "DanhSach_DanhGia.csv");
        PrintWriter w = response.getWriter();
        w.write('\uFEFF');
        w.println("DANH SÁCH ĐÁNH GIÁ KHÁCH HÀNG");
        w.println("ID,Tên Khách Hàng,Homestay,Điểm Đánh Giá,Nội Dung,Ngày Tạo");
        for (Review r : reviewService.getAllReviews()) {
            w.println(String.format("%d,\"%s\",\"%s\",%d,\"%s\",%s",
                    r.getId(),
                    r.getUser() != null ? r.getUser().getFullName() : "N/A",
                    r.getHomestay() != null ? r.getHomestay().getName() : "N/A",
                    r.getRating(), r.getComment(), r.getCreatedAt()));
        }
    }

    // ==========================================
    // PROMOTION MANAGEMENT (Quản Lý Khuyến Mãi)
    // ==========================================
    @GetMapping("/promotions")
    public String listPromotions(@RequestParam(value = "targetAudience", required = false) String targetAudience, Model model) {
        List<Promotion> allPromos = promotionService.getAllPromotions();
        if (targetAudience != null && !targetAudience.isBlank()) {
            allPromos = allPromos.stream()
                    .filter(p -> targetAudience.equalsIgnoreCase(p.getTargetAudience()))
                    .collect(Collectors.toList());
        }
        model.addAttribute("promotions", allPromos);
        model.addAttribute("targetAudience", targetAudience != null ? targetAudience : "");
        return "admin/promotions";
    }

    @GetMapping("/promotions/new")
    public String newPromotionForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "admin/promotion-form";
    }

    @PostMapping("/promotions/save")
    public String savePromotion(@ModelAttribute("promotion") Promotion promotion,
                                @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                                RedirectAttributes redirectAttributes) {
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                String filename = "promo_" + UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path filePath = uploadPath.resolve(filename);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                promotion.setBannerImage("/uploads/" + filename);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (promotion.getBannerImage() == null || promotion.getBannerImage().isBlank()) {
            promotion.setBannerImage("/images/banners/hero-banner-main.png");
        }

        promotionService.savePromotion(promotion);
        redirectAttributes.addFlashAttribute("successMessage", "Lưu chương trình khuyến mãi thành công!");
        return "redirect:/admin/promotions";
    }

    @GetMapping("/promotions/edit/{id}")
    public String editPromotionForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("promotion", promotionService.getPromotionById(id));
        return "admin/promotion-form";
    }

    @PostMapping("/promotions/toggle/{id}")
    public String togglePromotion(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        promotionService.togglePromotionStatus(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã cập nhật trạng thái chương trình khuyến mãi!");
        return "redirect:/admin/promotions";
    }

    @PostMapping("/promotions/delete/{id}")
    public String deletePromotion(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        promotionService.deletePromotion(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa chương trình khuyến mãi!");
        return "redirect:/admin/promotions";
    }

    private void setupCsvHeader(HttpServletResponse response, String filename) {
        response.setContentType("text/csv; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");
    }
}
