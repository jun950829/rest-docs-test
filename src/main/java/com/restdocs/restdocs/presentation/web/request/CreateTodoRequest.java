package com.restdocs.restdocs.presentation.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateTodoRequest {
    @NotBlank(message = "title is requried")
    @Size(max = 100, message = "title length must be <= 100")
    private String title;
}
