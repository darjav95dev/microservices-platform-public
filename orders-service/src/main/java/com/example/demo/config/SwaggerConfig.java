package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Demo API")
                        .version("1.0")
                        .description("Spring Boot Demo API for Alten Course"));
    }
    @Value("${products.service.url}")
    private String productsServiceUrl;

    @PostConstruct
    public void init() {
        System.out.println("Products Service URL: " + productsServiceUrl);
    }
}
