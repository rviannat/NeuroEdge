package com.ai.neuroedge.core;

import com.ai.neuroedge.strategies.Strategy;
import com.ai.neuroedge.strategies.StrategyManager;
import com.ai.neuroedge.reporting.PerformanceReport;

import java.util.List;

/**
 * Executa estratégias de trading e gera resultados simulados.
 */
public class StrategyExecutor {

    public void executeAll() {
        System.out.println("🚀 Executando estratégias...");

        StrategyManager manager = new StrategyManager();
        List<Strategy> strategies = manager.getStrategies();

        for (Strategy s : strategies) {
            System.out.println("→ Rodando " + s.getName());
            s.run();
        }

        new PerformanceReport().generate();
        System.out.println("✅ Estratégias executadas e relatórios gerados.");
    }
}
