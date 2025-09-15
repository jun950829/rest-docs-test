package com.restdocs.restdocs.fixture;

import org.springframework.http.MediaType;

public final class TodoFixtures {
    public static final MediaType JSON = MediaType.APPLICATION_JSON;
    public static String createTodoJson(String title) {
        return "{" + "\"title\":\""+ title + "\"}";
    }
}
