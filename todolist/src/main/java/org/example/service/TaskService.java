package org.example.service;

import org.example.dto.CreateTaskRequest;
import org.example.dto.Status;
import org.example.dto.TaskDto;
import org.example.dto.UpdateTaskDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Интерфейс сервиса задач
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
public interface TaskService {

    TaskDto createTask(CreateTaskRequest createTaskRequest);

    TaskDto updatePartialTask(Long id, UpdateTaskDto updateTaskDto);

    Page<TaskDto> filter(Status status, Pageable pageable);

    void deleteById(Long id);

    TaskDto updateFullTask(Long id, UpdateTaskDto updateTaskDto);

    TaskDto getById(Long id);
}
