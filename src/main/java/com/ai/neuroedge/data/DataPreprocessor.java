package com.ai.neuroedge.data;

import java.util.*;
import java.util.stream.*;

/**
 * Realiza a limpeza e normalização dos dados antes do treinamento.
 */
public class DataPreprocessor {

    public List<Map<String, Double>> normalize(List<Map<String, Double>> data) {
        if (data.isEmpty()) return data;

        Map<String, Double> minValues = new HashMap<>();
        Map<String, Double> maxValues = new HashMap<>();

        for (String key : data.get(0).keySet()) {
            double min = Double.MAX_VALUE;
            double max = Double.MIN_VALUE;
            for (Map<String, Double> row : data) {
                double value = row.get(key);
                min = Math.min(min, value);
                max = Math.max(max, value);
            }
            minValues.put(key, min);
            maxValues.put(key, max);
        }

        return data.stream().map(row -> {
            Map<String, Double> normalized = new HashMap<>();
            for (String key : row.keySet()) {
                double min = minValues.get(key);
                double max = maxValues.get(key);
                double value = row.get(key);
                double norm = (value - min) / (max - min + 1e-8);
                normalized.put(key, norm);
            }
            return normalized;
        }).collect(Collectors.toList());
    }

    public List<Map<String, Double>> removeOutliers(List<Map<String, Double>> data, double zThreshold) {
        if (data.isEmpty()) return data;
        List<Map<String, Double>> cleanData = new ArrayList<>();
        for (Map<String, Double> row : data) {
            boolean valid = row.values().stream().allMatch(v -> Math.abs(v) < zThreshold);
            if (valid) cleanData.add(row);
        }
        return cleanData;
    }
}
