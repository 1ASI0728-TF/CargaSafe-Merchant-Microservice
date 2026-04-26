package com.cargasafe.merchant.shared.infrastructure.openapi;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI merchantServiceOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("CargaSafe Merchant Service API")
                        .version("1.0.0")
                        .description("Merchant & Employee microservice"));
    }
}
