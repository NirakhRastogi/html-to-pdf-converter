package com.htmltopdf.htmltopdfconverter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PdfRequest {
    private String templateName;
    private Map<String, Object> parameters;
}
