package com.apuliasoft.aggregazioni.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Permette al frontend (che gira su un'altra porta) di chiamare le API.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${aggregazioni.allowed-origin}")
    private String allowedOrigin;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigin)
                .allowedMethods("GET");
    }
}
