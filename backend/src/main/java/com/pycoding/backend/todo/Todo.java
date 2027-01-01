package com.pycoding.backend.todo;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "todos")
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "completed", nullable = false)
    private boolean completed;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    protected  Todo() {
    }

    public Todo(String title, LocalDate dueDate, Long memberId) {
        this.title = title;
        this.dueDate = dueDate;
        this.completed = false;
        this.memberId = memberId;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void update(String title, LocalDate dueDate, boolean completed) {
        this.title = title;
        this.dueDate = dueDate;
        this.completed = completed;
    }

    public void changeStatus(boolean completed) {
        this.completed = completed;
    }
}
