package com.restdocs.restdocs.presentation.web.request;

import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class UpdateTodoRequest {
    @Size(max = 100, message = "title length must be <= 100")
    private String title;
    private Boolean completed;
}
