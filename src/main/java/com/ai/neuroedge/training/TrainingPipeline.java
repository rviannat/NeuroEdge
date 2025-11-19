package com.ai.neuroedge.training;

import com.ai.neuroedge.models.BaseModel;
import com.ai.neuroedge.models.LSTMModel;
import com.ai.neuroedge.models.CNNModel;
import com.ai.neuroedge.models.XGBoostModel;

import java.util.List;
import java.util.Random;

/**
 * Pipeline automatizado que cria, treina e compara vários modelos.
 */
public class TrainingPipeline {

    private final ModelTrainer trainer = new ModelTrainer();

    /**
     * Executa o treinamento automático de múltiplos modelos.
     */
    public void execute() {
        trainModels();
        evaluateResults();
    }

    public void runAutoTraining(List<Double> data) {
        List<Double> trainData = data.subList(0, (int) (data.size() * 0.8));
        List<Double> testData = data.subList((int) (data.size() * 0.8), data.size());

        BaseModel[] models = {
                new LSTMModel(),
                new CNNModel(),
                new XGBoostModel()
        };

        double bestScore = Double.NEGATIVE_INFINITY;
        BaseModel bestModel = null;

        for (BaseModel model : models) {
            System.out.println("\n🧠 Treinando modelo: " + model.getName());
            trainer.train(model, trainData);
            double score = trainer.evaluate(model, testData);

            if (score > bestScore) {
                bestScore = score;
                bestModel = model;
            }
        }

        if (bestModel != null) {
            System.out.println("\n🏆 Melhor modelo: " + bestModel.getName() + " com score " + bestScore);
            bestModel.save("models/best_model.bin");
        } else {
            System.out.println("⚠️ Nenhum modelo obteve desempenho satisfatório.");
        }
    }

    /**
     * Gera dados simulados para testes locais.
     */
    public static List<Double> generateSampleData(int size) {
        return new Random().doubles(size, 1.0, 1.5).boxed().toList();
    }
}
