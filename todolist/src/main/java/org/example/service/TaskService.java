package org.example.service;

import org.example.dto.CreateTaskDto;
import org.example.dto.Status;
import org.example.dto.TaskDto;
import org.example.dto.UpdateTaskDto;
import org.example.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

/**
 * Интерфейс сервиса задач
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
public interface TaskService {

    TaskDto createTask(CreateTaskDto createTaskDto);

    TaskDto updateTask(Long id, UpdateTaskDto updateTaskDto);

    Page<TaskDto> filter(Status status, Pageable pageable);

    void deleteById(Long id);

}
