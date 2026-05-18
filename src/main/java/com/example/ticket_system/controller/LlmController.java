package com.example.ticket_system.controller;

import com.example.ticket_system.service.LlmService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/llm")
public class LlmController {

    private final LlmService llmService;

    public LlmController(LlmService llmService) {
        this.llmService = llmService;
    }

    @PostMapping
    public Map<String, String> ask(@RequestBody Map<String, String> req) {
        String answer = llmService.ask(req.get("prompt"));

        return Map.of("response", answer);
    }
}
