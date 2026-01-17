package org.example.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

/**
 * DTO создания задачи
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
public record CreateTaskRequest(

        @NotBlank(message = "name is required")
        String name,

        @NotBlank(message = "description is required")
        String description,

        @FutureOrPresent(message = "date should be present or future")
        LocalDate expiryDate

) {
}
