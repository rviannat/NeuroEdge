package com.ai.neuroedge.strategies;

import com.ai.neuroedge.models.BaseModel;
import java.util.List;

/**
 * Interface base para todas as estratégias.
 * Cada estratégia deve implementar lógica de decisão baseada nos sinais ou previsões do modelo.
 */
public interface Strategy {

    /**
     * Executa a estratégia e retorna o lucro/prejuízo simulado.
     *
     * @param data      lista de preços históricos
     * @param model     modelo de IA a ser utilizado
     * @return resultado percentual ou financeiro
     */
    double execute(List<Double> data, BaseModel model);

    /**
     * Nome amigável da estratégia (para ranking e logs)
     */
    String getName();
}
