package com.example.ticket_system.service;

import opennlp.tools.doccat.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class IntentService {

    private DocumentCategorizerME categorizer;

    public IntentService() throws Exception {
        InputStream is = getClass().getResourceAsStream("/models/intent.bin");
        DoccatModel model = new DoccatModel(is);
        categorizer = new DocumentCategorizerME(model);
    }

    public String detectIntent(String text) {
        String[] tokens = text.trim().split("\\s+");
        double[] probs = categorizer.categorize(tokens);
        return categorizer.getBestCategory(probs);
    }
}
