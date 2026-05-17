package com.example.ticket_system.controller;

import com.example.ticket_system.service.NlpService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/nlp")
public class NlpController {

    private final NlpService nlpService;

    public NlpController(NlpService nlpService) {
        this.nlpService = nlpService;
    }

    @GetMapping("/tokenize")
    public List<String> tokenize(@RequestParam String text) throws IOException {
        return nlpService.tokenize(text);
    }

    @GetMapping("/names")
    public List<String> names(@RequestParam String text) throws IOException {
        return nlpService.findNames(text);
    }

    @GetMapping("/custom-names")
    public List<String> findCustomNames(@RequestParam String text) throws IOException {
        return nlpService.findNames(text);
    }
}
