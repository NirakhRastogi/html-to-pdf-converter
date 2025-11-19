package com.htmltopdf.htmltopdfconverter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceData {
    private String companyName;
    private String companyAddress;
    private String companyPhone;
    private String companyEmail;

    private String customerName;
    private String customerAddress;
    private String customerPhone;
    private String customerEmail;

    private String invoiceNumber;
    private LocalDate invoiceDate;
    private LocalDate dueDate;

    private List<InvoiceItem> items;
    private BigDecimal taxRate;

    public BigDecimal getSubtotal() {
        return items.stream()
                .map(InvoiceItem::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getTaxAmount() {
        if (taxRate == null) {
            return BigDecimal.ZERO;
        }
        return getSubtotal().multiply(taxRate).divide(BigDecimal.valueOf(100));
    }

    public BigDecimal getTotal() {
        return getSubtotal().add(getTaxAmount());
    }
}
