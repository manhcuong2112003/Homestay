package com.sang.homestay.service.impl;

import com.sang.homestay.entity.Booking;
import com.sang.homestay.service.EmailService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.admin.email:vincent.hym.3@gmail.com}")
    private String adminEmail;

    @Value("${spring.mail.username:vincent.hym.3@gmail.com}")
    private String fromEmail;

    @Override
    @Async
    public void sendWelcomeEmail(String toEmail, String fullName) {
        String subject = "Thư chào mừng thành viên mới - SANG Homestay & Luxury Retreats";
        String content = "<h3>Xin chào " + (fullName != null ? fullName : "Khách hàng") + ",</h3>" +
                "<p>Cảm ơn bạn đã đăng ký tài khoản thành công tại <b>SANG Homestay & Luxury Retreats</b>.</p>" +
                "<p>Chúc bạn có những trải nghiệm lưu trú tuyệt vời đậm chất <i>Serenity - Authentic - Noble - Grace</i>!</p>" +
                "<br/><p>Trân trọng,<br/><b>Đội ngũ SANG Homestay</b></p>";
        sendHtmlEmail(toEmail, subject, content, null, null);
    }

    @Override
    @Async
    public void sendBookingConfirmationWithPdf(Booking booking, byte[] pdfBytes) {
        String subject = "Hóa đơn xác nhận đặt phòng mã " + booking.getBookingCode() + " - SANG Homestay";
        String content = "<h3>Kính gửi " + booking.getCustomerName() + ",</h3>" +
                "<p>Cảm ơn bạn đã đặt phòng tại <b>SANG Homestay & Luxury Retreats</b>!</p>" +
                "<p><b>Thông tin đơn hàng:</b></p>" +
                "<ul>" +
                "<li><b>Mã đặt phòng:</b> " + booking.getBookingCode() + "</li>" +
                "<li><b>Ngày nhận phòng:</b> " + booking.getCheckInDate() + "</li>" +
                "<li><b>Ngày trả phòng:</b> " + booking.getCheckOutDate() + "</li>" +
                "<li><b>Tổng tiền:</b> " + String.format("%,.0f VNĐ", booking.getTotalPrice()) + "</li>" +
                "</ul>" +
                "<p>File hóa đơn đính kèm dạng PDF <b>invoice.pdf</b> chứa đầy đủ chi tiết mã xác nhận của bạn.</p>" +
                "<br/><p>Trân trọng,<br/><b>Đội ngũ SANG Homestay</b></p>";

        sendHtmlEmail(booking.getCustomerEmail(), subject, content, "invoice_" + booking.getBookingCode() + ".pdf", pdfBytes);
    }

    @Override
    @Async
    public void sendRandomPasswordEmail(String toEmail, String fullName, String newRandomPassword) {
        String subject = "Thông báo cấp lại mật khẩu mới - SANG Homestay";
        String content = "<h3>Kính gửi " + (fullName != null ? fullName : "Quý khách") + ",</h3>" +
                "<p>Bạn vừa thực hiện yêu cầu đổi mật khẩu tại <b>SANG Homestay & Luxury Retreats</b>.</p>" +
                "<p>Hệ thống đã tự động tạo mật khẩu mới gồm 8 ký tự cho tài khoản của bạn:</p>" +
                "<div style='background: #f8f9fa; padding: 15px; border-left: 4px solid #b8860b; margin: 15px 0;'>" +
                "<p style='margin: 0; font-size: 14px; color: #666;'>MẬT KHẨU MỚI (8 KÝ TỰ):</p>" +
                "<p style='margin: 5px 0 0 0; font-size: 26px; font-weight: bold; color: #0f2043; letter-spacing: 2px; font-family: monospace;'>" + newRandomPassword + "</p>" +
                "</div>" +
                "<p>Vui lòng sử dụng mật khẩu ngẫu nhiên 8 ký tự này cho lần đăng nhập tiếp theo.</p>" +
                "<br/><p>Trân trọng,<br/><b>Đội ngũ SANG Homestay</b></p>";

        sendHtmlEmail(toEmail, subject, content, null, null);
    }

    @Override
    @Async
    public void sendAdminPasswordChangedEmail(String toEmail, String fullName, String newPassword) {
        String subject = "Thông báo thay đổi mật khẩu quản trị viên - SANG Homestay";
        String content = "<div style='font-family: Arial, sans-serif; padding: 20px; color: #0F172A;'>" +
                "<h3 style='color: #B89028;'>SANG HOMESTAY & LUXURY RETREATS</h3>" +
                "<p>Kính gửi <b>" + (fullName != null ? fullName : "Nhân viên / Admin") + "</b>,</p>" +
                "<p>Quản trị viên (Admin) của hệ thống SANG Homestay đã thực hiện đổi mật khẩu mới cho tài khoản email <b>" + toEmail + "</b> của bạn.</p>" +
                "<div style='background: #F8FAFC; padding: 15px; border-left: 4px solid #D4AF37; margin: 15px 0; border-radius: 4px;'>" +
                "<p style='margin: 0; font-size: 13px; color: #64748B;'>MẬT KHẨU MỚI CỦA BẠN:</p>" +
                "<p style='margin: 5px 0 0 0; font-size: 24px; font-weight: bold; color: #0F172A; letter-spacing: 2px; font-family: monospace;'>" + newPassword + "</p>" +
                "</div>" +
                "<p>Vui lòng đăng nhập hệ thống tại <a href='http://localhost:8080/login'>http://localhost:8080/login</a> bằng mật khẩu mới này.</p>" +
                "<br/><p>Trân trọng,<br/><b>Ban Quản Trị SANG Homestay Platform</b></p>" +
                "</div>";

        sendHtmlEmail(toEmail, subject, content, null, null);
    }

    @Override
    @Async
    public void sendAdminNotificationEmail(String subject, String detailsHtml) {
        String fullSubject = "Thông báo quản trị hệ thống: " + subject;
        String content = "<div style='font-family: Arial, sans-serif; padding: 20px; color: #0F172A; max-width: 600px; border: 1px solid #e2e8f0; border-radius: 12px; background-color: #ffffff;'>" +
                "<h3 style='color: #0f2043; border-bottom: 2px solid #D4AF37; padding-bottom: 10px; margin-top: 0;'>THÔNG BÁO QUẢN TRỊ - SANG HOMESTAY</h3>" +
                "<div style='font-size: 15px; line-height: 1.6; margin-bottom: 20px;'>" + detailsHtml + "</div>" +
                "<div style='margin: 25px 0; text-align: center;'>" +
                "<a href='http://localhost:8080/admin/bookings' style='background-color: #0f2043; color: #ffffff; padding: 14px 28px; text-decoration: none; border-radius: 30px; font-weight: bold; font-size: 15px; display: inline-block; box-shadow: 0 4px 10px rgba(15, 32, 67, 0.2);'>Xem Quản Lý Đơn Đặt Phòng</a>" +
                "</div>" +
                "<hr style='margin-top: 25px; border: 0; border-top: 1px solid #e2e8f0;'/>" +
                "<p style='font-size: 12px; color: #64748B; margin-bottom: 0;'>Email này được phát tự động từ hệ thống SANG Homestay tới Quản trị viên: " + adminEmail + "</p>" +
                "</div>";

        sendHtmlEmail(adminEmail, fullSubject, content, null, null);
    }

    private void sendHtmlEmail(String toEmail, String subject, String bodyHtml, String attachmentName, byte[] attachmentBytes) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, attachmentBytes != null, "UTF-8");
            
            // Set Anti-Spam Encoded From & ReplyTo Headers
            jakarta.mail.internet.InternetAddress fromAddr = new jakarta.mail.internet.InternetAddress(fromEmail, "SANG Homestay Customer Care", "UTF-8");
            helper.setFrom(fromAddr);
            helper.setReplyTo(fromAddr);
            helper.setTo(toEmail);
            helper.setSubject(subject);

            // Append Standard Transactional Footer to reduce Spam Filter Score
            String footerHtml = "<div style='margin-top: 30px; border-top: 1px solid #eee; padding-top: 15px; font-size: 12px; color: #777; line-height: 1.5; text-align: center;'>"
                    + "<p style='margin: 0;'><b>SANG Homestay & Luxury Retreats Platform</b></p>"
                    + "<p style='margin: 3px 0;'>Địa chỉ: 12 Đặng Thái Thân, Phường 3, Thành phố Đà Lạt, Lâm Đồng</p>"
                    + "<p style='margin: 3px 0;'>Hotline Hỗ Trợ Khách Hàng 24/7: <b>0912.345.678</b> | Email: support@sanghomestay.vn</p>"
                    + "<p style='margin: 3px 0; color: #aaa; font-size: 11px;'>Đây là email tự động phục vụ giao dịch từ SANG Homestay. Vui lòng không trả lời trực tiếp email này.</p>"
                    + "</div>";

            String fullHtml = "<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333; margin: 0; padding: 10px;'>" 
                    + bodyHtml + footerHtml + "</body></html>";

            // Extract Clean Plain Text Version for Multipart Alternative (Crucial for Inbox Delivery)
            String plainText = bodyHtml.replaceAll("<[^>]*>", "").replaceAll("&nbsp;", " ").trim();
            helper.setText(plainText, fullHtml);

            if (attachmentName != null && attachmentBytes != null && attachmentBytes.length > 0) {
                helper.addAttachment(attachmentName, new ByteArrayResource(attachmentBytes));
            }

            mailSender.send(message);
            log.info("ANTI-SPAM OPTIMIZED EMAIL SENT SUCCESSFULLY to: {} | Subject: {}", toEmail, subject);
        } catch (Exception e) {
            log.warn("FAILED TO SEND REAL SMTP EMAIL (Fallback mode active) to: {} | Error: {}", toEmail, e.getMessage());
            log.info("=== FALLBACK EMAIL LOGGER ===\nTo: {}\nSubject: {}\nBody: {}\n=============================", toEmail, subject, bodyHtml);
        }
    }

    @Override
    @Async
    public void sendVipUpgradeEmail(String toEmail, String fullName, String newRank) {
        if (toEmail == null || toEmail.isBlank()) return;
        String subject = "Thư thông báo nâng hạng hội viên VIP - SANG Homestay";
        String html = "<div style='font-family: Arial, sans-serif; background-color: #ffffff; padding: 25px; border-radius: 12px; border: 2px solid #D4AF37; max-width: 600px; margin: 0 auto;'>"
                + "<div style='text-align: center; margin-bottom: 20px; border-bottom: 2px solid #0F1E36; pb-3;'>"
                + "<h2 style='color: #0F1E36; font-family: Georgia, serif; margin-bottom: 5px;'>SANG HOMESTAY VIP CLUB</h2>"
                + "<p style='color: #D4AF37; font-weight: bold; font-size: 15px; margin: 0;'>THƯ THÔNG BÁO NÂNG HẠNG HỘI VIÊN UY TÍN</p>"
                + "</div>"
                + "<div style='padding: 15px; margin-bottom: 20px;'>"
                + "<p style='font-size: 15px; color: #333;'>Kính gửi <b>" + (fullName != null ? fullName : "Quý khách") + "</b>,</p>"
                + "<p style='font-size: 15px; color: #555; line-height: 1.6;'>"
                + "SANG Homestay trân trọng chúc mừng bạn đã chính thức được nâng hạng lên <b>" + (newRank != null ? newRank : "HỘI VIÊN VIP") + "</b> sau những chuyến nghỉ dưỡng tuyệt vời cùng chúng tôi!"
                + "</p>"
                + "<div style='background-color: #0F1E36; color: #D4AF37; padding: 15px; border-radius: 8px; text-align: center; margin: 20px 0; font-weight: bold; font-size: 18px;'>"
                + "HẠNG HỘI VIÊN MỚI: " + (newRank != null ? newRank.toUpperCase() : "HỘI VIÊN VIP")
                + "</div>"
                + "<p style='font-size: 15px; color: #555; line-height: 1.6;'>"
                + "<b>Đặc quyền ưu đãi dành riêng cho bạn:</b><br/>"
                + "• Quyền sử dụng các mã giảm giá độc quyền dành riêng cho VIP (chiết khấu lên tới 30%).<br/>"
                + "• Ưu tiên nhận thông báo ưu đãi dịp Lễ, Tết và sinh nhật.<br/>"
                + "• Hỗ trợ ưu tiên từ trợ lý tư vấn AI Assistant và Đội ngũ Chăm sóc Khách hàng 24/7."
                + "</p>"
                + "</div>"
                + "<div style='text-align: center; margin-top: 25px;'>"
                + "<a href='http://localhost:8080/promotions' style='display: inline-block; background-color: #D4AF37; color: #0F1E36; padding: 12px 25px; text-decoration: none; border-radius: 25px; font-weight: bold;'>XEM ƯU ĐÃI VIP NGAY</a>"
                + "</div>"
                + "</div>";

        sendHtmlEmail(toEmail, subject, html, null, null);
    }

    @Override
    public boolean sendContactEmail(String senderName, String senderEmail, String senderPhone, String subject, String message) {
        String safeName = escapeHtml(senderName);
        String safeEmail = escapeHtml(senderEmail);
        String safePhone = (senderPhone != null && !senderPhone.isBlank()) ? escapeHtml(senderPhone) : "Không cung cấp";
        String safeSubject = (subject != null && !subject.isBlank()) ? escapeHtml(subject) : "Liên hệ hỗ trợ từ khách hàng";
        String safeMessage = escapeHtml(message).replace("\n", "<br/>");

        String mailSubject = "[SANG Homestay Liên Hệ] " + ((subject != null && !subject.isBlank()) ? subject.trim() : "Tin nhắn mới từ " + senderName.trim());
        String bodyHtml = "<div style='font-family: Arial, sans-serif; padding: 20px; border: 1px solid #d4af37; border-radius: 10px; max-width: 600px; background-color: #ffffff;'>"
                + "<h3 style='color: #0f2043; border-bottom: 2px solid #d4af37; padding-bottom: 10px; margin-top: 0;'>TIN NHẮN LIÊN HỆ TỪ KHÁCH HÀNG</h3>"
                + "<table style='width: 100%; border-collapse: collapse; margin-bottom: 16px; font-size: 14px;'>"
                + "<tr><td style='padding: 6px 0; color: #64748B; width: 130px;'><b>Họ và tên:</b></td><td style='padding: 6px 0; color: #0f2043;'>" + safeName + "</td></tr>"
                + "<tr><td style='padding: 6px 0; color: #64748B;'><b>Email khách:</b></td><td style='padding: 6px 0; color: #0f2043;'>" + safeEmail + "</td></tr>"
                + "<tr><td style='padding: 6px 0; color: #64748B;'><b>Số điện thoại:</b></td><td style='padding: 6px 0; color: #0f2043;'>" + safePhone + "</td></tr>"
                + "<tr><td style='padding: 6px 0; color: #64748B;'><b>Tiêu đề:</b></td><td style='padding: 6px 0; color: #0f2043;'>" + safeSubject + "</td></tr>"
                + "</table>"
                + "<div style='background: #f8fafc; border-left: 4px solid #d4af37; padding: 14px; border-radius: 6px; font-size: 14px; line-height: 1.6; color: #1e293b;'>"
                + safeMessage
                + "</div>"
                + "<p style='font-size: 12px; color: #64748B; margin-top: 16px; margin-bottom: 0;'>Bạn có thể bấm <b>Trả lời (Reply)</b> trực tiếp email này để phản hồi tới <b>" + safeEmail + "</b>.</p>"
                + "</div>";

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, false, "UTF-8");

            jakarta.mail.internet.InternetAddress fromAddr = new jakarta.mail.internet.InternetAddress(fromEmail, "SANG Homestay Contact Form", "UTF-8");
            helper.setFrom(fromAddr);
            helper.setReplyTo(new jakarta.mail.internet.InternetAddress(senderEmail.trim(), senderName.trim(), "UTF-8"));

            String primaryContactEmail = "buisang.14032003@gmail.com";
            if (adminEmail != null && !adminEmail.isBlank() && !adminEmail.equalsIgnoreCase(primaryContactEmail)) {
                helper.setTo(new String[]{primaryContactEmail, adminEmail});
            } else {
                helper.setTo(primaryContactEmail);
            }

            helper.setSubject(mailSubject);
            String plainText = "Khách hàng: " + senderName + " (" + senderEmail + ", SĐT: " + safePhone + ")\n"
                    + "Tiêu đề: " + ((subject != null && !subject.isBlank()) ? subject : "Liên hệ hỗ trợ") + "\n\n"
                    + message;
            helper.setText(plainText, "<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body>" + bodyHtml + "</body></html>");

            mailSender.send(mimeMessage);
            log.info("CONTACT EMAIL SENT SUCCESSFULLY from {} to admin/contact", senderEmail);
            return true;
        } catch (Exception e) {
            log.warn("FAILED TO SEND CONTACT SMTP EMAIL from {}: {}", senderEmail, e.getMessage());
            log.info("=== FALLBACK CONTACT EMAIL ===\nFrom: {} <{}>\nPhone: {}\nSubject: {}\nMessage: {}\n==============================",
                    senderName, senderEmail, safePhone, mailSubject, message);
            return false;
        }
    }

    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
