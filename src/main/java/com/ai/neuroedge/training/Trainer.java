package com.ai.neuroedge.training;

import com.ai.neuroedge.models.BaseModel;
import java.util.List;

/**
 * Interface base para todos os treinadores de modelos.
 * Define as operações fundamentais de treino e avaliação.
 */
public interface Trainer {

    /**
     * Treina o modelo com base em dados históricos.
     *
     * @param model modelo de IA a ser treinado
     * @param data lista de valores históricos (preços, indicadores, etc)
     */
    void train(BaseModel model, List<Double> data);

    /**
     * Avalia a performance do modelo em dados de teste.
     *
     * @param model modelo treinado
     * @param testData dados de validação
     * @return métrica de acurácia ou erro
     */
    double evaluate(BaseModel model, List<Double> testData);
}
