package com.example.ticket_system.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TfIdfService {

    public Map<String, Double> computeTF(String text) {

        Map<String, Double> tf = new HashMap<>();
        String[] words = text.toLowerCase().split("\\s+");

        for (String w : words) {
            tf.put(w, tf.getOrDefault(w, 0.0) + 1);
        }

        int total = words.length;
        tf.replaceAll((k,v) -> v / total);

        return tf;
    }

    public double computeIDF(String word, List<String> docs) {

        long count = docs.stream()
                .filter(d -> d.contains(word))
                .count();

        return Math.log((double) docs.size() / (1 + count));
    }

    public Map<String, Double> computeTFIDF(String text, List<String> docs) {

        Map<String, Double> tf = computeTF(text);
        Map<String, Double> tfidf = new HashMap<>();

        for (String word : tf.keySet()) {
            tfidf.put(word, tf.get(word) * computeIDF(word, docs));
        }

        return tfidf;
    }
}