package com.restdocs.restdocs.presentation.web;

import com.restdocs.restdocs.application.dto.CreateTodoCommand;
import com.restdocs.restdocs.application.dto.TodoResult;
import com.restdocs.restdocs.application.dto.UpdateTodoCommand;
import com.restdocs.restdocs.application.service.TodoService;
import com.restdocs.restdocs.common.api.ApiResponse;
import com.restdocs.restdocs.presentation.web.request.CreateTodoRequest;
import com.restdocs.restdocs.presentation.web.request.UpdateTodoRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @PostMapping
    public ResponseEntity<ApiResponse<TodoResult>> create(@RequestBody @Valid CreateTodoRequest request) {
        TodoResult result = todoService.create(CreateTodoCommand.builder().title(request.getTitle()).build());
        return ResponseEntity.created(URI.create("/api/todos/" + result.getId())).body(ApiResponse.ok(result));
    }

    @GetMapping
    public ApiResponse<List<TodoResult>> list() {
        return ApiResponse.ok(todoService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<TodoResult> get(@PathVariable Long id) {
        return ApiResponse.ok(todoService.findOne(id));
    }

    @PatchMapping("/{id}")
    public ApiResponse<TodoResult> update(@PathVariable Long id, @RequestBody @Valid UpdateTodoRequest request) {
        TodoResult result = todoService.update(UpdateTodoCommand.builder()
                .id(id)
                .title(request.getTitle())
                .completed(request.getCompleted())
                .build());
        return ApiResponse.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
