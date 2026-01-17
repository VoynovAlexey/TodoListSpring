package org.example.config;

import org.openapitools.jackson.nullable.JsonNullableModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация для бина обработки JsonNullable
 *
 * @author Alexey Voynov
 * @since 12.01.2026
 */
@Configuration
public class JacksonConfiguration {

    @Bean
    public JsonNullableModule jsonNullableModule() {
        return new JsonNullableModule();
    }
}

