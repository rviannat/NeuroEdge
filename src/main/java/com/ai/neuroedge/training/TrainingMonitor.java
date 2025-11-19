package com.ai.neuroedge.training;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Monitora o progresso de treinamento e registra estatísticas.
 */
public class TrainingMonitor {

    private final List<String> logs = new ArrayList<>();

    public void log(String message) {
        String entry = String.format("[%s] %s", LocalDateTime.now(), message);
        logs.add(entry);
        System.out.println(entry);
    }

    public List<String> getLogs() {
        return logs;
    }

    public void printSummary() {
        System.out.println("\n📘 RESUMO DO TREINAMENTO:");
        logs.forEach(System.out::println);
    }
}
