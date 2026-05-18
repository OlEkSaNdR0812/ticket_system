package com.example.ticket_system.service;

import opennlp.tools.doccat.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class SentimentMLService {

    private DocumentCategorizerME categorizer;

    public SentimentMLService() throws Exception {

        InputStream modelStream =
                getClass().getResourceAsStream("/models/sentiment.bin");

        DoccatModel model = new DoccatModel(modelStream);

        categorizer = new DocumentCategorizerME(model);
    }

    public String analyze(String text) {
        String[] tokens = text.trim().split("\\s+");
        double[] outcomes = categorizer.categorize(tokens);
        return categorizer.getBestCategory(outcomes);
    }
}
