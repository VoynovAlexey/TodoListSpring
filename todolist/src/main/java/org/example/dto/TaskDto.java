package org.example.dto;

import java.time.LocalDate;

/**
 * DTO задачи
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
public record TaskDto(
        Long id,
        String name,
        String description,
        LocalDate expiryDate,
        Status status
) {
}
