package com.restdocs.restdocs.application.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateTodoCommand {
    private final String title;
}
