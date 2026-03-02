package com.mjcarvajalq.sales_metrics_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI salesMetricsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sales Metrics API")
                        .description("REST API for tracking sales outreach activities and metrics")
                        .version("v1.0.0"));
    }
}