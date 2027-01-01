package com.pycoding.backend.todo;

import com.pycoding.backend.member.MemberReposotory;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
@Transactional
public class TodoService {
    private final TodoRepository todos;
    private final MemberReposotory members;

    public TodoService(TodoRepository todos, MemberReposotory members) {
        this.todos = todos;
        this.members = members;
    }

    private Long myId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || !auth.isAuthenticated()) {
            throw new AccessDeniedException("로그인이 필요합니다.");
        }
        return members.findByUsername(auth.getName())
                .orElseThrow(() -> new org.springframework.security.access.AccessDeniedException("회원 정보 없음")).getId();
    }

    private Todo mine(Long id) {
        return todos.findByIdAndMemberId(id, myId())
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    public TodoResponse create(TodoCreateRequest request) {
        Todo todo = new Todo(request.title().strip(), request.dueDate(), myId());
        return TodoResponse.from(todos.save(todo));
    }

    @Transactional(readOnly = true)
    public List<TodoResponse> findAll() {
        return todos.findByMemberIdOrderByIdDesc(myId()).stream()
                .map(TodoResponse::from).toList();
    }

    public TodoResponse update(Long id, TodoUpdateRequest request) {
        Todo todo = mine(id);
        todo.update(request.title().strip(), request.dueDate(), request.completed());
        return TodoResponse.from(todo);
    }

    public TodoResponse changeStatus(Long id, TodoStatusRequest request) {
        Todo todo = mine(id);
        todo.changeStatus(request.completed());
        return TodoResponse.from(todo);
    }
    public void delete(Long id) {
        todos.delete(mine(id));
    }
}
