package com.restdocs.restdocs.infrastructure.persistence.adapter;

import com.restdocs.restdocs.domain.model.Todo;
import com.restdocs.restdocs.domain.repository.TodoRepository;
import com.restdocs.restdocs.infrastructure.persistence.entity.TodoJpaEntity;
import com.restdocs.restdocs.infrastructure.persistence.repository.TodoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class TodoRepositoryImpl implements TodoRepository {
    private final TodoJpaRepository jpaRepository;

    @Override
    public Todo save(Todo todo) {
        TodoJpaEntity entity = toEntity(todo);
        TodoJpaEntity saved = jpaRepository.save(entity);
        Todo mapped = toDomain(saved);
        return mapped;
    }

    @Override
    public Optional<Todo> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Todo> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    private TodoJpaEntity toEntity(Todo t) {
        return TodoJpaEntity.builder()
                .id(t.getId() != null ? t.getId().getValue() : null)
                .title(t.getTitle())
                .completed(t.isCompleted())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }

    private Todo toDomain(TodoJpaEntity e) {
        Todo t = Todo.create(e.getTitle());
        t.setId(e.getId());
        if (e.isCompleted()) t.complete(); else t.reopen();

        try {
            var created = Todo.class.getDeclaredField("createdAt");
            var updated = Todo.class.getDeclaredField("updatedAt");
            created.setAccessible(true); updated.setAccessible(true);
            created.set(t, e.getCreatedAt());
            updated.set(t, e.getUpdatedAt());
        } catch (Exception ignored) {}
        return t;
    }
}
