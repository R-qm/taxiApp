package com.example.taxiApp.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
//        info = @Info(
//                title = "Demo API",
//                version = "1.0.0",
//                description = "Это REST API для управления пользователями и другими сущностями демо-приложения.",
//                contact = @Contact(name = "name", email = "support@example.com"),
//                license = @License(name = "Apache 2.0", url = "https://www.apache.org/licenses/LICENSE-2.0.html")
//        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Локальный сервер"),
                @Server(url = "https://api.example.com", description = "Продуктивный сервер")
        },
        tags = {
                @Tag(name = "Users", description = "Операции с пользователями"),
                @Tag(name = "Admin", description = "Администрирование системы")
        }
        
)
public class SwaggerConfig {
        @Bean
        public OpenAPI customOpenAPI() {
                final String securitySchemeName = "bearerAuth";
                return new OpenAPI()
                        .info(new Info()
                                .title("Demo API")
                                .version("1.0")
                                .description("API с поддержкой JWT авторизации"))
                        .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                        .components(new Components()
                                .addSecuritySchemes(securitySchemeName,
                                        new SecurityScheme()
                                                .name(securitySchemeName)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")));
        }
}
