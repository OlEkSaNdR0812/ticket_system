package com.example.ticket_system.controller;

import com.example.ticket_system.entity.ChatMessage;
import com.example.ticket_system.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService service;

    public ChatController(ChatService s) {
        service = s;
    }

    @PostMapping
    public ChatMessage chat(@RequestBody String text) {
        return service.process(text);
    }
}
