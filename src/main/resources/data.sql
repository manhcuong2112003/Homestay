-- ============================================================================
-- SANG HOMESTAY - RICH INITIAL SAMPLE DATA SCRIPT (20+ ROOMS - UTF-8 ENCODING)
-- ============================================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

REPLACE INTO `roles` (`id`, `name`) VALUES 
(1, 'ROLE_ADMIN'),
(2, 'ROLE_CUSTOMER');

REPLACE INTO `room_types` (`id`, `name`, `description`) VALUES
(1, 'Deluxe Suite', 'Phòng Suite sang trọng với ban công view núi/biển trọn vẹn, thiết kế nội thất gỗ tự nhiên.'),
(2, 'Luxury Villa', 'Căn Villa nguyên căn biệt lập với bể bơi vô cực, sân vườn nướng BBQ riêng.'),
(3, 'Cozy Bungalow', 'Bungalow ấm cúng gần gũi với thiên nhiên, thích hợp cho cặp đôi.'),
(4, 'Penthouse Panorama', 'Căn hộ tầng cao với kính tràn viền 360 độ ngắm toàn cảnh thành phố.');

REPLACE INTO `amenities` (`id`, `name`, `icon_class`, `category`) VALUES
(1, 'Free High-speed Wi-Fi', 'bi bi-wifi', 'General'),
(2, 'Bể Bơi Vô Cực (Infinity Pool)', 'bi bi-water', 'Luxury'),
(3, 'Bồn Tắm Jacuzzi', 'bi bi-droplet-half', 'Bathroom'),
(4, 'Sân Nướng BBQ Ngoài Trời', 'bi bi-fire', 'Outdoor'),
(5, 'Điều Hòa 2 Chiều', 'bi bi-wind', 'General'),
(6, 'Smart TV 65 Inch 4K', 'bi bi-tv', 'Entertainment'),
(7, 'Bếp Hiện Đại & Tủ Lạnh', 'bi bi-egg-fried', 'Kitchen'),
(8, 'Bãi Đỗ Xe Ô Tô Miễn Phí', 'bi bi-p-square', 'General');

REPLACE INTO `homestays` (`id`, `name`, `slug`, `headline`, `description`, `address`, `city`, `featured_image`, `rating_avg`, `review_count`, `map_url`, `active`) VALUES
(1, 'SANG Villa Serenity Đà Lạt', 'sang-villa-serenity-da-lat', 'Tuyệt Tác Nghỉ Dưỡng Giữa Đồi Thông Hoàng Hôn', 'Tọa lạc trên ngọn đồi thơ mộng tại Đà Lạt, SANG Villa Serenity mang đến không gian sống đẳng cấp đậm chất Noble & Serenity. Villa được thiết kế theo phong cách Indochine hiện đại kết hợp kính panorama đón ánh sáng tự nhiên.', '12 Đặng Thái Thân, Phường 3', 'Đà Lạt', '/images/homestays/homestay-dalat-1.jpg', 4.95, 28, 'https://maps.google.com/?q=Da+Lat', TRUE),
(2, 'SANG Ocean View Resort Phú Quốc', 'sang-ocean-view-resort-phu-quoc', 'Hơi Thở Biển Cả & Bể Bơi Hoàng Hôn Bãi Trường', 'Tận hưởng kỳ nghỉ dưỡng ngập tràn nắng gió đại dương tại Phú Quốc. Thiết kế không gian mở hòa quyện cùng thiên nhiên, bãi biển riêng và bể bơi ngoài trời hiện đại.', 'Đường Trần Hưng Đạo, Dương Đông', 'Phú Quốc', '/images/homestays/homestay-phuquoc-1.jpg', 4.90, 19, 'https://maps.google.com/?q=Phu+Quoc', TRUE),
(3, 'SANG Mountain Mist Retreat Sapa', 'sang-mountain-mist-retreat-sapa', 'Ngắm Biển Mây & Thung Lũng Mường Hoa Rực Rỡ', 'SANG Mountain Mist Retreat đem đến trải nghiệm đắm mình trong mây núi Sa Pa. Kiến trúc kết hợp nét đẹp văn hóa Tây Bắc và tiện nghi chuẩn khách sạn 5 sao.', 'Thôn Mường Hoa, Sa Pa', 'Sa Pa', '/images/homestays/homestay-sapa-1.jpg', 4.88, 15, 'https://maps.google.com/?q=Sapa', TRUE),
(4, 'SANG Vintage Heritage Hà Nội', 'sang-vintage-heritage-ha-noi', 'Góc Yên Bình Trong Lòng Phố Cổ Hà Nội', 'Tọa lạc tại vị trí đắc địa trung tâm Phố Cổ Hà Nội, không gian tinh tế hoài cổ nhưng trang bị đầy đủ công nghệ hiện đại. Đi bộ 3 phút đến Hồ Hoàn Kiếm.', '45 Hàng Bè, Hoàn Kiếm', 'Hà Nội', '/images/homestays/homestay-hanoi-1.jpg', 4.85, 34, 'https://maps.google.com/?q=Hanoi', TRUE);

