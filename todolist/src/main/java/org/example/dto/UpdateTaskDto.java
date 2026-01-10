package org.example.dto;

import org.openapitools.jackson.nullable.JsonNullable;

import java.time.LocalDate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
public record UpdateTaskDto(
    String name,
    JsonNullable<String> description,
// TODO: СДЕЛАТЬ КАСТОМНУЮ ПРОВЕРКУ ДЛЯ ВАЛИДАЦИИ ИЛИ СДЕЛАТЬ ВАЛИДАЦИЮ В СЕРВИСЕ
    JsonNullable<LocalDate> expiryDate,
    Status status
) {
}
