package com.restdocs.restdocs.domain.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Todo {
    private TodoId id; // 식별자 (영속화 후 할당)
    private String title;
    private boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Todo(String title) {
        setTitle(title);
        this.completed = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static Todo create(String title) {
        return new Todo(title);
    }

    public void setId(Long id) { this.id = new TodoId(id); }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("title must not be blank");
        if (title.length() > 100) throw new IllegalArgumentException("title length must be <= 100");
        this.title = title.trim();
        touch();
    }

    public void toggle() {
        this.completed = !this.completed;
        touch();
    }

    public void complete() {
        this.completed = true; touch();
    }

    public void reopen() {
        this.completed = false; touch();
    }

    private void touch() {
        this.updatedAt = LocalDateTime.now();
    }
}
