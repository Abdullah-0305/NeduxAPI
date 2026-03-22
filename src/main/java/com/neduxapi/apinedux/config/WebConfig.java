package com.neduxapi.apinedux.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/imgClubs/**")
                .addResourceLocations("file:imgClubs/")
                .setCachePeriod(0);

        registry.addResourceHandler("/justificatifs/**")
                .addResourceLocations("file:justificatifs/")
                .setCachePeriod(0);

        registry.addResourceHandler("/cours/**")
                .addResourceLocations("file:cours/")
                .setCachePeriod(0);

        registry.addResourceHandler("/etudiants/**")
                .addResourceLocations("file:etudiants/")
                .setCachePeriod(0);

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/")
                .setCachePeriod(0);
    }
}