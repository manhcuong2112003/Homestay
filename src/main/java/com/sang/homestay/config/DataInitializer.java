package com.sang.homestay.config;

import com.sang.homestay.entity.*;
import com.sang.homestay.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final HomestayRepository homestayRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;
    private final PromotionRepository promotionRepository;
    private final ReviewRepository reviewRepository;

    @Override
    @org.springframework.transaction.annotation.Transactional
    public void run(String... args) throws Exception {
        // 1. Ensure Roles Exist
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ADMIN").build()));

        Role customerRole = roleRepository.findByName("ROLE_CUSTOMER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_CUSTOMER").build()));

        String encodedPassword = passwordEncoder.encode("password123");

        // 2. Ensure System Admins Exist
        User admin = userRepository.findByUsername("admin").orElse(null);
        if (admin == null) {
            admin = User.builder()
                    .username("admin")
                    .email("admin@sanghomestay.vn")
                    .password(encodedPassword)
                    .fullName("Quản Trị Viên SANG")
                    .phone("0901234567")
                    .avatar("/images/avatars/admin.png")
                    .enabled(true)
                    .roles(new HashSet<>(Collections.singleton(adminRole)))
                    .build();
            userRepository.save(admin);
        } else {
            admin.setPassword(encodedPassword);
            admin.setRoles(new HashSet<>(Collections.singleton(adminRole)));
            userRepository.save(admin);
        }

        User vincentAdmin = userRepository.findByEmail("vincent.hym.3@gmail.com").orElse(null);
        if (vincentAdmin == null) {
            vincentAdmin = User.builder()
                    .username("vincent_admin")
                    .email("vincent.hym.3@gmail.com")
                    .password(encodedPassword)
                    .fullName("Vincent Admin SANG")
                    .phone("0988776655")
                    .avatar("/images/avatars/admin.png")
                    .enabled(true)
                    .roles(new HashSet<>(Collections.singleton(adminRole)))
                    .build();
            userRepository.save(vincentAdmin);
        } else {
            vincentAdmin.setPassword(encodedPassword);
            vincentAdmin.setRoles(new HashSet<>(Collections.singleton(adminRole)));
            userRepository.save(vincentAdmin);
        }

        // Ensure Staff manhcuong2112003@gmail.com exists with ROLE_STAFF
        Role staffRole = roleRepository.findByName("ROLE_STAFF")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_STAFF").build()));
        User cuongStaff = userRepository.findByEmail("manhcuong2112003@gmail.com").orElse(null);
        if (cuongStaff == null) {
            cuongStaff = User.builder()
                    .username("manhcuong_staff")
                    .email("manhcuong2112003@gmail.com")
                    .password(encodedPassword)
                    .fullName("Nguyễn Mạnh Cường")
                    .phone("0987654321")
                    .avatar("/images/avatars/user1.png")
                    .enabled(true)
                    .roles(new HashSet<>(Collections.singleton(staffRole)))
                    .build();
            userRepository.save(cuongStaff);
        } else {
            cuongStaff.setRoles(new HashSet<>(Collections.singleton(staffRole)));
            userRepository.save(cuongStaff);
        }

        // Cleanup any users with duplicate/multiple roles (Admin is Admin, Staff is Staff)
        for (User u : userRepository.findAll()) {
            boolean hasAdmin = u.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_ADMIN"));
            boolean hasStaff = u.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_STAFF"));
            if (hasAdmin) {
                u.setRoles(new HashSet<>(Collections.singleton(adminRole)));
                userRepository.save(u);
            } else if (hasStaff) {
                u.setRoles(new HashSet<>(Collections.singleton(staffRole)));
                userRepository.save(u);
            }
        }

        // 3. Create or update Customer 1 - 5 Accounts
        User c1 = createOrUpdateCustomer("customer1", "nguyen.van.a@gmail.com", "Nguyễn Văn A", "0912345678", customerRole, encodedPassword);
        User c2 = createOrUpdateCustomer("customer2", "tran.thi.b@gmail.com", "Trần Thị B", "0923456789", customerRole, encodedPassword);
        User c3 = createOrUpdateCustomer("customer3", "le.van.c@gmail.com", "Lê Văn C", "0934567890", customerRole, encodedPassword);
        User c4 = createOrUpdateCustomer("customer4", "pham.minh.d@gmail.com", "Phạm Minh D", "0945678901", customerRole, encodedPassword);
        User c5 = createOrUpdateCustomer("customer5", "hoang.anh.e@gmail.com", "Hoàng Anh E", "0956789012", customerRole, encodedPassword);

        // 4. Ensure New Homestays Exist (Nha Trang, Hội An, Ninh Bình)
        ensureNewHomestays();

        // 5. Ensure all Homestays have a valid working Google Maps Embed URL
        for (Homestay h : homestayRepository.findAll()) {
            if (h.getMapUrl() == null || h.getMapUrl().isBlank() || !h.getMapUrl().contains("embed")) {
                String searchAddress = (h.getName() + " " + h.getAddress() + " " + h.getCity()).replace(" ", "+");
                h.setMapUrl("https://maps.google.com/maps?q=" + searchAddress + "&t=&z=14&ie=UTF8&iwloc=&output=embed");
                homestayRepository.save(h);
            }
        }

        // Sanitize existing room numbers to remove Vietnamese accents
        for (Room rm : roomRepository.findAll()) {
            if (rm.getRoomNumber() != null) {
                String cleanNum = removeAccents(rm.getRoomNumber()).toUpperCase().replaceAll("[^A-Z0-9-]", "");
                if (!cleanNum.equals(rm.getRoomNumber())) {
                    rm.setRoomNumber(cleanNum);
                    roomRepository.save(rm);
                }
            }
        }

        User cVincent = userRepository.findByEmail("trailangnguyen2k3@gmail.com").orElse(null);
        if (cVincent == null) {
            cVincent = User.builder()
                    .username("trailangnguyen2k3")
                    .email("trailangnguyen2k3@gmail.com")
                    .password(encodedPassword)
                    .fullName("Vincent Vu")
                    .phone("0945678901")
                    .avatar("/images/avatars/user2.png")
                    .enabled(true)
                    .roles(new HashSet<>(Collections.singleton(customerRole)))
                    .build();
            cVincent = userRepository.save(cVincent);
        } else {
            cVincent.setFullName("Vincent Vu");
            cVincent.setUsername("trailangnguyen2k3");
            cVincent = userRepository.save(cVincent);
        }

        User cCuong = userRepository.findByEmail("vmc211.hym@gmail.com").orElse(null);
        if (cCuong == null) {
            cCuong = User.builder()
                    .username("vmc211.hym_ffc0")
                    .email("vmc211.hym@gmail.com")
                    .password(encodedPassword)
                    .fullName("Cường Vũ")
                    .phone("0988776655")
                    .avatar("/images/avatars/user1.png")
                    .enabled(true)
                    .roles(new HashSet<>(Collections.singleton(customerRole)))
                    .build();
            cCuong = userRepository.save(cCuong);
        } else {
            cCuong.setFullName("Cường Vũ");
            cCuong.setUsername("vmc211.hym_ffc0");
            cCuong = userRepository.save(cCuong);
        }

        // 6. Assign confirmed Bookings for every single Customer Account matching their target counts
        List<Room> allRooms = roomRepository.findAll();
        if (!allRooms.isEmpty()) {
            seedBookingsForUser(c1, 12, allRooms);
            seedBookingsForUser(c2, 6, allRooms);
            seedBookingsForUser(c3, 22, allRooms);
            seedBookingsForUser(c4, 5, allRooms);
            seedBookingsForUser(c5, 1, allRooms);
            seedBookingsForUser(cVincent, 4, allRooms);
            seedBookingsForUser(cCuong, 4, allRooms);

            syncCustomerLoyaltyStats(c1);
            syncCustomerLoyaltyStats(c2);
            syncCustomerLoyaltyStats(c3);
            syncCustomerLoyaltyStats(c4);
            syncCustomerLoyaltyStats(c5);
            syncCustomerLoyaltyStats(cVincent);
            syncCustomerLoyaltyStats(cCuong);
        }

        // 7. Seed Sample Promotions if empty
        if (promotionRepository.count() == 0) {
            promotionRepository.save(Promotion.builder()
                    .title("ƯU ĐÃI CHÀO HÈ 2026 - GIẢM 20% DÀNH CHO VILLA NHA TRANG & ĐÀ LẠT")
                    .code("SANGSUMMER20")
                    .discountPercent(20)
                    .description("Tận hưởng kỳ nghỉ dưỡng thiên đường cùng gia đình và người thân với ưu đãi giảm 20% cho tất cả booking đặt phòng từ 2 đêm trở lên.")
                    .bannerImage("/images/promotions/promo_summer_2026.png")
                    .startDate(LocalDate.now().minusDays(5))
                    .endDate(LocalDate.now().plusMonths(3))
                    .active(true)
                    .build());

            promotionRepository.save(Promotion.builder()
                    .title("ĐẶC QUYỀN VIP - GIẢM 30% PENTHOUSE & MOUNTAIN VILLA")
                    .code("VIPLUXURY30")
                    .discountPercent(30)
                    .description("Chiết khấu cực đỉnh 30% cho khách hàng lưu trú tại các hạng phòng Penthouse và Luxury Villa trên toàn hệ thống SANG Homestay.")
                    .bannerImage("/images/promotions/promo_vip_luxury.png")
                    .startDate(LocalDate.now().minusDays(10))
                    .endDate(LocalDate.now().plusMonths(2))
                    .targetAudience("VIP_ONLY")
                    .active(true)
                    .build());

            promotionRepository.save(Promotion.builder()
                    .title("MÃ GIẢM GIÁ CHÀO MỪNG KHÁCH HÀNG MỚI - GIẢM 10% TOÀN HỆ THỐNG")
                    .code("WELCOME10")
                    .discountPercent(10)
                    .description("Dành tặng khách hàng mới đăng ký tài khoản trải nghiệm dịch vụ đặt phòng trực tuyến kèm trợ lý tư vấn AI Assistant thông minh.")
                    .bannerImage("/images/promotions/promo_welcome_deal.png")
                    .startDate(LocalDate.now().minusDays(30))
                    .endDate(LocalDate.now().plusYears(1))
                    .targetAudience("ALL")
                    .active(true)
                    .build());
        } else {
            // Update image paths & audience for existing promotions
            List<Promotion> pList = promotionRepository.findAll();
            if (pList.size() >= 1) {
                pList.get(0).setBannerImage("/images/promotions/promo_summer_2026.png");
                pList.get(0).setTargetAudience("ALL");
            }
            if (pList.size() >= 2) {
                pList.get(1).setBannerImage("/images/promotions/promo_vip_luxury.png");
                pList.get(1).setTargetAudience("VIP_ONLY");
            }
            if (pList.size() >= 3) {
                pList.get(2).setBannerImage("/images/promotions/promo_welcome_deal.png");
                pList.get(2).setTargetAudience("ALL");
            }
            promotionRepository.saveAll(pList);
        }

        // 8. Seed Rich Customer Reviews across Homestays
        if (reviewRepository.count() == 0) {
            List<Homestay> homestays = homestayRepository.findAll();
            User[] customers = new User[]{c1, c2, c3, c4, c5};
            String[] comments = new String[]{
                "Khu nghỉ dưỡng tuyệt vời hơn cả mong đợi! Phòng sạch đẹp, view ngắm hoàng hôn đỉnh cao. Nhân viên phục vụ rất ân cần và chuyên nghiệp.",
                "Homestay sang trọng đúng tinh thần SANG! Trợ lý AI Assistant tư vấn cực kỳ chính xác và nhanh chóng. Chắc chắn sẽ quay lại!",
                "Dịch vụ cực kỳ chu đáo, không gian yên tĩnh và gần gũi với thiên nhiên. Bữa sáng ngon, tiện nghi đầy đủ không thiếu thứ gì.",
                "View phòng panorama ngắm thung lũng quá đỉnh! Đặt phòng và thanh toán cực kỳ dễ dàng. Đánh giá 5 sao xuất sắc!",
                "Hồ bơi vô cực rộng và sạch, phòng rộng rãi ấm cúng. Rất hài lòng với kỳ nghỉ cùng gia đình tại đây!",
                "Không gian thiết kế hiện đại mang lại cảm giác vô cùng thư thái. Giá cả rất hợp lý so với chất lượng dịch vụ cao cấp."
            };

            int idx = 0;
            for (Homestay h : homestays) {
                User u1 = customers[idx % customers.length];
                User u2 = customers[(idx + 1) % customers.length];
                idx++;

                reviewRepository.save(Review.builder()
                        .homestay(h)
                        .user(u1)
                        .rating(5)
                        .comment(comments[(idx) % comments.length])
                        .build());

                reviewRepository.save(Review.builder()
                        .homestay(h)
                        .user(u2)
                        .rating(5)
                        .comment(comments[(idx + 2) % comments.length])
                        .build());

                // Update average rating and review count
                List<Review> reviews = reviewRepository.findByHomestayIdOrderByCreatedAtDesc(h.getId());
                double avg = reviews.stream().mapToInt(Review::getRating).average().orElse(5.0);
                h.setRatingAvg(Math.round(avg * 100.0) / 100.0);
                h.setReviewCount(reviews.size());
                homestayRepository.save(h);
            }
        }
    }

    private User createOrUpdateCustomer(String username, String email, String fullName, String phone, Role customerRole, String encodedPassword) {
        User user = userRepository.findByUsername(username).orElse(null);

        int count = 1;
        BigDecimal spent = new BigDecimal(1850000);
        int points = 18;
        String rank = "MEMBER";

        if ("customer1".equals(username)) {
            count = 12;
            spent = new BigDecimal(32000000);
            points = 320;
            rank = "GOLD";
        } else if ("customer2".equals(username)) {
            count = 6;
            spent = new BigDecimal(14500000);
            points = 145;
            rank = "SILVER";
        } else if ("customer3".equals(username)) {
            count = 22;
            spent = new BigDecimal(65000000);
            points = 650;
            rank = "DIAMOND";
        } else if ("customer4".equals(username)) {
            count = 5;
            spent = new BigDecimal(11000000);
            points = 110;
            rank = "SILVER";
        }

        if (user == null) {
            user = User.builder()
                    .username(username)
                    .email(email)
                    .password(encodedPassword)
                    .fullName(fullName)
                    .phone(phone)
                    .avatar("/images/avatars/default-avatar.png")
                    .enabled(true)
                    .memberRank(rank)
                    .bookingCount(count)
                    .totalSpent(spent)
                    .loyaltyPoints(points)
                    .roles(new HashSet<>(Collections.singleton(customerRole)))
                    .build();
            user = userRepository.save(user);
        } else {
            user.setPassword(encodedPassword);
            user.setMemberRank(rank);
            user.setBookingCount(count);
            user.setTotalSpent(spent);
            user.setLoyaltyPoints(points);
            user = userRepository.save(user);
        }
        return user;
    }

    private void ensureNewHomestays() {
        RoomType luxuryType = roomTypeRepository.findAll().stream().findFirst().orElse(null);
        if (luxuryType == null) return;

        createHomestayIfNotExist("SANG Ocean Villa Nha Trang", "sang-ocean-villa-nha-trang",
                "Villa View Biển Trần Phú Đỉnh Cao - Hồ Bơi Vô Cực 8K",
                "Biệt thự nghỉ dưỡng mặt biển Nha Trang cao cấp với hồ bơi vô cực ngắm hoàng hôn, ban công kính tràn viền và nội thất sang trọng.",
                "72 Đường Trần Phú, Phường Lộc Thọ", "Nha Trang", "/images/homestays/homestay-nhatrang-1.jpg", new BigDecimal("4500000"), luxuryType);

        createHomestayIfNotExist("SANG Horizon Seafront Resort Nha Trang", "sang-horizon-seafront-nha-trang",
                "Resort Bãi Dài Nha Trang Hiện Đại Sang Trọng",
                "Khu villa biển riêng tư tại Nha Trang với bãi cát trắng mịn, dịch vụ spa thư giãn và ẩm thực hải sản phong phú.",
                "Đường Phạm Văn Đồng, Phường Vĩnh Hòa", "Nha Trang", "/images/homestays/homestay-nhatrang-1.jpg", new BigDecimal("3800000"), luxuryType);

        createHomestayIfNotExist("SANG Ancient Town Hội An", "sang-ancient-town-hoi-an",
                "Homestay Đèn Lồng Phố Cổ Hội An Mộng Mơ",
                "Không gian kiến trúc cổ kính với tường vàng đặc trưng Hội An, sân vườn rợp hoa giấy và đèn lồng lung linh về đêm.",
                "18 Phố Cổ Hội An, Phường Minh An", "Hội An", "/images/homestays/homestay-hoian-1.jpg", new BigDecimal("2200000"), luxuryType);

        createHomestayIfNotExist("SANG Riverside Heritage Villa Hội An", "sang-riverside-heritage-hoi-an",
                "Villa Ven Sông Hoài Thanh Bình Hội An",
                "Tận hưởng làn gió mát từ sông Hoài, chèo thuyền Kayak ngắm bình minh và không gian yên tĩnh tuyệt đối.",
                "102 Đường Nguyễn Phúc Tần, Phường Cẩm Pho", "Hội An", "/images/homestays/homestay-hoian-1.jpg", new BigDecimal("2600000"), luxuryType);

        createHomestayIfNotExist("SANG Eco Valley Ninh Bình", "sang-eco-valley-ninh-binh",
                "Khu Resort Homestay Săn Mây Tuyệt Tình Cốc Ninh Bình",
                "Bungalow gỗ sinh thái giữa núi đá vôi Tràng An hùng vĩ, hồ sen thơm ngát và không gian thiên nhiên thanh bình.",
                "Khu Du Lịch Tràng An, Xã Ninh Hải", "Ninh Bình", "/images/homestays/homestay-ninhbinh-1.jpg", new BigDecimal("1800000"), luxuryType);

        createHomestayIfNotExist("SANG Tam Cốc Lotus Resort Ninh Bình", "sang-tam-coc-lotus-ninh-binh",
                "Bungalow Ngắm Đồng Lúa Chín Tam Cốc Ninh Bình",
                "Tọa lạc ngay ven dòng sông Ngô Đồng, ngắm nhìn thuyền du lịch lướt qua các hang động kỳ vĩ.",
                "Bến Thuyền Tam Cốc, Xã Ninh Hải", "Ninh Bình", "/images/homestays/homestay-ninhbinh-1.jpg", new BigDecimal("2100000"), luxuryType);

        createHomestayIfNotExist("SANG Valley View Retreat Đà Lạt", "sang-valley-view-da-lat",
                "Villa Ngắm Thung Lũng Sương Mờ Đà Lạt",
                "Biệt thự phong cách Pháp với lò sưởi ấm áp, ban công ngắm rừng thông thơ mộng và vườn hoa cẩm tú cầu.",
                "25 Đường Hùng Vương, Phường 10", "Đà Lạt", "/images/homestays/homestay-dalat-1.jpg", new BigDecimal("2800000"), luxuryType);

        createHomestayIfNotExist("SANG Cloud Rice Terrace Sa Pa", "sang-cloud-rice-terrace-sapa",
                "Bungalow Ngắm Ruộng Bậc Thang Mường Hoa Sa Pa",
                "Tận hưởng biển mây bồng bềnh buổi sáng, thưởng thức trà tà xùa và ngắm toàn cảnh thung lũng Mường Hoa.",
                "Bản Tả Van, Thị trấn Sa Pa", "Sa Pa", "/images/homestays/homestay-sapa-1.jpg", new BigDecimal("2400000"), luxuryType);

        createHomestayIfNotExist("SANG Sunset Palm Beach Villa Phú Quốc", "sang-sunset-palm-phu-quoc",
                "Villa Ngắm Hoàng Hôn Bãi Trường Phú Quốc",
                "Biệt thự sát biển với hồ bơi riêng, rặng dừa xanh mát và ánh hoàng hôn buông xuống tuyệt đẹp.",
                "Đường Trần Hưng Đạo, Dương Tơ", "Phú Quốc", "/images/homestays/homestay-phuquoc-1.jpg", new BigDecimal("4900000"), luxuryType);

        createHomestayIfNotExist("SANG West Lake Executive Villa Hà Nội", "sang-west-lake-hanoi",
                "Executive Homestay View Trọn Hồ Tây Hà Nội",
                "Căn hộ nghỉ dưỡng penthouse cao cấp ngắm trọn Hồ Tây, không gian hiện đại, yên tĩnh giữa lòng thủ đô.",
                "Đường Quảng An, Quận Tây Hồ", "Hà Nội", "/images/homestays/homestay-hanoi-1.jpg", new BigDecimal("3200000"), luxuryType);
    }

    private void createHomestayIfNotExist(String name, String slug, String headline, String description, String address, String city, String image, BigDecimal roomPrice, RoomType type) {
        if (homestayRepository.findBySlug(slug).isEmpty()) {
            Homestay h = Homestay.builder()
                    .name(name)
                    .slug(slug)
                    .headline(headline)
                    .description(description)
                    .address(address)
                    .city(city)
                    .featuredImage(image)
                    .mapUrl("https://maps.google.com/maps?q=" + (name + " " + address + " " + city).replace(" ", "+") + "&t=&z=14&ie=UTF8&iwloc=&output=embed")
                    .build();
            h = homestayRepository.save(h);

            String prefix = "RM";
            if (city.equalsIgnoreCase("Đà Lạt")) prefix = "DL";
            else if (city.equalsIgnoreCase("Phú Quốc")) prefix = "PQ";
            else if (city.equalsIgnoreCase("Sa Pa")) prefix = "SP";
            else if (city.equalsIgnoreCase("Nha Trang")) prefix = "NT";
            else if (city.equalsIgnoreCase("Hội An")) prefix = "HA";
            else if (city.equalsIgnoreCase("Ninh Bình")) prefix = "NB";
            else if (city.equalsIgnoreCase("Hà Nội")) prefix = "HN";

            Room r = Room.builder()
                    .homestay(h)
                    .roomType(type)
                    .roomNumber(prefix + "-" + (100 + (int)(Math.random() * 899)))
                    .name(name + " Luxury Suite")
                    .description("Phòng nghỉ cao cấp đầy đủ tiện nghi, ban công thoáng mát")
                    .pricePerNight(roomPrice)
                    .capacity(4)
                    .available(true)
                    .build();
            roomRepository.save(r);
        }
    }

    public static String removeAccents(String str) {
        if (str == null) return null;
        String nfdNormalizedString = java.text.Normalizer.normalize(str, java.text.Normalizer.Form.NFD);
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(nfdNormalizedString).replaceAll("").replace("Đ", "D").replace("đ", "d");
    }

    private void seedBookingsForUser(User user, int targetBookingCount, List<Room> rooms) {
        if (rooms == null || rooms.isEmpty()) return;
        List<Booking> existing = bookingRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
        int needed = targetBookingCount - existing.size();
        if (needed <= 0) return;

        LocalDate startDate = LocalDate.now().minusMonths(5);
        for (int i = 0; i < needed; i++) {
            Room room = rooms.get((i + user.getId().intValue()) % rooms.size());
            String code = "BK-" + user.getUsername().toUpperCase() + "-" + String.format("%03d", existing.size() + i + 1);
            if (bookingRepository.findByBookingCode(code).isPresent()) {
                code = code + "-" + (System.currentTimeMillis() % 10000) + "-" + i;
            }
            LocalDate checkIn = startDate.plusDays(i * 6 + (user.getId() % 3));
            LocalDate checkOut = checkIn.plusDays(2);
            BigDecimal nightPrice = room.getPricePerNight();
            if ("trailangnguyen2k3@gmail.com".equalsIgnoreCase(user.getEmail()) || "trailangnguyen2k3".equalsIgnoreCase(user.getUsername()) ||
                "vmc211.hym@gmail.com".equalsIgnoreCase(user.getEmail()) || "vmc211.hym_ffc0".equalsIgnoreCase(user.getUsername())) {
                nightPrice = new BigDecimal("950000");
            }
            BigDecimal price = nightPrice.multiply(new BigDecimal(2));

            Booking b = Booking.builder()
                    .bookingCode(code)
                    .user(user)
                    .customerName(user.getFullName())
                    .customerEmail(user.getEmail())
                    .customerPhone(user.getPhone() != null ? user.getPhone() : "0900000000")
                    .checkInDate(checkIn)
                    .checkOutDate(checkOut)
                    .numGuests(2)
                    .totalNights(2)
                    .totalPrice(price)
                    .status("CONFIRMED")
                    .specialRequests("Lịch sử kỳ nghỉ dưỡng của " + user.getFullName() + " tại " + room.getName())
                    .build();

            BookingDetail detail = BookingDetail.builder()
                    .booking(b)
                    .room(room)
                    .pricePerNight(room.getPricePerNight())
                    .subtotal(price)
                    .build();

            b.getDetails().add(detail);
            bookingRepository.save(b);
        }
    }

    private void syncCustomerLoyaltyStats(User user) {
        List<Booking> userBookings = bookingRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
        int count = userBookings.size();
        BigDecimal totalSpent = userBookings.stream()
                .filter(b -> "CONFIRMED".equalsIgnoreCase(b.getStatus()) || "COMPLETED".equalsIgnoreCase(b.getStatus()))
                .map(Booking::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        user.setBookingCount(count);
        user.setTotalSpent(totalSpent);
        user.setLoyaltyPoints(totalSpent.divide(new BigDecimal(100000), 0, java.math.RoundingMode.DOWN).intValue());
        user.setMemberRank(user.getCalculatedRankCode());
        userRepository.save(user);
    }

    @SuppressWarnings("unused")
    private void createBookingIfNotExist(User user, String code, Room room, LocalDate checkIn, LocalDate checkOut) {
        if (bookingRepository.findByBookingCode(code).isEmpty()) {
            BigDecimal price = room.getPricePerNight().multiply(new BigDecimal(2));
            Booking b = Booking.builder()
                    .bookingCode(code)
                    .user(user)
                    .customerName(user.getFullName())
                    .customerEmail(user.getEmail())
                    .customerPhone(user.getPhone() != null ? user.getPhone() : "0900000000")
                    .checkInDate(checkIn)
                    .checkOutDate(checkOut)
                    .numGuests(2)
                    .totalNights(2)
                    .totalPrice(price)
                    .status("CONFIRMED")
                    .specialRequests("Cung cấp phòng sạch sẽ, chuẩn bị hoa tươi chào đón.")
                    .build();

            BookingDetail detail = BookingDetail.builder()
                    .booking(b)
                    .room(room)
                    .pricePerNight(room.getPricePerNight())
                    .subtotal(price)
                    .build();

            b.getDetails().add(detail);
            bookingRepository.save(b);
        }
    }
}
