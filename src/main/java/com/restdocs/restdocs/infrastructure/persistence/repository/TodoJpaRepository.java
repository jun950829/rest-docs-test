package com.restdocs.restdocs.infrastructure.persistence.repository;

import com.restdocs.restdocs.infrastructure.persistence.entity.TodoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoJpaRepository extends JpaRepository<TodoJpaEntity, Long> {
}
