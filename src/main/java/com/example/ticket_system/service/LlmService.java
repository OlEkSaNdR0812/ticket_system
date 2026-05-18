package com.example.ticket_system.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class LlmService {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String API_KEY = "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";

    public String ask(String prompt) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(API_KEY);

        Map<String, Object> body = Map.of(
                "model", "gpt-4o-mini",
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                )
        );

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                "https://api.openai.com/v1/chat/completions",
                request,
                String.class
        );

        return response.getBody();
    }
}
