package com.example.ticket_system.service;

import opennlp.tools.namefind.*;
import opennlp.tools.tokenize.SimpleTokenizer;
import opennlp.tools.util.Span;

import java.io.InputStream;
import java.util.*;

public class NerService {

    private TokenNameFinderModel personModel;
    private TokenNameFinderModel orgModel;
    private TokenNameFinderModel locationModel;

    public NerService() {
        try {
            personModel = loadModel("models/en-ner-person.bin");
            orgModel = loadModel("models/en-ner-organization.bin");
            locationModel = loadModel("models/en-ner-location.bin");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private TokenNameFinderModel loadModel(String path) throws Exception {
        InputStream modelIn = getClass().getClassLoader().getResourceAsStream(path);
        return new TokenNameFinderModel(modelIn);
    }

    public Map<String, List<String>> extractEntities(String text) {

        SimpleTokenizer tokenizer = SimpleTokenizer.INSTANCE;
        String[] tokens = tokenizer.tokenize(text);

        Map<String, List<String>> result = new HashMap<>();
        result.put("PERSON", find(personModel, tokens));
        result.put("ORG", find(orgModel, tokens));
        result.put("LOCATION", find(locationModel, tokens));

        return result;
    }

    private List<String> find(TokenNameFinderModel model, String[] tokens) {

        NameFinderME nameFinder = new NameFinderME(model);
        Span[] spans = nameFinder.find(tokens);

        List<String> entities = new ArrayList<>();

        for (Span span : spans) {
            StringBuilder sb = new StringBuilder();
            for (int i = span.getStart(); i < span.getEnd(); i++) {
                sb.append(tokens[i]).append(" ");
            }
            entities.add(sb.toString().trim());
        }

        return entities;
    }
}