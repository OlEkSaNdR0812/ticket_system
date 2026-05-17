package com.example.ticket_system.trainer;

import opennlp.tools.doccat.*;
import opennlp.tools.util.*;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class DocClassifierTrainer {

    public static void main(String[] args) throws IOException {

        File trainingFile = new File("train.txt");

        InputStreamFactory dataIn =
                new MarkableFileInputStreamFactory(trainingFile);

        ObjectStream<String> lineStream =
                new PlainTextByLineStream(dataIn, StandardCharsets.UTF_8);

        ObjectStream<DocumentSample> sampleStream =
                new DocumentSampleStream(lineStream);

        TrainingParameters params = new TrainingParameters();
        params.put(TrainingParameters.ALGORITHM_PARAM, "MAXENT");
        params.put(TrainingParameters.ITERATIONS_PARAM, "200");
        params.put(TrainingParameters.CUTOFF_PARAM, "0");

        DoccatModel model;

        try (ObjectStream<DocumentSample> stream = sampleStream) {
            model = DocumentCategorizerME.train(
                    "en",
                    stream,
                    params,
                    new DoccatFactory()
            );
        }

        try (OutputStream modelOut = new FileOutputStream("doccat.bin")) {
            model.serialize(modelOut);
        }

        System.out.println("Model trained successfully!");
    }
}