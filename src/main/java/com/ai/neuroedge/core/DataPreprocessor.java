package com.ai.neuroedge.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Normaliza e prepara os dados para os modelos de IA.
 * Pode aplicar normalização min-max, padronização z-score etc.
 */
public class DataPreprocessor {

    public List<double[]> normalize(List<double[]> data) {
        if (data.isEmpty()) return data;

        int cols = data.get(0).length;
        double[] min = new double[cols];
        double[] max = new double[cols];

        for (int i = 0; i < cols; i++) {
            min[i] = Double.MAX_VALUE;
            max[i] = -Double.MAX_VALUE;
        }

        // calcula min e max
        for (double[] row : data) {
            for (int i = 0; i < cols; i++) {
                if (row[i] < min[i]) min[i] = row[i];
                if (row[i] > max[i]) max[i] = row[i];
            }
        }

        // aplica normalização
        List<double[]> normalized = new ArrayList<>();
        for (double[] row : data) {
            double[] norm = new double[cols];
            for (int i = 0; i < cols; i++) {
                if (max[i] == min[i]) norm[i] = 0.0;
                else norm[i] = (row[i] - min[i]) / (max[i] - min[i]);
            }
            normalized.add(norm);
        }
        return normalized;
    }
}
