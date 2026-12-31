package com.pycoding.backend.todo;

import java.time.LocalDate;

public record TodoResponse(
        Long id, String title, LocalDate dueDate, boolean completed
) {
    public static TodoResponse from(Todo todo) {
        return new TodoResponse(
                todo.getId(), todo.getTitle(), todo.getDueDate(), todo.isCompleted()
        );
    }
}
