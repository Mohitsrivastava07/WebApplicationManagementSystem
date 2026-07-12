package com.registrationform.studentregistartionform.service;

import com.registrationform.studentregistartionform.entity.RegistrationForm;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;

@Service
public class RegistrationPdfService {

    public byte[] generateReceipt(RegistrationForm form) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            PDFont bold = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDFont regular = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            float margin = 50;
            float labelWidth = 160;
            float y = 780;
            float leading = 20;

            try (PDPageContentStream content = new PDPageContentStream(document, page)) {

                content.beginText();
                content.setFont(bold, 16);
                content.newLineAtOffset(margin, y);
                content.showText("Student Registration Receipt");
                content.endText();
                y -= leading * 1.5f;

                content.setLineWidth(0.5f);
                content.moveTo(margin, y);
                content.lineTo(545, y);
                content.stroke();
                y -= leading;

                String regDate = form.getRegDate() != null
                        ? new SimpleDateFormat("dd-MM-yyyy").format(form.getRegDate())
                        : "-";

                String[][] rows = {
                        {"Registration Id", form.getStudentRegId() != null ? String.valueOf(form.getStudentRegId()) : "-"},
                        {"Student Name", form.getStudentName()},
                        {"Mobile Number", form.getStudentMobileNumber()},
                        {"Email Id", form.getEmailId()},
                        {"Class / Course", form.getStudentClass()},
                        {"Gender", form.getGender() != null ? form.getGender().name() : "-"},
                        {"Father's Name", form.getFatherName()},
                        {"Mother's Name", form.getMotherName()},
                        {"Parent Mobile Number", form.getParentMobileNumber()},
                        {"Medium", form.getMedium() != null ? form.getMedium().name() : "-"},
                        {"Status", form.getStatus() != null ? form.getStatus().name() : "-"},
                        {"Address", form.getStudentAddress()},
                        {"Registration Date", regDate}
                };

                content.setFont(regular, 11);
                for (String[] row : rows) {
                    String value = row[1] != null ? row[1] : "-";

                    content.beginText();
                    content.setFont(bold, 11);
                    content.newLineAtOffset(margin, y);
                    content.showText(row[0] + ":");
                    content.endText();

                    content.beginText();
                    content.setFont(regular, 11);
                    content.newLineAtOffset(margin + labelWidth, y);
                    content.showText(value);
                    content.endText();

                    y -= leading;
                }

                // --- Signature section ---
                y -= leading; // extra gap before signatures

                float sigLineLength = 200;
                float col1X = margin;
                float col2X = margin + 260;

                content.setLineWidth(0.5f);
                content.moveTo(col1X, y);
                content.lineTo(col1X + sigLineLength, y);
                content.stroke();

                content.moveTo(col2X, y);
                content.lineTo(col2X + sigLineLength, y);
                content.stroke();

                y -= 14;

                content.beginText();
                content.setFont(regular, 10);
                content.newLineAtOffset(col1X, y);
                content.showText("Parent Signature");
                content.endText();

                content.beginText();
                content.setFont(regular, 10);
                content.newLineAtOffset(col2X, y);
                content.showText("Student Signature");
                content.endText();
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            document.save(out);
            return out.toByteArray();

        } catch (IOException e) {
            throw new RuntimeException("Failed to generate registration receipt PDF", e);
        }
    }
}