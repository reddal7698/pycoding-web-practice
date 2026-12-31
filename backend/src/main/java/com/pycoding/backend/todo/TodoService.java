package com.pycoding.backend.todo;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public TodoResponse create(TodoCreateRequest request) {
        Todo todo = new Todo(request.title().strip(), request.dueDate());
        return TodoResponse.from(repository.save(todo));
    }

    @Transactional(readOnly = true)
    public List<TodoResponse> findAll() {
        Sort order = Sort.by(Sort.Direction.DESC, "id");
        return repository.findAll(order).stream().map(TodoResponse::from).toList();
    }

    private Todo findTodo(Long id) {
        return repository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Transactional
    public TodoResponse update(Long id, TodoUpdateRequest request) {
        Todo todo = findTodo(id);
        todo.update(request.title().strip(), request.dueDate(), request.completed());
        return TodoResponse.from(todo);
    }

    @Transactional
    public TodoResponse changeStatus(Long id, TodoStatusRequest request) {
        Todo todo = findTodo(id);
        todo.changeStatus(request.completed());
        return TodoResponse.from(todo);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
