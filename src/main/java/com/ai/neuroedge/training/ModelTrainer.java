package com.ai.neuroedge.training;

import com.ai.neuroedge.models.BaseModel;
import java.util.List;

/**
 * Implementação padrão do Trainer.
 * Executa o treinamento, avaliação e salvamento do modelo.
 */
public class ModelTrainer implements Trainer {

    @Override
    public void train(BaseModel model, List<Double> data) {
        System.out.println("🚀 Iniciando treinamento do modelo: " + model.getName());
        model.train(data);
        System.out.println("✅ Treinamento concluído!");
    }

    @Override
    public double evaluate(BaseModel model, List<Double> testData) {
        System.out.println("📊 Avaliando modelo: " + model.getName());
        double score = model.evaluate(testData);
        System.out.println("🔹 Resultado da avaliação: " + score);
        return score;
    }

    /**
     * Executa o ciclo completo de treino, avaliação e salvamento.
     */
    public void trainAndSave(BaseModel model, List<Double> trainData, List<Double> testData, String path) {
        train(model, trainData);
        evaluate(model, testData);
        model.save(path);
        System.out.println("💾 Modelo salvo em: " + path);
    }
}