-- 20 ROOMS DIVERSE ACROSS 4 HOMESTAYS
REPLACE INTO `rooms` (`id`, `homestay_id`, `room_type_id`, `room_number`, `name`, `description`, `price_per_night`, `capacity`, `bed_count`, `area_sqm`, `available`) VALUES
-- Homestay 1: Đà Lạt
(1, 1, 1, 'P101', 'Deluxe Mountain View Suite', 'Phòng Suite hướng đồi thông cực đẹp, có ban công uống trà chiều.', 1850000.00, 2, 1, 45, TRUE),
(2, 1, 2, 'VILL-A', 'Presidential Forest Villa', 'Căn Villa 3 phòng ngủ riêng biệt, bể bơi nước ấm và sân vườn BBQ.', 5500000.00, 8, 4, 180, TRUE),
(7, 1, 1, 'P102', 'Pine Valley Glass Suite', 'Phòng Suite kính tràn viền 270 độ ngắm trọn thung lũng thông reo.', 2100000.00, 2, 1, 52, TRUE),
(8, 1, 3, 'P103', 'Cozy Pine Double Room', 'Phòng đôi ấm cúng nội thất gỗ tuyết tùng, thích hợp cho cặp đôi nghỉ ngơi.', 1200000.00, 2, 1, 32, TRUE),
(9, 1, 2, 'VILL-A2', 'Royal Pine Family Villa', 'Biệt thự gia đình 4 phòng ngủ, phòng khách lớn và khu nướng BBQ riêng.', 7800000.00, 10, 5, 230, TRUE),

-- Homestay 2: Phú Quốc
(3, 2, 1, 'P201', 'Ocean Sunset Deluxe', 'Phòng hướng biển đón hoàng hôn lung linh, trang bị bồn tắm Jacuzzi.', 2200000.00, 2, 1, 50, TRUE),
(4, 2, 2, 'VILL-B', 'Beachfront Luxury Pool Villa', 'Biệt thự sát biển có lối đi thẳng ra bãi cát trắng, hồ bơi riêng.', 6800000.00, 6, 3, 210, TRUE),
(10, 2, 1, 'P202', 'Coral Seafront Suite', 'Phòng Suite tầng cao ngắm toàn cảnh đại dương, ban công uốn lượn.', 2900000.00, 2, 1, 55, TRUE),
(11, 2, 3, 'P203', 'Island Breeze Bungalow', 'Bungalow mái lá dừa phong cách nhiệt đới gần bờ biển.', 1750000.00, 2, 1, 40, TRUE),
(12, 2, 2, 'VILL-B2', 'Pearl Ocean Family Villa', 'Căn Villa 4 phòng ngủ hồ bơi vô cực view biển ngắm bãi cọc rực rỡ.', 9500000.00, 10, 5, 260, TRUE),

-- Homestay 3: Sa Pa
(5, 3, 3, 'BG01', 'Cloud Mist Bungalow', 'Bungalow gỗ thông tự nhiên nhìn thẳng ra ruộng bậc thang Mường Hoa.', 1600000.00, 2, 1, 38, TRUE),
(13, 3, 1, 'BG02', 'Terrace Valley Suite Bungalow', 'Bungalow hạng sang có bồn tắm ngâm thảo dược ngắm biển mây.', 2400000.00, 2, 1, 48, TRUE),
(14, 3, 3, 'BG03', 'Mountain View Family Lodge', 'Nhà sàn gỗ hiện đại 2 tầng thích hợp gia đình 6 người đi du lịch.', 3800000.00, 6, 3, 90, TRUE),
(15, 3, 3, 'BG04', 'Fansipan Panorama Wooden Room', 'Phòng gỗ phong cách Tây Bắc có lò sưởi ấm cúng ngắm đỉnh Fansipan.', 1350000.00, 2, 1, 35, TRUE),
(16, 3, 2, 'VILL-C', 'Muong Hoa Cloud Villa', 'Biệt thự giữa lòng biển mây Sa Pa, khu sân hiên rộng nhâm nhi cà phê.', 6200000.00, 8, 4, 190, TRUE),

-- Homestay 4: Hà Nội
(6, 4, 4, 'PH01', 'Old Quarter Panorama Penthouse', 'Căn Penthouse tầng 8 có sân thượng ngắm toàn cảnh Hà Nội về đêm.', 2900000.00, 4, 2, 85, TRUE),
(17, 4, 1, 'P401', 'Heritage Vintage Executive Room', 'Phòng phong cách Indochine hoài cổ giữa lòng Phố Cổ Hà Nội.', 1450000.00, 2, 1, 36, TRUE),
(18, 4, 1, 'P402', 'Hoan Kiem Lake View Suite', 'Phòng Suite tầng cao cách Hồ Gươm 3 phút đi bộ, nội thất sang trọng.', 2150000.00, 2, 1, 48, TRUE),
(19, 4, 1, 'P403', 'Indochine Luxury Studio', 'Căn Studio đầy đủ tiện nghi bếp, máy giặt, thích hợp công tác & nghỉ dưỡng.', 1700000.00, 2, 1, 42, TRUE),
(20, 4, 4, 'PH02', 'Presidential Skyline Penthouse', 'Căn Penthouse hoàng gia 3 phòng ngủ ngắm trọn bờ sông Hồng & cầu Long Biên.', 5200000.00, 8, 4, 160, TRUE);

