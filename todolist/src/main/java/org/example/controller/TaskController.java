package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.*;
import org.example.service.TaskService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * CRUD контроллер
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDto> createTask(@Valid @RequestBody CreateTaskRequest createTaskRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(createTaskRequest));
    }

    @PutMapping("/{id}")
    public TaskDto updateFullTask(@PathVariable Long id, @RequestBody UpdateTaskDto updateTaskDto) {
        return taskService.updateFullTask(id, updateTaskDto);
    }

    @PatchMapping("/{id}")
    public TaskDto updatePartialTask(@PathVariable Long id, @RequestBody UpdateTaskDto updateTaskDto) {
        return taskService.updatePartialTask(id, updateTaskDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public PageResponse<TaskDto> filterTasks(
            @RequestParam(required = false) Status status,
            @PageableDefault(size = 20, direction = Sort.Direction.ASC, sort = "id") Pageable pageable
    ) {
        return PageResponse.of(taskService.filter(status, pageable));
    }

    @GetMapping("/{id}")
    public TaskDto getById(@RequestParam Long id) {
        return taskService.getById(id);
    }

}
