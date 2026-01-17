package org.example.advice;

import jakarta.validation.ValidationException;
import org.example.dto.ErrorDto;
import org.example.exception.TaskNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

/**
 * Обработчик исключений, определяющий как пользователю вернется информация об ошибке
 *
 * @author Alexey Voynov
 * @since 10.01.2026
 */
@RestControllerAdvice
public class ValidationExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<String> errors = extractFieldErrors(ex.getBindingResult());
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Validation failed", errors);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorDto> handleValidationException(ValidationException ex) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), List.of());
    }

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTaskNotFound(TaskNotFoundException ex) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), List.of());
    }

    private List<String> extractFieldErrors(BindingResult bindingResult) {
        return bindingResult.getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();
    }

    private ResponseEntity<ErrorDto> buildErrorResponse(HttpStatus status, String message, List<String> errors) {
        ErrorDto errorDto = new ErrorDto(status.value(), message, errors);
        return ResponseEntity.status(status).body(errorDto);
    }
}
