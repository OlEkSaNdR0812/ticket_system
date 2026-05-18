package com.example.ticket_system.service;

import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class SentimentRuleService {

    private final Set<String> positiveWords = Set.of(
            "good","great","excellent","amazing","love","nice","awesome"
    );

    private final Set<String> negativeWords = Set.of(
            "bad","terrible","awful","hate","poor","worst"
    );

    public String analyze(String text) {

        String[] words = text.toLowerCase().split("\\s+");

        int score = 0;

        for (String w : words) {
            if (positiveWords.contains(w)) score++;
            if (negativeWords.contains(w)) score--;
        }

        if (score > 0) return "POSITIVE";
        if (score < 0) return "NEGATIVE";
        return "NEUTRAL";
    }
}
