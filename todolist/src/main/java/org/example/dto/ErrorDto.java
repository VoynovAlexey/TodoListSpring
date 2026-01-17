package org.example.dto;

import java.util.List;

/**
 * DTO для ответа с ошибкой
 *
 * @author Alexey Voynov
 * @since 10.01.2026
 */
public record ErrorDto(
        int responseCode,
        String message,
        List<String> errors
) {
}
