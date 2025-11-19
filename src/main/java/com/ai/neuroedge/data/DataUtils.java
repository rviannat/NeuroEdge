package com.ai.neuroedge.data;

import java.util.*;

/**
 * Funções auxiliares para manipulação de dados e estatísticas.
 */
public class DataUtils {

    public static double mean(List<Double> values) {
        return values.stream().mapToDouble(v -> v).average().orElse(0);
    }

    public static double stdDev(List<Double> values) {
        double mean = mean(values);
        double variance = values.stream().mapToDouble(v -> Math.pow(v - mean, 2)).average().orElse(0);
        return Math.sqrt(variance);
    }

    public static List<Double> extractColumn(List<Map<String, Double>> data, String column) {
        List<Double> list = new ArrayList<>();
        for (Map<String, Double> row : data) {
            if (row.containsKey(column)) list.add(row.get(column));
        }
        return list;
    }
}
