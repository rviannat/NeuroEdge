package com.ai.neuroedge.ui;

import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;

import java.util.List;
import java.util.Map;

public class NeuroEdgeDashboard {

    public void showModelPerformance(Map<String, List<Double>> performanceMap) {
        XYChart chart = new XYChartBuilder()
                .width(900)
                .height(600)
                .title("Desempenho dos Modelos")
                .xAxisTitle("Épocas")
                .yAxisTitle("Acurácia")
                .theme(Styler.ChartTheme.GGPlot2)
                .build();

        performanceMap.forEach(chart::addSeries);
        new SwingWrapper<>(chart).displayChart();
    }

    public void showStrategyComparison(Map<String, Double> returnsMap) {
        CategoryChart chart = new CategoryChartBuilder()
                .width(800)
                .height(500)
                .title("Comparação de Estratégias")
                .xAxisTitle("Estratégias")
                .yAxisTitle("Retorno (%)")
                .theme(Styler.ChartTheme.Matlab)
                .build();

        chart.addSeries("Retornos", returnsMap.keySet().stream().toList(),
                returnsMap.values().stream().toList());

        new SwingWrapper<>(chart).displayChart();
    }
}
