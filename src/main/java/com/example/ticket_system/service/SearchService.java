package com.example.ticket_system.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SearchService {

    private final List<String> documents = new ArrayList<>();

    public void addDocument(String text) {
        documents.add(text);
    }

    public List<String> search(String keyword) {

        Map<String, Integer> scores = new HashMap<>();

        for (String doc : documents) {
            int count = countOccurrences(doc.toLowerCase(), keyword.toLowerCase());
            if (count > 0) {
                scores.put(doc, count);
            }
        }

        return scores.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .map(Map.Entry::getKey)
                .toList();
    }

    private int countOccurrences(String text, String keyword) {
        return text.split(keyword, -1).length - 1;
    }
}
