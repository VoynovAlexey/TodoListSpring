package org.example.mapper;

import org.example.dto.CreateTaskDto;
import org.example.dto.TaskDto;
import org.example.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.time.LocalDate;

import static org.mapstruct.ReportingPolicy.ERROR;
import static org.mapstruct.ReportingPolicy.IGNORE;

/**
 * Маппер для DTO и сущности
 *
 * @author Alexey Voynov
 * @since 10.01.2026
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = IGNORE,
        imports = LocalDate.class)
public interface TaskMapper {

    @Mapping(target = "status", constant = "TODO")
    @Mapping(target = "expiryDate",
            source = "expiryDate",
            defaultExpression = "java(LocalDate.now().plusDays(5))")
    Task toTask(CreateTaskDto createTaskDto);

    TaskDto toTaskDto(Task task);
}
