package org.example.specification;

import org.example.dto.Status;
import org.example.entity.Task;
import org.springframework.data.jpa.domain.Specification;

/**
 * Спецификация для фильтрации по статусу
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
public class TaskSpecification {

    public static Specification<Task> hasStatus(Status status) {
        return (root, query, criteriaBuilder) -> {
            if (status == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("status"), status);
        };
    }
}
