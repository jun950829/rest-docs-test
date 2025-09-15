package com.restdocs.restdocs.application.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UpdateTodoCommand {
    private final Long id;
    private final String title;
    private final Boolean completed;
}
