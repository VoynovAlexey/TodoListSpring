package org.example.service;

import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.CreateTaskRequest;
import org.example.dto.Status;
import org.example.dto.TaskDto;
import org.example.dto.UpdateTaskDto;
import org.example.entity.Task;
import org.example.exception.TaskNotFoundException;
import org.example.mapper.TaskMapper;
import org.example.repository.TaskRepository;
import org.example.specification.TaskSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.function.Consumer;


/**
 * Сервис задач
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    private final TaskMapper taskMapper;

    @Override
    public TaskDto createTask(CreateTaskRequest createTaskRequest) {
        log.info("creating task with name {}", createTaskRequest.name());

        validateDate(createTaskRequest.expiryDate());

        Task savedTask = taskRepository.save(
                taskMapper.toTask(createTaskRequest)
        );
        log.info("task with id {} created", savedTask.getId());
        return taskMapper.toTaskDto(savedTask);
    }

    @Override
    public TaskDto updatePartialTask(Long id, UpdateTaskDto updateTaskDto) {
        return updateTask(id, task -> {
            if (updateTaskDto.name() != null) {
                task.setName(updateTaskDto.name());
            }
            if (updateTaskDto.description() != null) {
                updateTaskDto.description().ifPresent(task::setDescription);
            }
            if (updateTaskDto.expiryDate() != null) {
                updateTaskDto.expiryDate().ifPresent(date -> {
                    validateDate(date);
                    task.setExpiryDate(date);
                });
            }
            if (updateTaskDto.status() != null) {
                task.setStatus(updateTaskDto.status());
            }
        });
    }

    @Override
    public TaskDto updateFullTask(Long id, UpdateTaskDto updateTaskDto) {
        return updateTask(id, task -> {
            task.setName(updateTaskDto.name());
            updateTaskDto.description().ifPresent(task::setDescription);
            updateTaskDto.expiryDate().ifPresent(date -> {
                validateDate(date);
                task.setExpiryDate(date);
            });
            task.setStatus(updateTaskDto.status());
        });
    }

    @Override
    @Transactional(readOnly = true)
    public TaskDto getById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        return taskMapper.toTaskDto(task);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TaskDto> filter(Status status, Pageable pageable) {
        log.info("filtering task by status {} and sorting by {}", status, pageable.getSort());
        Specification<Task> taskSpec = TaskSpecification.hasStatus(status);
        Page<TaskDto> taskDtoPage = taskRepository.findAll(taskSpec, pageable)
                .map(taskMapper::toTaskDto);
        log.info("{} tasks found on {} page", taskDtoPage.getNumberOfElements(), taskDtoPage.getNumber());
        return taskDtoPage;
    }

    @Override
    public void deleteById(Long id) {
        log.info("deleting task with id {}", id);
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
        log.info("task with id {} deleted", id);
    }

    private TaskDto updateTask(Long id, Consumer<Task> updateTaskFunction) {
        log.info("updating task with id {}", id);
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        updateTaskFunction.accept(task);

        log.info("task with id {} updated", id);
        return taskMapper.toTaskDto(task);
    }

    private void validateDate(LocalDate date) {
        if (date != null && date.isBefore(LocalDate.now())) {
            throw new ValidationException("Expiry date cannot be in the past");
        }
    }
}
