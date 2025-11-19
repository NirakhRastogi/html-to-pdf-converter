package com.htmltopdf.htmltopdfconverter.controller;

import com.htmltopdf.htmltopdfconverter.dto.InvoiceData;
import com.htmltopdf.htmltopdfconverter.dto.PdfRequest;
import com.htmltopdf.htmltopdfconverter.service.PdfGenerationService;
import com.htmltopdf.htmltopdfconverter.service.TemplateService;
import com.lowagie.text.DocumentException;
import freemarker.template.TemplateException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pdf")
@RequiredArgsConstructor
public class PdfController {

    private final TemplateService templateService;
    private final PdfGenerationService pdfGenerationService;

    /**
     * Generic endpoint to generate PDF from any template
     * 
     * @param request Contains template name and parameters
     * @return PDF file as byte array
     */
    @PostMapping("/generate")
    public ResponseEntity<byte[]> generatePdf(@RequestBody PdfRequest request) {
        try {
            // Process template with parameters
            String html = templateService.processTemplate(request.getTemplateName(), request.getParameters());

            // Generate PDF from HTML
            byte[] pdfBytes = pdfGenerationService.generatePdfFromHtml(html);

            // Set response headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", request.getTemplateName() + ".pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(("Template not found: " + request.getTemplateName()).getBytes());
        } catch (TemplateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(("Template processing error: " + e.getMessage()).getBytes());
        } catch (DocumentException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(("PDF generation error: " + e.getMessage()).getBytes());
        }
    }

    /**
     * Specific endpoint for invoice generation
     * 
     * @param invoiceData Invoice details
     * @return PDF file as byte array
     */
    @PostMapping("/invoice")
    public ResponseEntity<byte[]> generateInvoice(@RequestBody InvoiceData invoiceData) {
        try {
            // Convert InvoiceData to Map for template processing
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("invoice", invoiceData);

            // Process template
            String html = templateService.processTemplate("invoice", parameters);

            // Generate PDF
            byte[] pdfBytes = pdfGenerationService.generatePdfFromHtml(html);

            // Set response headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment",
                    "invoice_" + invoiceData.getInvoiceNumber() + ".pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Invoice template not found".getBytes());
        } catch (TemplateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(("Template processing error: " + e.getMessage()).getBytes());
        } catch (DocumentException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(("PDF generation error: " + e.getMessage()).getBytes());
        }
    }
}
