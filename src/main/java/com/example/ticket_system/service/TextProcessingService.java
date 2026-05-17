package com.example.ticket_system.service;

import opennlp.tools.doccat.DoccatModel;
import opennlp.tools.doccat.DocumentCategorizerME;
import opennlp.tools.stemmer.PorterStemmer;
import opennlp.tools.tokenize.Tokenizer;
import opennlp.tools.tokenize.TokenizerME;
import opennlp.tools.tokenize.TokenizerModel;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TextProcessingService {

    //Нормалізація
    public String normalize(String text) {
        return text
                .toLowerCase()
                .replaceAll("[^a-zA-Zа-яА-Я ]", "")
                .trim();
    }

    //Токенізація
    public List<String> tokenize(String text) throws IOException {
        InputStream is = new ClassPathResource("models/en-token.bin").getInputStream();
        TokenizerModel model = new TokenizerModel(is);
        Tokenizer tokenizer = new TokenizerME(model);

        return Arrays.asList(tokenizer.tokenize(text));
    }

    //Стемінг
    public List<String> stem(List<String> tokens) {
        PorterStemmer stemmer = new PorterStemmer();

        return tokens.stream()
                .map(stemmer::stem)
                .collect(Collectors.toList());
    }

    //Повний pipeline
    public Map<String, Object> process(String text) throws IOException {
        String normalized = normalize(text);
        List<String> tokens = tokenize(normalized);
        List<String> stems = stem(tokens);

        Map<String, Object> result = new HashMap<>();
        result.put("original", text);
        result.put("normalized", normalized);
        result.put("tokens", tokens);
        result.put("stems", stems);

        return result;
    }
    public String classify(String text) throws IOException {
        InputStream is = new ClassPathResource("models/doccat.bin").getInputStream();
        DoccatModel model = new DoccatModel(is);

        DocumentCategorizerME categorizer = new DocumentCategorizerME(model);

        String[] tokens = text.split(" "); // або через tokenize()

        double[] outcomes = categorizer.categorize(tokens);
        return categorizer.getBestCategory(outcomes);
    }
}
