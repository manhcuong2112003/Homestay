package com.sang.homestay.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.sang.homestay.entity.Booking;
import com.sang.homestay.entity.BookingDetail;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

@Service
public class PdfInvoiceService {

    public byte[] generateBookingInvoicePdf(Booking booking) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4, 36, 36, 36, 36);
            PdfWriter.getInstance(document, out);
            document.open();

            // Fonts
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, new Color(15, 32, 67));
            Font subtitleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, new Color(184, 134, 11));
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);
            Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.BLACK);
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);

            // Title Header
            Paragraph brandTitle = new Paragraph("SANG HOMESTAY & LUXURY RETREATS", titleFont);
            brandTitle.setAlignment(Element.ALIGN_CENTER);
            document.add(brandTitle);

            Paragraph slogan = new Paragraph("Experience Serenity, Authentic Living, Noble Hospitality & Graceful Memories", subtitleFont);
            slogan.setAlignment(Element.ALIGN_CENTER);
            slogan.setSpacingAfter(20);
            document.add(slogan);

            // Booking Summary Table
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);

            // Header Cell
            PdfPCell cellHeader = new PdfPCell(new Phrase("BOOKING CONFIRMATION INVOICE", headerFont));
            cellHeader.setBackgroundColor(new Color(15, 32, 67));
            cellHeader.setColspan(2);
            cellHeader.setPadding(8);
            cellHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cellHeader);

            addTableRow(table, "Booking Code:", booking.getBookingCode(), boldFont, normalFont);
            addTableRow(table, "Customer Name:", booking.getCustomerName(), boldFont, normalFont);
            addTableRow(table, "Customer Email:", booking.getCustomerEmail(), boldFont, normalFont);
            addTableRow(table, "Customer Phone:", booking.getCustomerPhone(), boldFont, normalFont);
            addTableRow(table, "Check-in Date:", booking.getCheckInDate().toString(), boldFont, normalFont);
            addTableRow(table, "Check-out Date:", booking.getCheckOutDate().toString(), boldFont, normalFont);
            addTableRow(table, "Total Nights:", String.valueOf(booking.getTotalNights()), boldFont, normalFont);
            addTableRow(table, "Guests:", String.valueOf(booking.getNumGuests()) + " Guest(s)", boldFont, normalFont);

            if (booking.getDetails() != null && !booking.getDetails().isEmpty()) {
                BookingDetail detail = booking.getDetails().get(0);
                if (detail.getRoom() != null) {
                    addTableRow(table, "Homestay:", detail.getRoom().getHomestay().getName(), boldFont, normalFont);
                    addTableRow(table, "Room Name:", detail.getRoom().getName() + " (" + detail.getRoom().getRoomNumber() + ")", boldFont, normalFont);
                }
            }

            BigDecimal orig = booking.getOriginalPrice() != null ? booking.getOriginalPrice() : booking.getTotalPrice();
            addTableRow(table, "Original Price:", String.format("%,.0f VNĐ", orig), boldFont, normalFont);

            if (booking.getPromotionCode() != null && !booking.getPromotionCode().isBlank()) {
                String promoInfo = String.format("Voucher %s (Discount %d%% = -%,.0f VNĐ)", 
                        booking.getPromotionCode(), 
                        booking.getDiscountPercent() != null ? booking.getDiscountPercent() : 0, 
                        booking.getDiscountAmount() != null ? booking.getDiscountAmount() : BigDecimal.ZERO);
                addTableRow(table, "Voucher Applied:", promoInfo, boldFont, normalFont);
            }

            addTableRow(table, "Total Price Paid:", String.format("%,.0f VNĐ", booking.getTotalPrice()), boldFont, subtitleFont);
            addTableRow(table, "Status:", booking.getStatus(), boldFont, normalFont);

            table.setSpacingAfter(20);
            document.add(table);

            // Footer Note
            Paragraph footer = new Paragraph("Thank you for choosing SANG Homestay! We look forward to welcoming you.", subtitleFont);
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            return out.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return new byte[0];
        }
    }

    private void addTableRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setPadding(6);
        labelCell.setBackgroundColor(new Color(245, 247, 250));
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value != null ? value : "", valueFont));
        valueCell.setPadding(6);
        table.addCell(valueCell);
    }
}
