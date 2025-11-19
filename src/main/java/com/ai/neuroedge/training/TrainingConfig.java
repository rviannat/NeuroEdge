package com.ai.neuroedge.training;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Lê parâmetros de configuração de treinamento do arquivo config.properties.
 */
public class TrainingConfig {

    private final Properties props = new Properties();

    public TrainingConfig(String path) {
        try (FileInputStream fis = new FileInputStream(path)) {
            props.load(fis);
        } catch (IOException e) {
            System.err.println("⚠️ Erro ao carregar config.properties: " + e.getMessage());
        }
    }

    public int getEpochs() {
        return Integer.parseInt(props.getProperty("training.epochs", "50"));
    }

    public double getLearningRate() {
        return Double.parseDouble(props.getProperty("training.learning_rate", "0.001"));
    }

    public String getModelSavePath() {
        return props.getProperty("model.save_path", "models/");
    }

    public String getApiKey() {
        return props.getProperty("api.key", "");
    }
}
