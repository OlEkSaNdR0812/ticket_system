package com.example.ticket_system.controller;

import com.example.ticket_system.service.TextProcessingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/text")
public class TextController {

    private final TextProcessingService service;

    public TextController(TextProcessingService service) {
        this.service = service;
    }

    @GetMapping("/process")
    public Map<String, Object> process(@RequestParam String text) throws IOException {
        return service.process(text);
    }

    @GetMapping("/classify")
    public String classify(@RequestParam String text) throws IOException {
        return service.classify(text);
    }
}
