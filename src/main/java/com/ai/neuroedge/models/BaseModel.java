package com.ai.neuroedge.models;

import com.ai.neuroedge.core.ModelEvaluator;
import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.deeplearning4j.nn.api.Model;
import org.nd4j.linalg.dataset.api.iterator.DataSetIterator;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Classe base abstrata para todos os modelos de IA do NeuroEdge.
 * Define interface padrão para treino, predição e avaliação.
 */
public abstract class BaseModel {
    protected String name;
    protected Model model;

    public BaseModel(String name) {
        this.name = name;
    }

    public abstract void build(int inputSize, int outputSize);

    public abstract void train(DataSetIterator trainData);

    public abstract List<Double> predict(DataSetIterator testData);

    public void evaluate(List<Double> predicted, List<Double> actual) {
        ModelEvaluator evaluator = new ModelEvaluator();
        double rmse = evaluator.rmse(predicted, actual);
        double acc = evaluator.accuracy(predicted, actual);
        evaluator.printSummary(rmse, acc);
    }

    public void save(String path) {
        try {
            if (model instanceof MultiLayerNetwork)
                ((MultiLayerNetwork) model).save(new File(path), true);
            System.out.println("📁 Modelo salvo em: " + path);
        } catch (IOException e) {
            System.err.println("Erro ao salvar modelo: " + e.getMessage());
        }
    }

    public String getName() {
        return name;
    }
}
