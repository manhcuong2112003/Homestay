package com.sang.homestay.service;

import com.sang.homestay.entity.Booking;

public interface EmailService {
    void sendWelcomeEmail(String toEmail, String fullName);
    void sendBookingConfirmationWithPdf(Booking booking, byte[] pdfBytes);
    void sendRandomPasswordEmail(String toEmail, String fullName, String newRandomPassword);
    void sendAdminPasswordChangedEmail(String toEmail, String fullName, String newPassword);
    void sendAdminNotificationEmail(String subject, String detailsHtml);
    void sendVipUpgradeEmail(String toEmail, String fullName, String newRank);
    boolean sendContactEmail(String senderName, String senderEmail, String senderPhone, String subject, String message);
}
