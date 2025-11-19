package com.ai.neuroedge.reporting;

import java.util.Map;

/**
 * Estrutura de dados que contém as métricas de desempenho de um modelo ou estratégia.
 */
public class PerformanceReport {

    private String modelName;
    private double accuracy;
    private double precision;
    private double recall;
    private double profitFactor;
    private double sharpeRatio;
    private Map<String, Double> additionalMetrics;

    public PerformanceReport(String modelName, double accuracy, double precision, double recall,
                             double profitFactor, double sharpeRatio, Map<String, Double> additionalMetrics) {
        this.modelName = modelName;
        this.accuracy = accuracy;
        this.precision = precision;
        this.recall = recall;
        this.profitFactor = profitFactor;
        this.sharpeRatio = sharpeRatio;
        this.additionalMetrics = additionalMetrics;
    }

    public String getModelName() { return modelName; }
    public double getAccuracy() { return accuracy; }
    public double getPrecision() { return precision; }
    public double getRecall() { return recall; }
    public double getProfitFactor() { return profitFactor; }
    public double getSharpeRatio() { return sharpeRatio; }
    public Map<String, Double> getAdditionalMetrics() { return additionalMetrics; }
}
