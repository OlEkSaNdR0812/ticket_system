package com.example.ticket_system.controller;

import com.example.ticket_system.service.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/analyze")
public class SentimentController {

    private final SentimentRuleService rule;
    private final SentimentMLService ml;
    private final TfIdfService tfidf;
    private final SimilarityService sim;
    private final EmbeddingService emb;

    public SentimentController(SentimentRuleService r,
                               SentimentMLService m,
                               TfIdfService t,
                               SimilarityService s,
                               EmbeddingService e) {
        rule = r;
        ml = m;
        tfidf = t;
        sim = s;
        emb = e;
    }

    @PostMapping
    public Map<String,Object> analyze(@RequestBody List<String> texts) {

        Map<String,Double> v1 = tfidf.computeTFIDF(texts.get(0), texts);
        Map<String,Double> v2 = tfidf.computeTFIDF(texts.get(1), texts);

        return Map.of(
                "text1", texts.get(0),
                "text2", texts.get(1),

                "rule_text1", rule.analyze(texts.get(0)),
                "rule_text2", rule.analyze(texts.get(1)),

                "ml_text1", ml.analyze(texts.get(0)),
                "ml_text2", ml.analyze(texts.get(1)),

                "tfidf_similarity", sim.cosineSimilarity(v1, v2),
                "embedding_similarity", emb.getSimilarity(texts.get(0), texts.get(1))
        );
    }
}
