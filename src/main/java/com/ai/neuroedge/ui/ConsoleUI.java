package com.ai.neuroedge.ui;

import com.ai.neuroedge.core.ModelRegistry;
import com.ai.neuroedge.strategies.StrategyManager;
import com.ai.neuroedge.training.TrainingPipeline;
import com.ai.neuroedge.reporting.ReportGenerator;

import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    private final ModelRegistry modelRegistry;
    private final StrategyManager strategyManager;
    private final TrainingPipeline trainingPipeline;
    private final ReportGenerator reportGenerator;

    public ConsoleUI(ModelRegistry modelRegistry,
                     StrategyManager strategyManager,
                     TrainingPipeline trainingPipeline,
                     ReportGenerator reportGenerator) {
        this.modelRegistry = modelRegistry;
        this.strategyManager = strategyManager;
        this.trainingPipeline = trainingPipeline;
        this.reportGenerator = reportGenerator;
    }

    public void start() {
        UILogger.info("=== NeuroEdge Console ===");
        boolean running = true;

        while (running) {
            System.out.println("\n1. Treinar Modelos");
            System.out.println("2. Executar Estratégias");
            System.out.println("3. Gerar Relatório de Ranking");
            System.out.println("4. Sair");
            System.out.print("Selecione uma opção: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> trainingPipeline.execute();
                case 2 -> strategyManager.deployStrategies();
                case 3 -> reportGenerator.generatePerformanceReport();
                case 4 -> running = false;
                default -> System.out.println("Opção inválida!");
            }
        }

        UILogger.info("Encerrando aplicação...");
    }
}
