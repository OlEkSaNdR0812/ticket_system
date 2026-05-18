package com.example.ticket_system.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SimilarityService {

    public double cosineSimilarity(Map<String, Double> v1, Map<String, Double> v2) {

        Set<String> all = new HashSet<>();
        all.addAll(v1.keySet());
        all.addAll(v2.keySet());

        double dot = 0, norm1 = 0, norm2 = 0;

        for (String w : all) {
            double a = v1.getOrDefault(w, 0.0);
            double b = v2.getOrDefault(w, 0.0);

            dot += a * b;
            norm1 += a * a;
            norm2 += b * b;
        }

        return dot / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }
}
