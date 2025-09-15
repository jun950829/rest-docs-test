package com.restdocs.restdocs.presentation.web;

import com.restdocs.restdocs.RestDocsConfig;
import com.restdocs.restdocs.fixture.TodoFixtures;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.*;
import static org.springframework.restdocs.payload.PayloadDocumentation.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class RestdocsControllerDocsTest extends RestDocsConfig {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("[docs] Todo 생성")
    void create_todo() throws Exception {
        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(TodoFixtures.createTodoJson("study DDD")))
                .andExpect(status().isCreated())
                .andDo(document("create-todo",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        requestFields(
                                fieldWithPath("title").description("할 일 제목")
                        ),
                        responseFields(
                                fieldWithPath("success").description("성공 여부"),
                                fieldWithPath("data.id").description("아이디"),
                                fieldWithPath("data.title").description("제목"),
                                fieldWithPath("data.completed").description("완료 여부"),
                                fieldWithPath("data.createdAt").description("생성일"),
                                fieldWithPath("data.updatedAt").description("수정일"),
                                fieldWithPath("error").ignored()
                        )
                ));
    }

    @Test
    @DisplayName("[docs] Todo 목록 조회")
    void list_todos() throws Exception {
        // Given 하나 생성
        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(TodoFixtures.createTodoJson("read book")))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/todos"))
                .andExpect(status().isOk())
                .andDo(document("list-todos",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        responseFields(
                                fieldWithPath("success").description("성공 여부"),
                                fieldWithPath("data[].id").description("아이디"),
                                fieldWithPath("data[].title").description("제목"),
                                fieldWithPath("data[].completed").description("완료 여부"),
                                fieldWithPath("data[].createdAt").description("생성일"),
                                fieldWithPath("data[].updatedAt").description("수정일"),
                                fieldWithPath("error").ignored()
                        )
                ));
    }

    @Test
    @DisplayName("[docs] Todo 단건 조회")
    void get_todo() throws Exception {
        String location = mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(TodoFixtures.createTodoJson("practice")))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");

        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andDo(document("get-todo",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint())
                ));
    }

    @Test
    @DisplayName("[docs] Todo 수정 (PATCH)")
    void update_todo() throws Exception {
        String location = mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(TodoFixtures.createTodoJson("commit code")))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");

        mockMvc.perform(patch(location)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"push code\",\"completed\":true}"))
                .andExpect(status().isOk())
                .andDo(document("update-todo",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()) // 오타 주의: prettyPrint
                ));
    }

    @Test
    @DisplayName("[docs] Todo 삭제")
    void delete_todo() throws Exception {
        String location = mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(TodoFixtures.createTodoJson("temp")))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");

        mockMvc.perform(MockMvcRequestBuilders.delete(location))
                .andExpect(status().isNoContent())
                .andDo(document("delete-todo",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint())
                ));
    }
}

