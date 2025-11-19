package com.ai.neuroedge.reporting;

import org.knowm.xchart.*;
import org.knowm.xchart.style.markers.SeriesMarkers;
import java.io.File;
import java.util.*;

/**
 * Cria gráficos de ranking e comparação visual de desempenho entre modelos.
 */
public class RankingVisualizer {

    public void generateRankingChart(List<PerformanceReport> reports) {
        List<String> modelNames = new ArrayList<>();
        List<Double> accuracies = new ArrayList<>();
        List<Double> profits = new ArrayList<>();

        for (PerformanceReport r : reports) {
            modelNames.add(r.getModelName());
            accuracies.add(r.getAccuracy());
            profits.add(r.getProfitFactor());
        }

        CategoryChart chart = new CategoryChartBuilder()
                .width(800)
                .height(600)
                .title("NeuroEdge Model Ranking")
                .xAxisTitle("Modelos")
                .yAxisTitle("Score (Accuracy * ProfitFactor)")
                .build();

        List<Double> scores = new ArrayList<>();
        for (int i = 0; i < accuracies.size(); i++)
            scores.add(accuracies.get(i) * profits.get(i));

        chart.addSeries("Score", modelNames, scores).setMarker(SeriesMarkers.CIRCLE);

        try {
            new SwingWrapper<>(chart).displayChart();
            BitmapEncoder.saveBitmap(chart, "docs/reports/model_ranking", BitmapEncoder.BitmapFormat.PNG);
            System.out.println("🏆 Gráfico de ranking salvo em docs/reports/model_ranking.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
