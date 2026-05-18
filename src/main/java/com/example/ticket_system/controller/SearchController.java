package com.example.ticket_system.controller;

import com.example.ticket_system.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SearchService service;

    public SearchController(SearchService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public String add(@RequestBody String text) {
        service.addDocument(text);
        return "Added";
    }

    @GetMapping
    public List<String> search(@RequestParam String q) {
        return service.search(q);
    }
}