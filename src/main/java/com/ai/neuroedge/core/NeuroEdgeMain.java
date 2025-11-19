package com.ai.neuroedge.core;

import com.ai.neuroedge.training.TrainingPipeline;
import com.ai.neuroedge.strategies.StrategyManager;
import com.ai.neuroedge.reporting.PerformanceReport;
import com.ai.neuroedge.ui.ConsoleUI;

import java.util.Scanner;

/**
 * Ponto de entrada principal do sistema NeuroEdge.
 * Gera menu interativo (CLI) para execução dos módulos principais.
 */
public class NeuroEdgeMain {

    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI(modelRegistry, strategyManager, trainingPipeline, reportGenerator);
        ui.start();
    }
}
