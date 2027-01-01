package com.pycoding.backend.member;

import com.pycoding.backend.todo.TodoResponse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberReposotory extends JpaRepository<Member, Long> {
    boolean existsByUsername(String username);
}
