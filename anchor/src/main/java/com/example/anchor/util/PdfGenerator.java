package com.example.anchor.util;

import com.itextpdf.html2pdf.ConverterProperties;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

@Component
public class PdfGenerator {

    public byte[] generatePdfFromHtml(String htmlContent) throws Exception {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDocument = new PdfDocument(writer);

            ConverterProperties properties = new ConverterProperties();

            HtmlConverter.convertToPdf(htmlContent, pdfDocument, properties);
            return outputStream.toByteArray();
        }
    }

    public String createPdfHtml(String title, String contentHtml) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<meta charset='UTF-8'>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; margin: 40px; background-color: #1A2C3F; color: #C8A255; }" +
                "h1 { color: #C8A255; border-bottom: 2px solid #C8A255; padding-bottom: 10px; }" +
                ".song-list { margin-top: 20px; }" +
                ".song-item { display: flex; align-items: center; margin: 10px 0; padding: 10px; border-bottom: 1px solid #2A3F52; background-color: #0A0F14; }" +
                ".song-rank { font-weight: bold; width: 40px; color: #C8A255; font-size: 20px; }" +
                ".song-image { width: 60px; margin-right: 15px; }" +
                ".song-image img { width: 50px; height: 50px; border-radius: 5px; object-fit: cover; border: 2px solid #2A3F52; }" +
                ".song-info { flex: 1; }" +
                ".song-title { font-weight: bold; color: #C8A255; margin-bottom: 3px; }" +
                ".song-artist { color: #9BBEC8; font-size: 14px; margin-bottom: 2px; }" +
                ".song-album { color: #4F5862; font-size: 12px; font-style: italic; }" +
                ".song-saves { color: #C8A255; font-weight: bold; text-align: right; min-width: 80px; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<h1>" + title + "</h1>" +
                contentHtml +
                "</body>" +
                "</html>";
    }
}