package com.example.green_map.swagger;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Green Map API",
                version = "1.0",
                description = "Documentation for Green Map API"
        )
)
public class OpenApiConfig {
}
