package com.healthcare.etoken.service;

import com.healthcare.etoken.model.EToken;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class PdfReportService {

    private final QRCodeService qrCodeService;

    public PdfReportService(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    public byte[] generateTokenPdf(EToken token) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Document document = new Document(PageSize.A5, 30, 30, 30, 30);
            PdfWriter.getInstance(document, baos);

            document.open();

            // Fonts
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, new Color(13, 110, 253));
            Font subTitleFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY);
            Font tokenFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 32, new Color(30, 41, 59));
            Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.DARK_GRAY);
            Font valueFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);

            // Header Banner
            Paragraph header = new Paragraph("HEALTHCARE E-TOKEN PASS", titleFont);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);

            Paragraph subHeader = new Paragraph("Digital Outpatient Queue Pass", subTitleFont);
            subHeader.setAlignment(Element.ALIGN_CENTER);
            subHeader.setSpacingAfter(15);
            document.add(subHeader);

            // Token Number Display
            Paragraph tokenDisplay = new Paragraph(token.getTokenNumber(), tokenFont);
            tokenDisplay.setAlignment(Element.ALIGN_CENTER);
            tokenDisplay.setSpacingAfter(10);
            document.add(tokenDisplay);

            // Details Table
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{35, 65});
            table.setSpacingAfter(15);

            addTableRow(table, "Patient Name:", token.getPatient().getFullName(), labelFont, valueFont);
            addTableRow(table, "Patient Email:", token.getPatient().getEmail(), labelFont, valueFont);
            addTableRow(table, "Department:", token.getDepartment().getName() + " (" + token.getDepartment().getCode() + ")", labelFont, valueFont);
            addTableRow(table, "Doctor:", "Dr. " + token.getDoctor().getUser().getFullName(), labelFont, valueFont);
            addTableRow(table, "Room Number:", token.getDoctor().getRoomNumber(), labelFont, valueFont);
            addTableRow(table, "Appointment Date:", token.getAppointmentDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy")), labelFont, valueFont);
            if (token.getEstimatedTime() != null) {
                addTableRow(table, "Estimated Time:", token.getEstimatedTime().format(DateTimeFormatter.ofPattern("hh:mm a")), labelFont, valueFont);
            }
            addTableRow(table, "Status:", token.getStatus().name(), labelFont, valueFont);

            document.add(table);

            // Add QR Code
            byte[] qrBytes = qrCodeService.generateQRCodeImage(token.getTokenUuid() != null ? token.getTokenUuid() : token.getTokenNumber(), 120, 120);
            Image qrImage = Image.getInstance(qrBytes);
            qrImage.setAlignment(Element.ALIGN_CENTER);
            qrImage.scaleToFit(100, 100);
            document.add(qrImage);

            Paragraph footerNote = new Paragraph("Please present this digital pass or QR code at Room " + token.getDoctor().getRoomNumber() + " when your token is called.", subTitleFont);
            footerNote.setAlignment(Element.ALIGN_CENTER);
            footerNote.setSpacingBefore(10);
            document.add(footerNote);

            document.close();
            return baos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF for token", e);
        }
    }

    private void addTableRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell cellLabel = new PdfPCell(new Phrase(label, labelFont));
        cellLabel.setBorder(Rectangle.NO_BORDER);
        cellLabel.setPadding(4);

        PdfPCell cellValue = new PdfPCell(new Phrase(value != null ? value : "-", valueFont));
        cellValue.setBorder(Rectangle.NO_BORDER);
        cellValue.setPadding(4);

        table.addCell(cellLabel);
        table.addCell(cellValue);
    }
}
