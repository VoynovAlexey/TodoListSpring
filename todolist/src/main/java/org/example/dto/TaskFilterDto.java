package org.example.dto;

import org.springframework.data.domain.Sort;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
public record TaskFilterDto(
        SortParam sortParam,
        Sort.Direction direction,
        Status status
) {
}
