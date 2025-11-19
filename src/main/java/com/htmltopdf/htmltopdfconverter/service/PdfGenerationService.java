package com.htmltopdf.htmltopdfconverter.service;

import com.lowagie.text.DocumentException;
import org.springframework.stereotype.Service;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class PdfGenerationService {

    /**
     * Convert HTML string to PDF
     * 
     * @param html HTML content to convert
     * @return PDF as byte array
     * @throws DocumentException if PDF generation fails
     * @throws IOException       if I/O error occurs
     */
    public byte[] generatePdfFromHtml(String html) throws DocumentException, IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        ITextRenderer renderer = new ITextRenderer();
        renderer.setDocumentFromString(html);
        renderer.layout();
        renderer.createPDF(outputStream);
        renderer.finishPDF();

        return outputStream.toByteArray();
    }
}
