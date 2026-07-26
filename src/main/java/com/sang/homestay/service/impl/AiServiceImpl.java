package com.sang.homestay.service.impl;

import com.sang.homestay.dto.ChatResponseDTO;
import com.sang.homestay.entity.AiLog;
import com.sang.homestay.entity.ChatHistory;
import com.sang.homestay.entity.Homestay;
import com.sang.homestay.entity.Room;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.AiLogRepository;
import com.sang.homestay.repository.ChatHistoryRepository;
import com.sang.homestay.repository.HomestayRepository;
import com.sang.homestay.repository.UserRepository;
import com.sang.homestay.service.AiService;
import com.sang.homestay.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiServiceImpl implements AiService {

    private final HomestayRepository homestayRepository;
    private final ChatHistoryRepository chatHistoryRepository;
    private final AiLogRepository aiLogRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    @Value("${gemini.api.key:}")
    private String apiKey;

    @Value("${gemini.api.url:https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public ChatResponseDTO processChat(String prompt, String username, String sessionId) {
        long startTime = System.currentTimeMillis();
        String responseText = "";
        boolean fallback = false;
        String modelName = "gemini-1.5-flash";

        if (sessionId == null || sessionId.isBlank()) {
            sessionId = "SESSION-" + UUID.randomUUID().toString().substring(0, 8);
        }

        String promptLower = prompt.toLowerCase();

        // 1. ACTION: Password Reset via AI
        if (promptLower.contains("đổi mật khẩu") || promptLower.contains("reset password") || 
            promptLower.contains("quên mật khẩu") || promptLower.contains("tạo mật khẩu mới") ||
            promptLower.contains("gửi mật khẩu")) {

            if (username != null && !username.isBlank() && !username.equals("anonymousUser")) {
                try {
                    User currentUser = userService.findByUsername(username);
                    userService.requestRandomPassword(username);
                    responseText = "🔑 **TÍNH NĂNG ĐỔI MẬT KHẨU TỰ ĐỘNG BỞI AI TRỢ LÝ SANG HOMESTAY**\n\n" +
                            "Tôi đã thực thi tạo mật khẩu mới theo yêu cầu của bạn!\n" +
                            "- **Trạng thái:** Thành công!\n" +
                            "- **Tài khoản:** " + currentUser.getUsername() + " (" + currentUser.getFullName() + ")\n" +
                            "- **Cơ chế:** Đã khởi tạo ngẫu nhiên một Mật khẩu mới 8 ký tự.\n" +
                            "- **Email nhận:** Mật khẩu 8 ký tự vừa được gửi trực tiếp về email **" + currentUser.getEmail() + "** của bạn. Vui lòng kiểm tra hộp thư Inbox/Spam!";
                    return saveAndBuildResponse(prompt, username, sessionId, responseText, "SANG AI-Action Engine", false, startTime);
                } catch (Exception e) {
                    responseText = "⚠️ Có lỗi xảy ra khi tự động đổi mật khẩu: " + e.getMessage();
                }
            } else {
                responseText = "⚠️ **Bạn chưa đăng nhập.** Vui lòng [đăng nhập tài khoản](http://localhost:8080/login) để thực hiện đổi mật khẩu!";
                return saveAndBuildResponse(prompt, username, sessionId, responseText, "SANG AI-Assistant", false, startTime);
            }
        }

        // 1.5 ACTION: Booking Cancellation Guidance & Safety Slogan
        if (promptLower.contains("hủy phòng") || promptLower.contains("huy phong") || 
            promptLower.contains("hủy đơn") || promptLower.contains("huy don") || 
            promptLower.contains("hủy đặt") || promptLower.contains("huy dat") ||
            promptLower.contains("đổi lịch") || promptLower.contains("hoàn tiền")) {

            responseText = "🛡️ **TƯ VẤN QUY TRÌNH HỦY PHÒNG AN TOÀN & BẢO VỆ QUYỀN LỢI KHÁCH HÀNG**\n\n" +
                    "Để đảm bảo sự an toàn tuyệt đối và bảo vệ chính sách hoàn tiền / đổi lịch tốt nhất cho Quý khách:\n\n" +
                    "⚠️ **Hệ thống AI không tự ý hủy đơn đặt phòng tự động** nhằm tránh các thao tác nhầm lẫn gây ảnh hưởng tới chuyến đi của bạn.\n\n" +
                    "📞 **CÁCH HỦY PHÒNG AN TOÀN VÀ NHANH CHÓNG:**\n" +
                    "- **Vui lòng liên hệ trực tiếp Chuyên Viên Tư Vấn Hỗ Trợ 24/7:**\n" +
                    "  - 📱 **Hotline / Zalo Hỗ Trợ:** **`0912.345.678`** (Hoặc `1900.6868`)\n" +
                    "  - 📧 **Email Hỗ Trợ Admin:** `vincent.hym.3@gmail.com`\n" +
                    "  - 📋 **Quản lý đơn hàng:** Quý khách có thể xem lại thông tin đơn tại [Lịch Sử Đặt Phòng](http://localhost:8080/bookings/history).\n\n" +
                    "📣 **KHẨU HIỆU AN TOÀN SANG HOMESTAY:**\n" +
                    "*\"Để đảm bảo an toàn tuyệt đối và quyền lợi hoàn tiền / đổi lịch tốt nhất cho Quý khách, vui lòng liên hệ trực tiếp Chuyên Viên Tư Vấn qua Hotline / Zalo 0912.345.678 để được hỗ trợ thủ tục hủy phòng nhanh nhất!\"*";
            return saveAndBuildResponse(prompt, username, sessionId, responseText, "SANG AI-Safety Advisor", false, startTime);
        }

        // 2. Call Gemini API if Key is present, otherwise use Database-Driven Intelligent Consultation Engine
        if (apiKey != null && !apiKey.isBlank() && !apiKey.startsWith("YOUR_")) {
            try {
                responseText = callGeminiApi(prompt);
            } catch (Exception e) {
                e.printStackTrace();
                fallback = true;
                responseText = buildDatabaseDrivenConsultation(prompt);
            }
        } else {
            fallback = true;
            responseText = buildDatabaseDrivenConsultation(prompt);
        }

        return saveAndBuildResponse(prompt, username, sessionId, responseText, fallback ? "SANG Smart-Consult Engine" : modelName, fallback, startTime);
    }

    private ChatResponseDTO saveAndBuildResponse(String prompt, String username, String sessionId, String responseText, String modelName, boolean fallback, long startTime) {
        long latency = System.currentTimeMillis() - startTime;

        User user = null;
        if (username != null && !username.isBlank() && !username.equals("anonymousUser")) {
            user = userRepository.findByUsername(username).orElse(null);
        }

        ChatHistory chatHistory = ChatHistory.builder()
                .user(user)
                .sessionId(sessionId)
                .userMessage(prompt)
                .aiResponse(responseText)
                .build();
        chatHistoryRepository.save(chatHistory);

        AiLog log = AiLog.builder()
                .modelName(modelName)
                .latencyMs(latency)
                .statusCode(200)
                .build();
        aiLogRepository.save(log);

        return ChatResponseDTO.builder()
                .response(responseText)
                .modelUsed(modelName)
                .fallbackUsed(fallback)
                .build();
    }

    private String callGeminiApi(String prompt) {
        String fullUrl = apiUrl + "?key=" + apiKey;

        List<Homestay> homestays = homestayRepository.findAll();
        StringBuilder dbContext = new StringBuilder();
        dbContext.append("DƯỚI ĐÂY LÀ DANH SÁCH DỮ LIỆU HOMESTAY VÀ PHÒNG THỰC TẾ TRONG HỆ THỐNG SANG HOMESTAY:\n\n");

        for (Homestay h : homestays) {
            dbContext.append("🏠 HOMESTAY: ").append(h.getName()).append(" - Thành phố: ").append(h.getCity()).append("\n");
            dbContext.append("   Địa chỉ: ").append(h.getAddress()).append("\n");
            dbContext.append("   Mô tả: ").append(h.getDescription()).append("\n");
            dbContext.append("   Link xem chi tiết: http://localhost:8080/homestays/").append(h.getSlug()).append("\n");
            dbContext.append("   Danh sách phòng:\n");
            if (h.getRooms() != null && !h.getRooms().isEmpty()) {
                for (Room r : h.getRooms()) {
                    dbContext.append("     + ").append(r.getName())
                            .append(" (Mã: ").append(r.getRoomNumber()).append(")")
                            .append(" - Giá: ").append(String.format("%,.0f", r.getPricePerNight())).append(" VNĐ/đêm")
                            .append(" | Sức chứa: ").append(r.getCapacity()).append(" người")
                            .append(" | Trạng thái: ").append(r.getAvailable() ? "Còn trống" : "Đã được đặt").append("\n");
                }
            } else {
                dbContext.append("     (Chưa có phòng)\n");
            }
            dbContext.append("\n");
        }

        String systemPrompt = "Bạn là AI Trợ Lý Tư Vấn Đặt Phòng Thông Minh thuộc hệ thống 'SANG Homestay & Luxury Retreats'.\n" +
                "Nhiệm vụ của bạn là tư vấn cho khách hàng dựa trên dữ liệu phòng thực tế dưới đây. Bạn luôn nói chuyện lịch sự, ấm áp, chuyên nghiệp và đưa đường link http://localhost:8080/homestays/{slug} để người dùng bấm vào xem.\n" +
                "Đồng thời, bạn có khả năng hỗ trợ đổi mật khẩu tự động gửi về email cho người dùng.\n\n" +
                dbContext.toString() +
                "CÂU HỎI CỦA KHÁCH HÀNG: " + prompt;

        Map<String, Object> requestBody = new HashMap<>();
        List<Map<String, Object>> contents = new ArrayList<>();
        Map<String, Object> contentMap = new HashMap<>();
        List<Map<String, String>> parts = new ArrayList<>();

        Map<String, String> part = new HashMap<>();
        part.put("text", systemPrompt);
        parts.add(part);

        contentMap.put("parts", parts);
        contents.add(contentMap);
        requestBody.put("contents", contents);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
        @SuppressWarnings("rawtypes")
        ResponseEntity<Map> response = restTemplate.postForEntity(fullUrl, entity, Map.class);

        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            @SuppressWarnings("rawtypes")
            Map body = response.getBody();
            @SuppressWarnings("rawtypes")
            List candidates = (List) body.get("candidates");
            if (candidates != null && !candidates.isEmpty()) {
                @SuppressWarnings("rawtypes")
                Map firstCandidate = (Map) candidates.get(0);
                @SuppressWarnings("rawtypes")
                Map contentObj = (Map) firstCandidate.get("content");
                @SuppressWarnings("rawtypes")
                List partsList = (List) contentObj.get("parts");
                if (partsList != null && !partsList.isEmpty()) {
                    @SuppressWarnings("rawtypes")
                    Map firstPart = (Map) partsList.get(0);
                    return (String) firstPart.get("text");
                }
            }
        }
        return buildDatabaseDrivenConsultation(prompt);
    }

    /**
     * DATABASE-DRIVEN INTELLIGENT AI CONSULTATION ENGINE
     * Parses real customer requirements (city, budget, guests, itinerary requests) and queries MySQL database.
     */
    private String buildDatabaseDrivenConsultation(String prompt) {
        String lower = prompt.toLowerCase();

        // Check if user is asking for Travel Itinerary (Lập lịch trình du lịch)
        if (lower.contains("lịch trình") || lower.contains("chơi gì") || lower.contains("đi đâu") || lower.contains("gợi ý lịch trình")) {
            return generateTravelItinerary(lower);
        }

        // Parse City Target
        String targetCity = null;
        if (lower.contains("sa pa") || lower.contains("sapa")) targetCity = "Sa Pa";
        else if (lower.contains("đà lạt") || lower.contains("da lat")) targetCity = "Đà Lạt";
        else if (lower.contains("nha trang")) targetCity = "Nha Trang";
        else if (lower.contains("phú quốc") || lower.contains("phu quoc")) targetCity = "Phú Quốc";
        else if (lower.contains("hội an") || lower.contains("hoi an")) targetCity = "Hội An";
        else if (lower.contains("ninh bình") || lower.contains("ninh binh")) targetCity = "Ninh Bình";
        else if (lower.contains("hà nội") || lower.contains("ha noi")) targetCity = "Hà Nội";

        // Parse Budget Threshold (e.g. <2 triệu, dưới 2.5tr, 3 triệu)
        BigDecimal maxBudget = null;
        Pattern pricePattern = Pattern.compile("(?i)(?:<|dưới|dối|tối đa|khoảng)?\\s*(\\d+(?:[.,]\\d+)?)\\s*(triệu|tr|trđ|trieu|k|ngàn|ngan)");
        Matcher mPrice = pricePattern.matcher(prompt);
        if (mPrice.find()) {
            try {
                double val = Double.parseDouble(mPrice.group(1).replace(",", "."));
                String unit = mPrice.group(2).toLowerCase();
                if (unit.contains("triệu") || unit.contains("tr") || unit.contains("trieu")) {
                    maxBudget = new BigDecimal(val * 1000000);
                } else if (unit.contains("k") || unit.contains("ngàn") || unit.contains("ngan")) {
                    maxBudget = new BigDecimal(val * 1000);
                }
            } catch (Exception ignored) {}
        }

        // Parse Guest Count (e.g. 2 người, 4 khách)
        int reqGuests = 1;
        Pattern guestPattern = Pattern.compile("(\\d+)\\s*(?:người|khách|nguoi|khach)");
        Matcher mGuest = guestPattern.matcher(prompt);
        if (mGuest.find()) {
            try {
                reqGuests = Integer.parseInt(mGuest.group(1));
            } catch (Exception ignored) {}
        }

        // Query Database Homestays
        List<Homestay> allHomestays = homestayRepository.findAll();
        final String searchCity = targetCity;
        final BigDecimal searchBudget = maxBudget;
        final int searchGuests = reqGuests;

        List<Homestay> filteredHomestays = allHomestays.stream()
                .filter(h -> searchCity == null || h.getCity().equalsIgnoreCase(searchCity) || h.getName().toLowerCase().contains(searchCity.toLowerCase()))
                .collect(Collectors.toList());

        if (filteredHomestays.isEmpty()) {
            filteredHomestays = allHomestays; // Fallback to all homestays if no city match
        }

        StringBuilder sb = new StringBuilder();
        sb.append("🤖 **SANG AI ASSISTANT - KẾT QUẢ TƯ VẤN THỰC TẾ**\n\n");
        sb.append("Dựa trên tiêu chí tìm kiếm của bạn:\n");
        if (targetCity != null) sb.append("📍 **Địa điểm:** ").append(targetCity).append("\n");
        if (maxBudget != null) sb.append("💰 **Ngân sách tối đa:** ").append(String.format("%,.0f", maxBudget)).append(" VNĐ/đêm\n");
        if (reqGuests > 1) sb.append("👥 **Sức chứa:** Từ ").append(reqGuests).append(" khách trở lên\n");
        sb.append("\n---\n");

        int count = 0;
        for (Homestay h : filteredHomestays) {
            List<Room> rooms = h.getRooms();
            if (rooms == null || rooms.isEmpty()) continue;

            for (Room r : rooms) {
                if (r.getCapacity() >= searchGuests) {
                    boolean priceOk = (searchBudget == null || r.getPricePerNight().compareTo(searchBudget) <= 0);

                    count++;
                    sb.append("\n🏠 **").append(count).append(". ").append(h.getName()).append("**");
                    if (priceOk) {
                        sb.append(" ✨ *(Phù hợp tiêu chí ngân sách!)*");
                    } else {
                        sb.append(" *(Giá niêm yết chuẩn resort)*");
                    }
                    sb.append("\n- 📍 **Địa chỉ:** ").append(h.getAddress()).append(", ").append(h.getCity());
                    sb.append("\n- 🛋️ **Loại phòng:** ").append(r.getName()).append(" (Sức chứa: ").append(r.getCapacity()).append(" người)");
                    sb.append("\n- 💵 **Giá niêm yết:** **").append(String.format("%,.0f", r.getPricePerNight())).append(" VNĐ / đêm**");
                    sb.append("\n- 🌟 **Đánh giá:** 4.9/5.0 (Resort 5 Sao)");
                    sb.append("\n- 👉 [Xem Chi Tiết & Đặt Phòng Ngay](http://localhost:8080/homestays/").append(h.getSlug()).append(")\n");

                    if (count >= 3) break; // Limit top 3 exact matches
                }
            }
            if (count >= 3) break;
        }

        if (count == 0) {
            sb.append("Hiện tại chưa có căn phòng có giá dưới ").append(maxBudget != null ? String.format("%,.0f", maxBudget) : "2.000.000").append(" VNĐ tại ").append(targetCity != null ? targetCity : "điểm đến của bạn").append(". ");
            sb.append("Tuy nhiên, hệ thống đề xuất căn Homestay cao cấp sau đang có khuyến mãi rất hấp dẫn:\n\n");
            Homestay sample = allHomestays.get(0);
            sb.append("🏡 **").append(sample.getName()).append("** (").append(sample.getCity()).append(")\n");
            sb.append("📍 Địa chỉ: ").append(sample.getAddress()).append("\n");
            sb.append("👉 [Bấm vào đây để xem chi tiết phòng](http://localhost:8080/homestays/").append(sample.getSlug()).append(")");
        } else {
            sb.append("\n💡 **Tư vấn từ AI:** Bạn có thể bấm thẳng vào liên kết ở trên để xem hình ảnh 8K, tiện nghi chi tiết và nhấn nút **Đặt Phòng Ngay** để giữ phòng tức thì!");
        }

        return sb.toString();
    }

    private String generateTravelItinerary(String lower) {
        String city = "Đà Lạt";
        if (lower.contains("sa pa") || lower.contains("sapa")) city = "Sa Pa";
        else if (lower.contains("phú quốc") || lower.contains("phu quoc")) city = "Phú Quốc";
        else if (lower.contains("nha trang")) city = "Nha Trang";
        else if (lower.contains("hội an") || lower.contains("hoi an")) city = "Hội An";
        else if (lower.contains("ninh bình") || lower.contains("ninh binh")) city = "Ninh Bình";

        return "🗺️ **GỢI Ý LỊCH TRÌNH DU LỊCH " + city.toUpperCase() + " 3 NGÀY 2 ĐÊM CHI TIẾT TỪ AI ASSISTANT**\n\n" +
                "📍 **NGÀY 1: CHECK-IN HOMESTAY & KHÁM PHÁ BẢN ĐỊA**\n" +
                "- **Sáng:** Di chuyển đến " + city + ", check-in thưởng thức trà đón khách tại hệ thống SANG Homestay.\n" +
                "- **Chiều:** Thăm quan các điểm check-in nổi tiếng và chụp ảnh hoàng hôn.\n" +
                "- **Tối:** Thưởng thức lẩu nướng đặc sản vùng miền, đi dạo ngắm cảnh về đêm.\n\n" +
                "⛰️ **NGÀY 2: SĂN MÂY & TRẢI NGHIỆM THIÊN NHIÊN HOÀNG GIA**\n" +
                "- **Sáng (5h30):** Đón bình minh, săn mây ngắm thiên nhiên tuyệt đẹp.\n" +
                "- **Trưa:** Thưởng thức bữa trưa bít tết & rượu vang tại nhà hàng đối tác SANG Luxury.\n" +
                "- **Chiều:** Trải nghiệm dịch vụ chèo thuyền / tắm suối khoáng nóng thư giãn.\n" +
                "- **Tối:** Tiệc nướng BBQ ấm cúng ngay tại sân vườn Villa Homestay.\n\n" +
                "☕ **NGÀY 3: CAFE CHECK-IN & MUA ĐẶC SẢN NỔI TIẾNG**\n" +
                "- **Sáng:** Thưởng thức cà phê ngắm cảnh panorama, mua quà lưu niệm.\n" +
                "- **Trưa:** Check-out homestay, hẹn gặp lại bạn trong chuyến nghỉ dưỡng tiếp theo!\n\n" +
                "👉 Bạn có thể xem ngay danh sách [Homestay tại " + city + "](http://localhost:8080/homestays?city=" + city + ") để đặt phòng giữ giá ưu đãi nhất!";
    }
}
