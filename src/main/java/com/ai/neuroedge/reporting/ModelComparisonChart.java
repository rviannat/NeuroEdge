package com.ai.neuroedge.reporting;

import org.knowm.xchart.*;
import java.util.*;

/**
 * Gera um gráfico comparando desempenho de múltiplos modelos ao longo do tempo.
 */
public class ModelComparisonChart {

    public void plotComparison(Map<String, double[]> modelPerformances) {
        XYChart chart = new XYChartBuilder()
                .width(900)
                .height(600)
                .title("Comparação de Desempenho dos Modelos")
                .xAxisTitle("Epoch / Iteração")
                .yAxisTitle("Profit Factor")
                .build();

        for (Map.Entry<String, double[]> entry : modelPerformances.entrySet()) {
            double[] xData = new double[entry.getValue().length];
            for (int i = 0; i < xData.length; i++) xData[i] = i + 1;
            chart.addSeries(entry.getKey(), xData, entry.getValue());
        }

        try {
            new SwingWrapper<>(chart).displayChart();
            BitmapEncoder.saveBitmap(chart, "docs/reports/model_comparison", BitmapEncoder.BitmapFormat.PNG);
            System.out.println("📊 Comparativo salvo em docs/reports/model_comparison.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
