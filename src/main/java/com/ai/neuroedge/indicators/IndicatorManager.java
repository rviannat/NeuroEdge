package com.ai.neuroedge.indicators;

import java.util.*;

/**
 * Gerencia múltiplos indicadores simultaneamente.
 */
public class IndicatorManager {

    private final List<TechnicalIndicator> indicators = new ArrayList<>();

    public void addIndicator(TechnicalIndicator indicator) {
        indicators.add(indicator);
    }

    public Map<String, double[]> calculateAll(List<Double> prices) {
        Map<String, double[]> results = new LinkedHashMap<>();
        for (TechnicalIndicator ind : indicators) {
            results.put(ind.getName(), ind.calculate(prices));
        }
        return results;
    }

    public void printSummary(Map<String, double[]> data) {
        System.out.println("📊 Indicadores calculados:");
        data.forEach((name, values) ->
                System.out.printf(" - %s: último valor %.2f%n", name, values[values.length - 1]));
    }
}
