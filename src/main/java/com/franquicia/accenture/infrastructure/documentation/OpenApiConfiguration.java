package com.franquicia.accenture.infrastructure.documentation;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

    @Value("${app.description:Franquicia API}")
    private String appDescription;

    @Value("${app.version:1.0.0}")
    private String appVersion;

    @Bean
    public OpenAPI franquiciaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Franquicia API")
                        .description(appDescription)
                        .version(appVersion)
                        .contact(new Contact()
                                .name("Accenture")
                                .email("accenture@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }
}
