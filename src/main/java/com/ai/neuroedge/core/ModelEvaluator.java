package com.ai.neuroedge.core;

import java.util.List;

/**
 * Avalia a performance de modelos após o treino.
 * Calcula métricas básicas: RMSE, precisão, recall etc.
 */
public class ModelEvaluator {

    public double rmse(List<Double> predicted, List<Double> actual) {
        double sum = 0.0;
        for (int i = 0; i < predicted.size(); i++) {
            double diff = predicted.get(i) - actual.get(i);
            sum += diff * diff;
        }
        return Math.sqrt(sum / predicted.size());
    }

    public double accuracy(List<Double> predicted, List<Double> actual) {
        int correct = 0;
        for (int i = 0; i < predicted.size(); i++) {
            if (Math.signum(predicted.get(i)) == Math.signum(actual.get(i)))
                correct++;
        }
        return (double) correct / predicted.size();
    }

    public void printSummary(double rmse, double acc) {
        System.out.println("📊 Avaliação de Modelo:");
        System.out.printf("RMSE: %.5f%n", rmse);
        System.out.printf("Acurácia: %.2f%%%n", acc * 100);
    }
}
