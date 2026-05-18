package com.example.ticket_system.service;

import com.example.ticket_system.entity.ChatMessage;
import com.example.ticket_system.repository.ChatRepository;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final IntentService intentService;
    private final ChatRepository repo;

    public ChatService(IntentService i, ChatRepository r) {
        intentService = i;
        repo = r;
    }

    public ChatMessage process(String text) {

        String intent = intentService.detectIntent(text);

        String response = switch (intent) {
            case "greeting" -> "Hello! How can I help you?";
            case "order" -> "You can place an order on our website.";
            case "complaint" -> "I'm sorry for the inconvenience.";
            default -> "I don't understand. Can you rephrase?";
        };

        ChatMessage msg = new ChatMessage();
        msg.setUserText(text);
        msg.setBotResponse(response);
        msg.setIntent(intent);

        return repo.save(msg);
    }
}
