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

SET FOREIGN_KEY_CHECKS = 1;
