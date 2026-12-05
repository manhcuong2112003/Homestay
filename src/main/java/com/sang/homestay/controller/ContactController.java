package com.sang.homestay.controller;

import com.sang.homestay.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<Map<String, Object>> sendContact(@RequestBody Map<String, String> payload) {
        String name = payload.getOrDefault("name", "").trim();
        String email = payload.getOrDefault("email", "").trim();
        String phone = payload.getOrDefault("phone", "").trim();
        String subject = payload.getOrDefault("subject", "").trim();
        String message = payload.getOrDefault("message", "").trim();

        if (name.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Vui lòng nhập họ và tên của bạn."));
        }
        if (email.isEmpty() || !EMAIL_PATTERN.matcher(email).matches()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Vui lòng nhập địa chỉ email hợp lệ."));
        }
        if (message.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Vui lòng nhập nội dung cần hỗ trợ."));
        }

        boolean sent = emailService.sendContactEmail(name, email, phone, subject, message);
        if (sent) {
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Gửi email thành công! Đội ngũ SANG Homestay sẽ phản hồi bạn trong thời gian sớm nhất."
            ));
        }
        return ResponseEntity.status(500).body(Map.of(
                "success", false,
                "message", "Không thể gửi email lúc này do cấu hình máy chủ thư. Vui lòng thử lại sau hoặc gọi Hotline 1900 8899."
        ));
    }
}
