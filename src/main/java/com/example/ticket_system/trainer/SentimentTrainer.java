package com.example.ticket_system.trainer;

import opennlp.tools.doccat.*;
import opennlp.tools.util.*;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class SentimentTrainer {

    public static void main(String[] args) throws IOException {

        InputStreamFactory dataIn = new MarkableFileInputStreamFactory(
                new File("src/main/resources/train/sentiment.txt")
        );

        ObjectStream<String> lineStream =
                new PlainTextByLineStream(dataIn, StandardCharsets.UTF_8);

        ObjectStream<DocumentSample> sampleStream =
                new DocumentSampleStream(lineStream);

        DoccatModel model = DocumentCategorizerME.train(
                "en",
                sampleStream,
                TrainingParameters.defaultParams(),
                new DoccatFactory()
        );

        try (OutputStream modelOut =
                     new FileOutputStream("src/main/resources/models/sentiment.bin")) {
            model.serialize(modelOut);
        }

        System.out.println("MODEL TRAINED!");
    }
}