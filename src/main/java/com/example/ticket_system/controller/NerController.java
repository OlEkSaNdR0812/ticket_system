package com.example.ticket_system.controller;

import com.example.ticket_system.service.NerService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/ner")
public class NerController {

    private final NerService nerService = new NerService();

    @PostMapping
    public Map<String, Object> extract(@RequestBody String text) {

        return Map.of(
                "text", text,
                "entities", nerService.extractEntities(text)
        );
    }
}
