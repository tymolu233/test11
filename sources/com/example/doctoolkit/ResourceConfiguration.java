package com.example.doctoolkit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

@Configuration
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/example/doctoolkit/ResourceConfiguration.class */
public class ResourceConfiguration extends WebMvcConfigurationSupport {

    @Value("${file.staticAccessPath}")
    private String staticAccessPath;

    @Override // org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(this.staticAccessPath).addResourceLocations("file:/opt/DocToolkit/output/");
        registry.addResourceHandler("/**").addResourceLocations("classpath:/static/");
    }
}
