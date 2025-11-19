package com.ai.neuroedge.reporting;

import java.text.DecimalFormat;

/**
 * Utilitários para formatação e cálculo de métricas nos relatórios.
 */
public class ReportUtils {

    private static final DecimalFormat df = new DecimalFormat("#.####");

    public static String formatDouble(double value) {
        return df.format(value);
    }

    public static double calculateScore(double accuracy, double profitFactor) {
        return accuracy * profitFactor;
    }

    public static String colorize(double score) {
        if (score > 0.8) return "🟢 Excelente";
        if (score > 0.6) return "🟡 Bom";
        return "🔴 Ruim";
    }
}
