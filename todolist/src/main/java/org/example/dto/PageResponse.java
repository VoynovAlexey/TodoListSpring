package org.example.dto;

import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Кастомный аналог Page для компактного ответа
 *
 * @author Alexey Voynov
 * @since 10.01.2026
 */
public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        int totalPages,
        long totalElements
) {

    public static <T> PageResponse<T> of(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalPages(),
                page.getTotalElements()
        );
    }

}
