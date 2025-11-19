package com.htmltopdf.htmltopdfconverter.service;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TemplateService {

    private final Configuration freemarkerConfig;

    /**
     * Process a FreeMarker template with the given parameters
     * 
     * @param templateName Name of the template file (without .ftl extension)
     * @param parameters   Map of parameters to populate the template
     * @return Generated HTML string
     * @throws IOException       if template file is not found
     * @throws TemplateException if template processing fails
     */
    public String processTemplate(String templateName, Map<String, Object> parameters)
            throws IOException, TemplateException {
        Template template = freemarkerConfig.getTemplate(templateName + ".ftl");
        StringWriter stringWriter = new StringWriter();
        template.process(parameters, stringWriter);
        return stringWriter.toString();
    }
}
