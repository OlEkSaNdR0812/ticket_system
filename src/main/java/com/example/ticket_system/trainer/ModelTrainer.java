package com.example.ticket_system.trainer;

import opennlp.tools.namefind.*;
import opennlp.tools.util.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class ModelTrainer {
    public static void main(String[] args) throws IOException {
        InputStreamFactory dataIn = new MarkableFileInputStreamFactory(new File("train.txt"));
        ObjectStream<String> lineStream = new PlainTextByLineStream(dataIn, StandardCharsets.UTF_8);
        ObjectStream<NameSample> sampleStream = new NameSampleDataStream(lineStream);

        TokenNameFinderModel model = NameFinderME.train(
                "en",
                null,
                sampleStream,
                TrainingParameters.defaultParams(),
                new TokenNameFinderFactory()
        );

        try (OutputStream modelOut = new FileOutputStream("custom-ner.bin")) {
            model.serialize(modelOut);
        }

        System.out.println("Модель натренована!");
    }
}
