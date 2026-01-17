package service;


import jakarta.validation.ValidationException;
import org.example.dto.CreateTaskRequest;
import org.example.dto.Status;
import org.example.dto.TaskDto;
import org.example.dto.UpdateTaskDto;
import org.example.entity.Task;
import org.example.exception.TaskNotFoundException;
import org.example.mapper.TaskMapper;
import org.example.repository.TaskRepository;
import org.example.service.TaskServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;


/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 09.01.2026
 */
@ExtendWith(MockitoExtension.class)
public class TaskServiceImplTest {

    @InjectMocks
    private TaskServiceImpl taskService;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskMapper taskMapper;

    private static final long ID = 1L;

    @Test
    public void createTask_shouldCreateWithRepo() {
        CreateTaskRequest createTaskRequest = new CreateTaskRequest("name", "description", LocalDate.now());
        Task task = new Task(ID, "name", "description", LocalDate.now(), Status.TODO);
        TaskDto expectedTaskDto = new TaskDto(ID, "name", "description", LocalDate.now(), Status.TODO);
        Mockito.when(taskRepository.save(task)).thenReturn(task);
        Mockito.when(taskMapper.toTask(createTaskRequest)).thenReturn(task);
        Mockito.when(taskMapper.toTaskDto(task)).thenReturn(expectedTaskDto);

        TaskDto taskDto = taskService.createTask(createTaskRequest);

        Mockito.verify(taskRepository).save(task);
        Mockito.verify(taskMapper).toTask(createTaskRequest);
        Assertions.assertEquals(expectedTaskDto, taskDto);
    }

    @Test
    public void createTask_shouldThorwValidationException() {
        CreateTaskRequest createTaskRequest = new CreateTaskRequest("name", "description", LocalDate.now().minusDays(5));

        Assertions.assertThrows(ValidationException.class, () -> taskService.createTask(createTaskRequest));
    }

    @Test
    public void createTask_shouldSaveWithoutDate() {
        CreateTaskRequest createTaskRequest = new CreateTaskRequest("name", "description", null);
        Task task = new Task(ID, "name", "description", LocalDate.now().plusDays(5), Status.TODO);
        TaskDto expectedTaskDto = new TaskDto(ID, "name", "description", LocalDate.now().plusDays(5), Status.TODO);
        Mockito.when(taskRepository.save(task)).thenReturn(task);
        Mockito.when(taskMapper.toTask(createTaskRequest)).thenReturn(task);
        Mockito.when(taskMapper.toTaskDto(task)).thenReturn(expectedTaskDto);

        TaskDto taskDto = taskService.createTask(createTaskRequest);

        Mockito.verify(taskRepository).save(task);
        Mockito.verify(taskMapper).toTask(createTaskRequest);
        Assertions.assertEquals(expectedTaskDto, taskDto);
    }

    @Test
    public void filter_shouldReturnPage() {
        Pageable pageable = PageRequest.of(0, 20);
        List<Task> taskList = List.of(
                new Task(1L, "Task 1", "Desc", LocalDate.now(), Status.TODO),
                new Task(2L, "Task 2", "Desc", LocalDate.now(), Status.TODO),
                new Task(3L, "Task 3", "Desc", LocalDate.now(), Status.TODO)
        );
        Page<Task> taskPage = new PageImpl<>(taskList, pageable, 3);
        Mockito.when(taskRepository.findAll(any(Specification.class), eq(pageable))).thenReturn(taskPage);
        List<TaskDto> taskDtoList = List.of(
                new TaskDto(1L, "Task 1", "Desc", LocalDate.now(), Status.TODO),
                new TaskDto(2L, "Task 2", "Desc", LocalDate.now(), Status.TODO),
                new TaskDto(3L, "Task 3", "Desc", LocalDate.now(), Status.TODO)
        );
        Page<TaskDto> taskDtoPageExpected = new PageImpl<>(taskDtoList, pageable, 3);
        IntStream.range(0, 3).forEach(i ->
                Mockito.when(taskMapper.toTaskDto(taskList.get(i))).thenReturn(taskDtoList.get(i))
        );

        Page<TaskDto> taskDtoPage = taskService.filter(Status.TODO, pageable);

        Mockito.verify(taskRepository).findAll(any(Specification.class), eq(pageable));
        Assertions.assertEquals(taskDtoPageExpected, taskDtoPage);
    }

    @Test
    public void deleteTask_shouldCallRepository() {
        Mockito.when(taskRepository.existsById(ID)).thenReturn(true);

        taskService.deleteById(ID);

        Mockito.verify(taskRepository).existsById(ID);
        Mockito.verify(taskRepository).deleteById(ID);
    }

    @Test
    public void deleteTask_shouldThrowTaskNotFoundException() {
        Mockito.when(taskRepository.existsById(ID)).thenReturn(false);

        Assertions.assertThrows(TaskNotFoundException.class, () -> taskService.deleteById(ID));

        Mockito.verify(taskRepository).existsById(ID);
    }

    @Test
    public void updateTask_shouldUpdatePartialEverything() {
        Task task = new Task(ID, "name", "description", LocalDate.now(), Status.TODO);
        TaskDto expectedTaskDto = new TaskDto(
                ID,
                "name2",
                "description2",
                LocalDate.now().plusDays(2),
                Status.IN_PROGRESS
        );
        UpdateTaskDto updateTaskDto = new UpdateTaskDto(
                "name2",
                JsonNullable.of("description2"),
                JsonNullable.of(LocalDate.now().plusDays(2)),
                Status.IN_PROGRESS
        );
        Mockito.when(taskRepository.findById(ID)).thenReturn(Optional.of(task));
        Mockito.when(taskMapper.toTaskDto(task)).thenReturn(expectedTaskDto);

        TaskDto taskDto = taskService.updatePartialTask(ID, updateTaskDto);

        Mockito.verify(taskRepository).findById(ID);
        Mockito.verify(taskMapper).toTaskDto(task);
        Assertions.assertEquals(expectedTaskDto, taskDto);
    }

    @Test
    public void updatePartialTask_shouldDoNothing() {
        Task task = new Task(ID, "name", "description", LocalDate.now(), Status.TODO);
        TaskDto expectedTaskDto = new TaskDto(ID, "name", "description", LocalDate.now(), Status.TODO);
        UpdateTaskDto updateTaskDto = new UpdateTaskDto(null, null, null, null);
        Mockito.when(taskRepository.findById(ID)).thenReturn(Optional.of(task));
        Mockito.when(taskMapper.toTaskDto(task)).thenReturn(expectedTaskDto);

        TaskDto taskDto = taskService.updatePartialTask(ID, updateTaskDto);

        Mockito.verify(taskRepository).findById(ID);
        Mockito.verify(taskMapper).toTaskDto(task);
        Assertions.assertEquals(expectedTaskDto, taskDto);
    }
}
