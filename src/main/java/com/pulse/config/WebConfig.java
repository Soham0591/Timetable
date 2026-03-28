package com.pulse.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // This allows the frontend to access http://localhost:8080/static/uploads/
        registry.addResourceHandler("/static/**")
                .addResourceLocations("file:static/");
    }
}