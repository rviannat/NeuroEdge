package com.ai.neuroedge.ui;

import org.knowm.xchart.*;
import java.util.*;

/**
 * Renderiza gráficos de resultados e desempenho.
 */
public class ChartRenderer {

    public static void renderPerformanceChart(Map<String, Double> performanceData) {
        List<String> labels = new ArrayList<>(performanceData.keySet());
        List<Double> values = new ArrayList<>(performanceData.values());

        CategoryChart chart = new CategoryChartBuilder()
                .width(800).height(600)
                .title("📊 Desempenho das Estratégias")
                .xAxisTitle("Estratégia")
                .yAxisTitle("Lucro (%)")
                .build();

        chart.addSeries("Performance", labels, values);
        new SwingWrapper<>(chart).displayChart();
    }
}
