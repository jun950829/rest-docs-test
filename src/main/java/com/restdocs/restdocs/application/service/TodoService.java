package com.restdocs.restdocs.application.service;

import com.restdocs.restdocs.application.dto.CreateTodoCommand;
import com.restdocs.restdocs.application.dto.TodoResult;
import com.restdocs.restdocs.application.dto.UpdateTodoCommand;
import com.restdocs.restdocs.domain.model.Todo;
import com.restdocs.restdocs.domain.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoResult create(CreateTodoCommand cmd) {
        Todo todo = Todo.create(cmd.getTitle());
        Todo saved = todoRepository.save(todo);
        return toResult(saved);
    }

    @Transactional(readOnly = true)
    public List<TodoResult> findAll() {
        return todoRepository.findAll().stream().map(this::toResult).toList();
    }

    @Transactional(readOnly = true)
    public TodoResult findOne (Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("no id"));
        return toResult(todo);
    }

    public TodoResult update(UpdateTodoCommand cmd) {
        Todo todo = todoRepository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("Todo not found: " +  cmd.getId()));
        if (cmd.getTitle() != null) todo.setTitle(cmd.getTitle());
        if (cmd.getCompleted() != null) {
            if (cmd.getCompleted()) todo.complete(); else todo.reopen();
        }
        Todo saved = todoRepository.save(todo);
        return toResult(saved);
    }

    public void delete(Long id) {
        todoRepository.deleteById(id);
    }

    private TodoResult toResult(Todo t) {
        return TodoResult.builder()
                .id(t.getId() != null ? t.getId().getValue() : null)
                .title(t.getTitle())
                .completed(t.isCompleted())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }
}
