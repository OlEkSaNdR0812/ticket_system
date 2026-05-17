package com.example.ticket_system.service;

import opennlp.tools.namefind.NameFinderME;
import opennlp.tools.namefind.TokenNameFinderModel;
import opennlp.tools.tokenize.Tokenizer;
import opennlp.tools.tokenize.TokenizerME;
import opennlp.tools.tokenize.TokenizerModel;
import opennlp.tools.util.Span;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class NlpService {

    public List<String> tokenize(String text) throws IOException {
        InputStream is = new ClassPathResource("models/en-token.bin").getInputStream();
        TokenizerModel model = new TokenizerModel(is);
        Tokenizer tokenizer = new TokenizerME(model);

        return Arrays.asList(tokenizer.tokenize(text));
    }

    public List<String> findNames(String text) throws IOException {
        InputStream is = new ClassPathResource("models/en-ner-person.bin").getInputStream();
        TokenNameFinderModel model = new TokenNameFinderModel(is);
        NameFinderME finder = new NameFinderME(model);

        String[] tokens = tokenize(text).toArray(new String[0]);
        Span[] spans = finder.find(tokens);

        List<String> names = new ArrayList<>();
        for (Span span : spans) {
            names.add(tokens[span.getStart()]);
        }

        return names;
    }

    public List<String> findCustomNames(String text) throws IOException {
        InputStream is = new ClassPathResource("models/custom-ner.bin").getInputStream();
        TokenNameFinderModel model = new TokenNameFinderModel(is);
        NameFinderME finder = new NameFinderME(model);

        String[] tokens = tokenize(text).toArray(new String[0]);
        Span[] spans = finder.find(tokens);

        List<String> names = new ArrayList<>();
        for (Span span : spans) {
            names.add(tokens[span.getStart()]);
        }

        return names;
    }
}
