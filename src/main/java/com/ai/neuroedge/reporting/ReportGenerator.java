package com.ai.neuroedge.reporting;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * Gera relatórios textuais e tabulares sobre o desempenho dos modelos e estratégias.
 */
public class ReportGenerator {

    private static final String OUTPUT_DIR = "docs/reports/";

    public void generateTextReport(List<PerformanceReport> reports) {
        try {
            Files.createDirectories(Paths.get(OUTPUT_DIR));
            File file = new File(OUTPUT_DIR + "performance_report.txt");
            try (PrintWriter writer = new PrintWriter(file)) {
                writer.println("=== NEUROEDGE PERFORMANCE REPORT ===\n");
                for (PerformanceReport r : reports) {
                    writer.printf("Model: %s%n", r.getModelName());
                    writer.printf(" - Accuracy: %.4f%n", r.getAccuracy());
                    writer.printf(" - Precision: %.4f%n", r.getPrecision());
                    writer.printf(" - Recall: %.4f%n", r.getRecall());
                    writer.printf(" - Profit Factor: %.4f%n", r.getProfitFactor());
                    writer.printf(" - Sharpe Ratio: %.4f%n", r.getSharpeRatio());
                    writer.println();
                }
            }
            System.out.println("📄 Relatório gerado em: " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void generateCSVReport(List<PerformanceReport> reports) {
        try {
            Files.createDirectories(Paths.get(OUTPUT_DIR));
            File file = new File(OUTPUT_DIR + "performance_report.csv");
            try (PrintWriter writer = new PrintWriter(file)) {
                writer.println("Model,Accuracy,Precision,Recall,ProfitFactor,SharpeRatio");
                for (PerformanceReport r : reports) {
                    writer.printf(Locale.US, "%s,%.4f,%.4f,%.4f,%.4f,%.4f%n",
                            r.getModelName(), r.getAccuracy(), r.getPrecision(), r.getRecall(),
                            r.getProfitFactor(), r.getSharpeRatio());
                }
            }
            System.out.println("📊 CSV gerado em: " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
