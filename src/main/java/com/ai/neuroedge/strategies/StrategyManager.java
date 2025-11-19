package com.ai.neuroedge.strategies;

import com.ai.neuroedge.models.BaseModel;

import java.util.*;

/**
 * Gerencia e executa múltiplas estratégias.
 * Responsável por rodar os testes e gerar o ranking automático.
 */
public class StrategyManager {

    private final List<Strategy> strategies = new ArrayList<>();

    public void registerStrategy(Strategy strategy) {
        strategies.add(strategy);
    }

    public Map<String, Double> runAll(List<Double> data, BaseModel model) {
        Map<String, Double> results = new LinkedHashMap<>();
        for (Strategy strategy : strategies) {
            double result = strategy.execute(data, model);
            results.put(strategy.getName(), result);
        }
        return results;
    }

    public void printRanking(Map<String, Double> results) {
        System.out.println("\n🏆 RANKING DE ESTRATÉGIAS");
        results.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry -> System.out.printf(" - %-30s: %.4f%n", entry.getKey(), entry.getValue()));
    }
}
