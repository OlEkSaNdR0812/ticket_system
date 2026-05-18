package com.example.ticket_system.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class EmbeddingService {

    private final RestTemplate rest = new RestTemplate();

    public double getSimilarity(String t1, String t2) {

        Map<String,String> req = Map.of(
                "text1", t1,
                "text2", t2
        );

        Map res = rest.postForObject(
                "http://localhost:5000/similarity",
                req,
                Map.class
        );

        return (double) res.get("similarity");
    }
}
