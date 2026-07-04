package com.nivi.quote_api.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI quoteApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Quote of the Day API")
                        .description("REST API for Quote of the Day Flutter Application")
                        .version("1.0.0"))
                .externalDocs(new ExternalDocumentation()
                        .description("GitHub Repository"));
    }
}