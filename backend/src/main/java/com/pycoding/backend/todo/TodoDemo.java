package com.pycoding.backend.todo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Profile("todo-demo")
public class TodoDemo implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(TodoDemo.class);
    private final TodoRepository repository;

    public TodoDemo(TodoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            log.info("기존 데이터가 있어 예제 등록을 건너뜁니다.");
            return;
        }

        Todo todo = new Todo("발표 자료 만들기", LocalDate.of(2026, 5, 20));
        Todo saved = repository.save(todo);
        Long id = saved.getId();
        log.info("저장한 번호 = {}", id);

        Todo found = repository.findById(id).orElseThrow();
        log.info("조회 결과 = {} | {} | {} | {}",
                found.getId(), found.getTitle(),
                found.getDueDate(), found.isCompleted());
    }
}
