package org.example.dto;

import org.example.entity.Task;

import java.time.LocalDate;

/**
 * TODO Class Description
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
