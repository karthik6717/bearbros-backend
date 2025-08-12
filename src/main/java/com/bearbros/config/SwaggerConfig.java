package com.bearbros.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI bearBrosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BearBros E-Commerce API")
                        .description("API documentation for BearBros clothing brand application.")
                        .version("v1.0"));
    }
}