-- ROOM AMENITIES FOR ALL ROOMS
REPLACE INTO `room_amenities` (`room_id`, `amenity_id`) VALUES
(1, 1), (1, 3), (1, 5), (1, 6),
(2, 1), (2, 2), (2, 3), (2, 4), (2, 5), (2, 6), (2, 7), (2, 8),
(3, 1), (3, 2), (3, 3), (3, 5), (3, 6),
(4, 1), (4, 2), (4, 3), (4, 4), (4, 5), (4, 6), (4, 7), (4, 8),
(5, 1), (5, 4), (5, 5), (5, 6),
(6, 1), (6, 3), (6, 5), (6, 6), (6, 7),
(7, 1), (7, 3), (7, 5), (7, 6), (7, 8),
(8, 1), (8, 5), (8, 6),
(9, 1), (9, 2), (9, 3), (9, 4), (9, 5), (9, 6), (9, 7), (9, 8),
(10, 1), (10, 2), (10, 3), (10, 5), (10, 6), (10, 8),
(11, 1), (11, 5), (11, 6),
(12, 1), (12, 2), (12, 3), (12, 4), (12, 5), (12, 6), (12, 7), (12, 8),
(13, 1), (13, 3), (13, 5), (13, 6),
(14, 1), (14, 4), (14, 5), (14, 6), (14, 7),
(15, 1), (15, 5), (15, 6),
(16, 1), (16, 2), (16, 3), (16, 4), (16, 5), (16, 6), (16, 7), (16, 8),
(17, 1), (17, 5), (17, 6),
(18, 1), (18, 3), (18, 5), (18, 6), (18, 8),
(19, 1), (19, 5), (19, 6), (19, 7),
(20, 1), (20, 2), (20, 3), (20, 4), (20, 5), (20, 6), (20, 7), (20, 8);

-- ROOM IMAGES FOR ALL ROOMS
REPLACE INTO `room_images` (`id`, `room_id`, `homestay_id`, `image_url`, `is_primary`) VALUES
(1, 1, 1, '/images/rooms/room-dalat-1.jpg', TRUE),
(2, 2, 1, '/images/rooms/room-dalat-villa.jpg', TRUE),
(3, 3, 2, '/images/rooms/room-phuquoc-1.jpg', TRUE),
(4, 4, 2, '/images/rooms/room-phuquoc-villa.jpg', TRUE),
(5, 5, 3, '/images/rooms/room-sapa-1.jpg', TRUE),
(6, 6, 4, '/images/rooms/room-hanoi-1.jpg', TRUE),
(7, 7, 1, '/images/rooms/room-dalat-1.jpg', TRUE),
(8, 8, 1, '/images/rooms/room-dalat-1.jpg', TRUE),
(9, 9, 1, '/images/rooms/room-dalat-villa.jpg', TRUE),
(10, 10, 2, '/images/rooms/room-phuquoc-1.jpg', TRUE),
(11, 11, 2, '/images/rooms/room-phuquoc-1.jpg', TRUE),
(12, 12, 2, '/images/rooms/room-phuquoc-villa.jpg', TRUE),
(13, 13, 3, '/images/rooms/room-sapa-1.jpg', TRUE),
(14, 14, 3, '/images/rooms/room-sapa-1.jpg', TRUE),
(15, 15, 3, '/images/rooms/room-sapa-1.jpg', TRUE),
(16, 16, 3, '/images/rooms/room-sapa-1.jpg', TRUE),
(17, 17, 4, '/images/rooms/room-hanoi-1.jpg', TRUE),
(18, 18, 4, '/images/rooms/room-hanoi-1.jpg', TRUE),
(19, 19, 4, '/images/rooms/room-hanoi-1.jpg', TRUE),
(20, 20, 4, '/images/rooms/room-hanoi-1.jpg', TRUE);

REPLACE INTO `banners` (`id`, `title`, `subtitle`, `image_url`, `link_url`, `display_order`, `active`) VALUES
(1, 'SANG Homestay & Luxury Retreats', 'Experience Serenity, Authentic Living, Noble Hospitality and Graceful Memories.', '/images/hero/hero-banner-1.jpg', '/homestays', 1, TRUE),
(2, 'Ưu Đãi Đặc Biệt Mùa Thu 2026', 'Giảm 20% cho toàn bộ các căn Villa cao cấp tại Đà Lạt & Sa Pa.', '/images/hero/hero-banner-2.jpg', '/homestays?discount=true', 2, TRUE);

REPLACE INTO `ai_prompts` (`id`, `name`, `system_instruction`, `temperature`, `active`) VALUES
(1, 'DEFAULT_SANG_AI', 'Bạn là Chuyên gia Tư vấn Đặt phòng Homestay SANG (AI Assistant). Bạn lịch sự, chuyên nghiệp, truyền tải thông điệp SANG (Serenity - Authentic - Noble - Grace). Hãy tư vấn homestay phù hợp với ngân sách, vị trí, số người và tư vấn lịch trình du lịch hấp dẫn cho khách hàng.', 0.7, TRUE);

REPLACE INTO `bookings` (`id`, `booking_code`, `user_id`, `customer_name`, `customer_email`, `customer_phone`, `check_in_date`, `check_out_date`, `num_guests`, `total_nights`, `total_price`, `special_requests`, `status`) VALUES
(1, 'BK-SANG-20260701', 2, 'Nguyễn Văn A', 'nguyen.van.a@gmail.com', '0912345678', '2026-08-10', '2026-08-12', 2, 2, 3700000.00, 'Yêu cầu phòng tầng cao, view đồi thông đẹp.', 'CONFIRMED');

REPLACE INTO `booking_details` (`id`, `booking_id`, `room_id`, `price_per_night`, `subtotal`) VALUES
(1, 1, 1, 1850000.00, 3700000.00);

REPLACE INTO `payments` (`id`, `booking_id`, `transaction_no`, `amount`, `payment_method`, `payment_status`) VALUES
(1, 1, 'VNPAY-TRANS-998822', 3700000.00, 'VNPAY_SIMULATION', 'PAID');

REPLACE INTO `reviews` (`id`, `user_id`, `homestay_id`, `booking_id`, `rating`, `comment`) VALUES
(1, 2, 1, 1, 5, 'Trải nghiệm tuyệt vời tại SANG Villa Đà Lạt! Không gian vô cùng yên tĩnh và sang trọng đúng như tinh thần Serenity.');




