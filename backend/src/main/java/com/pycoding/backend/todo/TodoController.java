package com.pycoding.backend.todo;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public TodoResponse create(@Valid @RequestBody TodoCreateRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<TodoResponse> findAll() {
        return service.findAll();
    }

    @PutMapping("/{id}")
    public TodoResponse update(@PathVariable("id") Long id,
                               @Valid @RequestBody TodoUpdateRequest request) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}")
    public TodoResponse changeStatus(@PathVariable("id") Long id,
                                     @Valid @RequestBody TodoStatusRequest request) {
        return service.changeStatus(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }
}
