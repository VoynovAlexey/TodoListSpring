package org.example.exception;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 10.01.2026
 */
public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("Task with id " + id + " not found");
    }

}
