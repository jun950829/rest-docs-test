package com.restdocs.restdocs.domain.model;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode
public class TodoId {
    private final Long value;
    public TodoId(Long value) {
        if (value == null || value <= 0) throw new IllegalArgumentException("Invalid id");
        this.value = value;
    }
    public Long getValue() { return value; }
}