-- ==========================================
-- AUTO-GENERATED MOCK DATA (JAN 2026 - JUL 2026)
-- ==========================================
SET FOREIGN_KEY_CHECKS = 0;

-- USERS
REPLACE INTO `users` (`id`, `username`, `email`, `password`, `full_name`, `phone`, `avatar`, `enabled`) VALUES
(2, 'user2', 'user2@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Võ Mai Giang', '0942277164', '/images/avatars/avatar-2.png', 1),
(3, 'user3', 'user3@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Lê Thành Giang', '0925889726', '/images/avatars/avatar-3.png', 1),
(4, 'user4', 'user4@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Đỗ Mai Vy', '0927638319', '/images/avatars/avatar-4.png', 1),
(5, 'user5', 'user5@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Lý Hữu Nam', '0941895260', '/images/avatars/avatar-5.png', 1),
(6, 'user6', 'user6@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Trần Văn Hà', '0966161290', '/images/avatars/avatar-6.png', 1),
(7, 'user7', 'user7@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Vũ Hải Hải', '0964376151', '/images/avatars/avatar-7.png', 1),
(8, 'user8', 'user8@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Lê Thành Châu', '0911754824', '/images/avatars/avatar-8.png', 1),
(9, 'user9', 'user9@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Hồ Quang Dương', '0953895832', '/images/avatars/avatar-9.png', 1),
(10, 'user10', 'user10@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Lý Thành Long', '0996652715', '/images/avatars/avatar-10.png', 1),
(11, 'user11', 'user11@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Dương Ngọc Long', '0940893973', '/images/avatars/avatar-11.png', 1),
(12, 'user12', 'user12@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Đặng Thị Tuấn', '0920633046', '/images/avatars/avatar-12.png', 1),
(13, 'user13', 'user13@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Phạm Ngọc Linh', '0967758524', '/images/avatars/avatar-13.png', 1),
(14, 'user14', 'user14@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Võ Ngọc Khánh', '0971402464', '/images/avatars/avatar-14.png', 1),
(15, 'user15', 'user15@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Lê Hương Hùng', '0960261722', '/images/avatars/avatar-15.png', 1),
(16, 'user16', 'user16@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Vũ Mai Sơn', '0977536287', '/images/avatars/avatar-16.png', 1),
(17, 'user17', 'user17@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Đỗ Thu Trang', '0914305686', '/images/avatars/avatar-17.png', 1),
(18, 'user18', 'user18@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Huỳnh Hải Long', '0958919614', '/images/avatars/avatar-18.png', 1),
(19, 'user19', 'user19@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Ngô Văn Uyên', '0989770832', '/images/avatars/avatar-19.png', 1),
(20, 'user20', 'user20@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Đặng Quang Long', '0938884476', '/images/avatars/avatar-20.png', 1),
(21, 'user21', 'user21@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'Dương Hương Vy', '0959108162', '/images/avatars/avatar-21.png', 1);

-- USER_ROLES
REPLACE INTO `user_roles` (`user_id`, `role_id`) VALUES
(2, 2),
(3, 2),
(4, 2),
(5, 2),
(6, 2),
(7, 2),
(8, 2),
(9, 2),
(10, 2),
(11, 2),
(12, 2),
(13, 2),
(14, 2),
(15, 2),
(16, 2),
(17, 2),
(18, 2),
(19, 2),
(20, 2),
(21, 2);

REPLACE INTO `users` (`id`, `username`, `email`, `password`, `full_name`, `phone`, `avatar`, `enabled`) VALUES
(1, 'admin', 'admin@gmail.com', '$2a$10$DowWqVjA/hS6U0r3D..SfeT5wOaQvX.p6/wH7d.aJ7qj.N1vF.P8m', 'System Admin', '0988888888', '/images/avatars/default-avatar.png', 1);
REPLACE INTO `user_roles` (`user_id`, `role_id`) VALUES (1, 1), (1, 2);

-- BOOKINGS
REPLACE INTO `bookings` (`id`, `booking_code`, `user_id`, `customer_name`, `customer_email`, `customer_phone`, `check_in_date`, `check_out_date`, `num_guests`, `total_nights`, `total_price`, `special_requests`, `status`, `created_at`) VALUES
(2, 'BK-SANG-20260513002', 4, 'Phạm Hùng', 'user4@gmail.com', '0912001496', '2026-05-13', '2026-05-16', 2, 3, 5550000.00, NULL, 'CONFIRMED', '2026-05-09 00:00:00'),
(3, 'BK-SANG-20260706003', 19, 'Ngô Hải', 'user19@gmail.com', '0915418839', '2026-07-06', '2026-07-08', 2, 2, 4300000.00, NULL, 'CONFIRMED', '2026-06-30 00:00:00'),
(4, 'BK-SANG-20260403004', 21, 'Vũ Linh', 'user21@gmail.com', '0915117357', '2026-04-03', '2026-04-07', 1, 4, 11600000.00, NULL, 'CONFIRMED', '2026-03-29 00:00:00'),
(5, 'BK-SANG-20260117005', 11, 'Lê Giang', 'user11@gmail.com', '0916910968', '2026-01-17', '2026-01-18', 4, 1, 5500000.00, NULL, 'CANCELLED', '2026-01-07 00:00:00'),
(6, 'BK-SANG-20260511006', 10, 'Đỗ Bình', 'user10@gmail.com', '0915170793', '2026-05-11', '2026-05-13', 4, 2, 4300000.00, NULL, 'CONFIRMED', '2026-05-10 00:00:00'),
(7, 'BK-SANG-20260723007', 5, 'Võ Vy', 'user5@gmail.com', '0917596863', '2026-07-23', '2026-07-27', 3, 4, 7000000.00, NULL, 'CANCELLED', '2026-07-20 00:00:00'),
(8, 'BK-SANG-20260707008', 7, 'Đặng Long', 'user7@gmail.com', '0915777028', '2026-07-07', '2026-07-11', 3, 4, 11600000.00, NULL, 'CANCELLED', '2026-07-01 00:00:00'),
(9, 'BK-SANG-20260713009', 16, 'Nguyễn Hải', 'user16@gmail.com', '0918273130', '2026-07-13', '2026-07-14', 3, 1, 6200000.00, NULL, 'CONFIRMED', '2026-07-11 00:00:00'),
(10, 'BK-SANG-20260515010', 11, 'Dương Hải', 'user11@gmail.com', '0917505682', '2026-05-15', '2026-05-17', 4, 2, 4400000.00, NULL, 'CONFIRMED', '2026-05-12 00:00:00'),
(11, 'BK-SANG-20260421011', 13, 'Vũ Yến', 'user13@gmail.com', '0917340207', '2026-04-21', '2026-04-23', 1, 2, 5800000.00, NULL, 'COMPLETED', '2026-04-11 00:00:00'),
(12, 'BK-SANG-20260612012', 7, 'Nguyễn Tuấn', 'user7@gmail.com', '0912773660', '2026-06-12', '2026-06-13', 2, 1, 1600000.00, NULL, 'CONFIRMED', '2026-06-11 00:00:00'),
(13, 'BK-SANG-20260518013', 6, 'Ngô Khánh', 'user6@gmail.com', '0917549080', '2026-05-18', '2026-05-22', 1, 4, 15200000.00, NULL, 'COMPLETED', '2026-05-11 00:00:00'),
(14, 'BK-SANG-20260706014', 5, 'Đặng Châu', 'user5@gmail.com', '0917949352', '2026-07-06', '2026-07-08', 4, 2, 5800000.00, NULL, 'COMPLETED', '2026-06-27 00:00:00'),
(15, 'BK-SANG-20260425015', 11, 'Trần Linh', 'user11@gmail.com', '0919232941', '2026-04-25', '2026-04-27', 1, 2, 11000000.00, NULL, 'COMPLETED', '2026-04-18 00:00:00'),
(16, 'BK-SANG-20260517016', 5, 'Hoàng Yến', 'user5@gmail.com', '0913315128', '2026-05-17', '2026-05-20', 2, 3, 4350000.00, NULL, 'COMPLETED', '2026-05-07 00:00:00'),
(17, 'BK-SANG-20260310017', 19, 'Ngô Bình', 'user19@gmail.com', '0918129066', '2026-03-10', '2026-03-11', 4, 1, 6200000.00, NULL, 'COMPLETED', '2026-03-08 00:00:00'),
(18, 'BK-SANG-20260515018', 3, 'Dương Hà', 'user3@gmail.com', '0914728114', '2026-05-15', '2026-05-17', 1, 2, 3200000.00, NULL, 'COMPLETED', '2026-05-10 00:00:00'),
(19, 'BK-SANG-20260121019', 12, 'Võ Sơn', 'user12@gmail.com', '0917359250', '2026-01-21', '2026-01-24', 3, 3, 5100000.00, NULL, 'COMPLETED', '2026-01-11 00:00:00'),
(20, 'BK-SANG-20260314020', 19, 'Ngô Dương', 'user19@gmail.com', '0917430007', '2026-03-14', '2026-03-18', 2, 4, 11600000.00, NULL, 'CANCELLED', '2026-03-06 00:00:00'),
(21, 'BK-SANG-20260517021', 12, 'Võ Châu', 'user12@gmail.com', '0916363654', '2026-05-17', '2026-05-20', 1, 3, 6600000.00, NULL, 'COMPLETED', '2026-05-11 00:00:00'),
(22, 'BK-SANG-20260514022', 5, 'Bùi Yến', 'user5@gmail.com', '0913482544', '2026-05-14', '2026-05-15', 2, 1, 1200000.00, NULL, 'CONFIRMED', '2026-05-10 00:00:00'),
(23, 'BK-SANG-20260109023', 17, 'Đỗ Linh', 'user17@gmail.com', '0915716646', '2026-01-09', '2026-01-12', 1, 3, 7200000.00, NULL, 'COMPLETED', '2026-01-07 00:00:00'),
(24, 'BK-SANG-20260325024', 8, 'Ngô Khánh', 'user8@gmail.com', '0916475981', '2026-03-25', '2026-03-28', 2, 3, 5250000.00, NULL, 'CONFIRMED', '2026-03-19 00:00:00'),
(25, 'BK-SANG-20260719025', 17, 'Hoàng Hùng', 'user17@gmail.com', '0912403131', '2026-07-19', '2026-07-22', 2, 3, 8700000.00, NULL, 'COMPLETED', '2026-07-18 00:00:00'),
(26, 'BK-SANG-20260503026', 5, 'Trần Hải', 'user5@gmail.com', '0911234513', '2026-05-03', '2026-05-04', 1, 1, 3800000.00, NULL, 'COMPLETED', '2026-04-29 00:00:00'),
(27, 'BK-SANG-20260201027', 9, 'Lê Hải', 'user9@gmail.com', '0919216874', '2026-02-01', '2026-02-04', 3, 3, 15600000.00, NULL, 'CONFIRMED', '2026-01-27 00:00:00'),
(28, 'BK-SANG-20260530028', 2, 'Trần Giang', 'user2@gmail.com', '0915858882', '2026-05-30', '2026-06-02', 2, 3, 7200000.00, NULL, 'COMPLETED', '2026-05-26 00:00:00'),
(29, 'BK-SANG-20260607029', 2, 'Võ Hùng', 'user2@gmail.com', '0912100647', '2026-06-07', '2026-06-11', 4, 4, 15200000.00, NULL, 'COMPLETED', '2026-06-04 00:00:00'),
(30, 'BK-SANG-20260626030', 13, 'Võ Vy', 'user13@gmail.com', '0916649225', '2026-06-26', '2026-06-28', 1, 2, 5800000.00, NULL, 'COMPLETED', '2026-06-16 00:00:00'),
(31, 'BK-SANG-20260711031', 2, 'Vũ Hà', 'user2@gmail.com', '0912681516', '2026-07-11', '2026-07-13', 3, 2, 19000000.00, NULL, 'CONFIRMED', '2026-07-09 00:00:00'),
(32, 'BK-SANG-20260615032', 4, 'Hoàng Tuấn', 'user4@gmail.com', '0916649935', '2026-06-15', '2026-06-18', 3, 3, 5250000.00, NULL, 'CANCELLED', '2026-06-13 00:00:00'),
(33, 'BK-SANG-20260709033', 12, 'Đặng Vy', 'user12@gmail.com', '0916663900', '2026-07-09', '2026-07-10', 2, 1, 1200000.00, NULL, 'COMPLETED', '2026-07-08 00:00:00'),
(34, 'BK-SANG-20260106034', 9, 'Võ Hải', 'user9@gmail.com', '0917549734', '2026-01-06', '2026-01-08', 3, 2, 12400000.00, NULL, 'COMPLETED', '2025-12-31 00:00:00'),
(35, 'BK-SANG-20260524035', 3, 'Đỗ Yến', 'user3@gmail.com', '0917840545', '2026-05-24', '2026-05-28', 3, 4, 38000000.00, NULL, 'COMPLETED', '2026-05-18 00:00:00'),
(36, 'BK-SANG-20260507036', 8, 'Trần Nam', 'user8@gmail.com', '0915066661', '2026-05-07', '2026-05-11', 1, 4, 38000000.00, NULL, 'COMPLETED', '2026-05-04 00:00:00'),
(37, 'BK-SANG-20260321037', 4, 'Võ Tuấn', 'user4@gmail.com', '0911919179', '2026-03-21', '2026-03-23', 1, 2, 12400000.00, NULL, 'COMPLETED', '2026-03-17 00:00:00'),
(38, 'BK-SANG-20260110038', 11, 'Vũ Thanh', 'user11@gmail.com', '0913772812', '2026-01-10', '2026-01-13', 1, 3, 28500000.00, NULL, 'CONFIRMED', '2026-01-05 00:00:00'),
(39, 'BK-SANG-20260602039', 12, 'Huỳnh Bình', 'user12@gmail.com', '0913835247', '2026-06-02', '2026-06-06', 1, 4, 11600000.00, NULL, 'COMPLETED', '2026-05-24 00:00:00'),
(40, 'BK-SANG-20260207040', 8, 'Phan Hùng', 'user8@gmail.com', '0918464612', '2026-02-07', '2026-02-10', 2, 3, 28500000.00, NULL, 'CANCELLED', '2026-02-01 00:00:00'),
(41, 'BK-SANG-20260122041', 20, 'Dương Bình', 'user20@gmail.com', '0912503984', '2026-01-22', '2026-01-23', 4, 1, 6200000.00, NULL, 'COMPLETED', '2026-01-20 00:00:00'),
(42, 'BK-SANG-20260119042', 7, 'Dương Hải', 'user7@gmail.com', '0914610661', '2026-01-19', '2026-01-23', 3, 4, 9600000.00, NULL, 'CONFIRMED', '2026-01-16 00:00:00'),
(43, 'BK-SANG-20260325043', 6, 'Huỳnh Long', 'user6@gmail.com', '0916808967', '2026-03-25', '2026-03-26', 3, 1, 2400000.00, NULL, 'CONFIRMED', '2026-03-23 00:00:00'),
(44, 'BK-SANG-20260218044', 12, 'Ngô Hùng', 'user12@gmail.com', '0919022475', '2026-02-18', '2026-02-22', 1, 4, 6800000.00, NULL, 'CANCELLED', '2026-02-11 00:00:00'),
(45, 'BK-SANG-20260112045', 10, 'Ngô Phong', 'user10@gmail.com', '0913606138', '2026-01-12', '2026-01-15', 3, 3, 3600000.00, NULL, 'COMPLETED', '2026-01-06 00:00:00'),
(46, 'BK-SANG-20260605046', 7, 'Đỗ Anh', 'user7@gmail.com', '0914087226', '2026-06-05', '2026-06-09', 2, 4, 8600000.00, NULL, 'COMPLETED', '2026-06-03 00:00:00'),
(47, 'BK-SANG-20260131047', 21, 'Hoàng Yến', 'user21@gmail.com', '0913237134', '2026-01-31', '2026-02-04', 3, 4, 38000000.00, NULL, 'COMPLETED', '2026-01-22 00:00:00'),
(48, 'BK-SANG-20260206048', 6, 'Bùi Châu', 'user6@gmail.com', '0915936286', '2026-02-06', '2026-02-09', 1, 3, 8700000.00, NULL, 'COMPLETED', '2026-02-02 00:00:00'),
(49, 'BK-SANG-20260713049', 10, 'Lý Bình', 'user10@gmail.com', '0916801777', '2026-07-13', '2026-07-17', 4, 4, 31200000.00, NULL, 'CANCELLED', '2026-07-05 00:00:00'),
(50, 'BK-SANG-20260417050', 5, 'Vũ Hải', 'user5@gmail.com', '0913058964', '2026-04-17', '2026-04-21', 4, 4, 7000000.00, NULL, 'COMPLETED', '2026-04-07 00:00:00'),
(51, 'BK-SANG-20260305051', 17, 'Lê Giang', 'user17@gmail.com', '0912437759', '2026-03-05', '2026-03-06', 3, 1, 1200000.00, NULL, 'CANCELLED', '2026-02-24 00:00:00');

-- BOOKING_DETAILS
REPLACE INTO `booking_details` (`id`, `booking_id`, `room_id`, `price_per_night`, `subtotal`) VALUES
(2, 2, 1, 1850000.00, 5550000.00),
(3, 3, 18, 2150000.00, 4300000.00),
(4, 4, 6, 2900000.00, 11600000.00),
(5, 5, 2, 5500000.00, 5500000.00),
(6, 6, 18, 2150000.00, 4300000.00),
(7, 7, 11, 1750000.00, 7000000.00),
(8, 8, 6, 2900000.00, 11600000.00),
(9, 9, 16, 6200000.00, 6200000.00),
(10, 10, 3, 2200000.00, 4400000.00),
(11, 11, 10, 2900000.00, 5800000.00),
(12, 12, 5, 1600000.00, 1600000.00),
(13, 13, 14, 3800000.00, 15200000.00),
(14, 14, 6, 2900000.00, 5800000.00),
(15, 15, 2, 5500000.00, 11000000.00),
(16, 16, 17, 1450000.00, 4350000.00),
(17, 17, 16, 6200000.00, 6200000.00),
(18, 18, 5, 1600000.00, 3200000.00),
(19, 19, 19, 1700000.00, 5100000.00),
(20, 20, 6, 2900000.00, 11600000.00),
(21, 21, 3, 2200000.00, 6600000.00),
(22, 22, 8, 1200000.00, 1200000.00),
(23, 23, 13, 2400000.00, 7200000.00),
(24, 24, 11, 1750000.00, 5250000.00),
(25, 25, 10, 2900000.00, 8700000.00),
(26, 26, 14, 3800000.00, 3800000.00),
(27, 27, 20, 5200000.00, 15600000.00),
(28, 28, 13, 2400000.00, 7200000.00),
(29, 29, 14, 3800000.00, 15200000.00),
(30, 30, 10, 2900000.00, 5800000.00),
(31, 31, 12, 9500000.00, 19000000.00),
(32, 32, 11, 1750000.00, 5250000.00),
(33, 33, 8, 1200000.00, 1200000.00),
(34, 34, 16, 6200000.00, 12400000.00),
(35, 35, 12, 9500000.00, 38000000.00),
(36, 36, 12, 9500000.00, 38000000.00),
(37, 37, 16, 6200000.00, 12400000.00),
(38, 38, 12, 9500000.00, 28500000.00),
(39, 39, 10, 2900000.00, 11600000.00),
(40, 40, 12, 9500000.00, 28500000.00),
(41, 41, 16, 6200000.00, 6200000.00),
(42, 42, 13, 2400000.00, 9600000.00),
(43, 43, 13, 2400000.00, 2400000.00),
(44, 44, 19, 1700000.00, 6800000.00),
(45, 45, 8, 1200000.00, 3600000.00),
(46, 46, 18, 2150000.00, 8600000.00),
(47, 47, 12, 9500000.00, 38000000.00),
(48, 48, 6, 2900000.00, 8700000.00),
(49, 49, 9, 7800000.00, 31200000.00),
(50, 50, 11, 1750000.00, 7000000.00),
(51, 51, 8, 1200000.00, 1200000.00);

-- PAYMENTS
REPLACE INTO `payments` (`id`, `booking_id`, `transaction_no`, `amount`, `payment_method`, `payment_status`) VALUES
(2, 2, 'VNPAY-TRANS-814258', 5550000.00, 'VNPAY_SIMULATION', 'PAID'),
(3, 3, 'VNPAY-TRANS-559858', 4300000.00, 'VNPAY_SIMULATION', 'PAID'),
(4, 4, 'VNPAY-TRANS-484392', 11600000.00, 'VNPAY_SIMULATION', 'PAID'),
(6, 6, 'VNPAY-TRANS-146726', 4300000.00, 'VNPAY_SIMULATION', 'PAID'),
(9, 9, 'VNPAY-TRANS-463429', 6200000.00, 'VNPAY_SIMULATION', 'PAID'),
(10, 10, 'VNPAY-TRANS-108725', 4400000.00, 'VNPAY_SIMULATION', 'PAID'),
(11, 11, 'VNPAY-TRANS-770858', 5800000.00, 'VNPAY_SIMULATION', 'PAID'),
(12, 12, 'VNPAY-TRANS-133661', 1600000.00, 'VNPAY_SIMULATION', 'PAID'),
(13, 13, 'VNPAY-TRANS-646555', 15200000.00, 'VNPAY_SIMULATION', 'PAID'),
(14, 14, 'VNPAY-TRANS-908811', 5800000.00, 'VNPAY_SIMULATION', 'PAID'),
(15, 15, 'VNPAY-TRANS-849840', 11000000.00, 'VNPAY_SIMULATION', 'PAID'),
(16, 16, 'VNPAY-TRANS-913297', 4350000.00, 'VNPAY_SIMULATION', 'PAID'),
(17, 17, 'VNPAY-TRANS-357893', 6200000.00, 'VNPAY_SIMULATION', 'PAID'),
(18, 18, 'VNPAY-TRANS-758037', 3200000.00, 'VNPAY_SIMULATION', 'PAID'),
(19, 19, 'VNPAY-TRANS-202811', 5100000.00, 'VNPAY_SIMULATION', 'PAID'),
(21, 21, 'VNPAY-TRANS-437803', 6600000.00, 'VNPAY_SIMULATION', 'PAID'),
(22, 22, 'VNPAY-TRANS-517046', 1200000.00, 'VNPAY_SIMULATION', 'PAID'),
(23, 23, 'VNPAY-TRANS-134421', 7200000.00, 'VNPAY_SIMULATION', 'PAID'),
(24, 24, 'VNPAY-TRANS-603003', 5250000.00, 'VNPAY_SIMULATION', 'PAID'),
(25, 25, 'VNPAY-TRANS-487039', 8700000.00, 'VNPAY_SIMULATION', 'PAID'),
(26, 26, 'VNPAY-TRANS-184736', 3800000.00, 'VNPAY_SIMULATION', 'PAID'),
(27, 27, 'VNPAY-TRANS-123512', 15600000.00, 'VNPAY_SIMULATION', 'PAID'),
(28, 28, 'VNPAY-TRANS-759885', 7200000.00, 'VNPAY_SIMULATION', 'PAID'),
(29, 29, 'VNPAY-TRANS-292072', 15200000.00, 'VNPAY_SIMULATION', 'PAID'),
(30, 30, 'VNPAY-TRANS-391416', 5800000.00, 'VNPAY_SIMULATION', 'PAID'),
(31, 31, 'VNPAY-TRANS-778543', 19000000.00, 'VNPAY_SIMULATION', 'PAID'),
(33, 33, 'VNPAY-TRANS-546174', 1200000.00, 'VNPAY_SIMULATION', 'PAID'),
(34, 34, 'VNPAY-TRANS-987218', 12400000.00, 'VNPAY_SIMULATION', 'PAID'),
(35, 35, 'VNPAY-TRANS-869702', 38000000.00, 'VNPAY_SIMULATION', 'PAID'),
(36, 36, 'VNPAY-TRANS-289746', 38000000.00, 'VNPAY_SIMULATION', 'PAID'),
(37, 37, 'VNPAY-TRANS-666295', 12400000.00, 'VNPAY_SIMULATION', 'PAID'),
(38, 38, 'VNPAY-TRANS-763055', 28500000.00, 'VNPAY_SIMULATION', 'PAID'),
(39, 39, 'VNPAY-TRANS-547129', 11600000.00, 'VNPAY_SIMULATION', 'PAID'),
(41, 41, 'VNPAY-TRANS-945196', 6200000.00, 'VNPAY_SIMULATION', 'PAID'),
(42, 42, 'VNPAY-TRANS-874507', 9600000.00, 'VNPAY_SIMULATION', 'PAID'),
(43, 43, 'VNPAY-TRANS-342590', 2400000.00, 'VNPAY_SIMULATION', 'PAID'),
(45, 45, 'VNPAY-TRANS-367721', 3600000.00, 'VNPAY_SIMULATION', 'PAID'),
(46, 46, 'VNPAY-TRANS-169590', 8600000.00, 'VNPAY_SIMULATION', 'PAID'),
(47, 47, 'VNPAY-TRANS-588988', 38000000.00, 'VNPAY_SIMULATION', 'PAID'),
(48, 48, 'VNPAY-TRANS-957044', 8700000.00, 'VNPAY_SIMULATION', 'PAID'),
(50, 50, 'VNPAY-TRANS-722769', 7000000.00, 'VNPAY_SIMULATION', 'PAID');

-- REVIEWS
REPLACE INTO `reviews` (`id`, `user_id`, `homestay_id`, `booking_id`, `rating`, `comment`, `created_at`) VALUES
(11, 13, 2, 11, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-04-24 00:00:00'),
(13, 6, 3, 13, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-05-23 00:00:00'),
(14, 5, 4, 14, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-07-09 00:00:00'),
(15, 11, 1, 15, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-04-28 00:00:00'),
(16, 5, 4, 16, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-05-21 00:00:00'),
(18, 3, 3, 18, 3, 'Bình thường, hơi ồn nhưng tạm ổn.', '2026-05-18 00:00:00'),
(19, 12, 4, 19, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-01-25 00:00:00'),
(21, 12, 2, 21, 3, 'Bình thường, hơi ồn nhưng tạm ổn.', '2026-05-21 00:00:00'),
(25, 17, 2, 25, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-07-23 00:00:00'),
(26, 5, 3, 26, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-05-05 00:00:00'),
(28, 2, 3, 28, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-06-03 00:00:00'),
(29, 2, 3, 29, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-06-12 00:00:00'),
(30, 13, 2, 30, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-06-29 00:00:00'),
(33, 12, 1, 33, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-07-11 00:00:00'),
(34, 9, 3, 34, 3, 'Bình thường, hơi ồn nhưng tạm ổn.', '2026-01-09 00:00:00'),
(35, 3, 2, 35, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-05-29 00:00:00'),
(39, 12, 2, 39, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-06-07 00:00:00'),
(41, 20, 3, 41, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-01-24 00:00:00'),
(45, 10, 1, 45, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-01-16 00:00:00'),
(46, 7, 4, 46, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-06-10 00:00:00'),
(48, 6, 4, 48, 4, 'Khá tốt, view đẹp, sạch sẽ.', '2026-02-10 00:00:00'),
(50, 5, 2, 50, 5, 'Rất tuyệt vời, tôi sẽ quay lại!', '2026-04-22 00:00:00');

SET FOREIGN_KEY_CHECKS = 1;
