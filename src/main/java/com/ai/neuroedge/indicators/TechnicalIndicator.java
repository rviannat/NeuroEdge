package com.ai.neuroedge.indicators;

import java.util.List;

/**
 * Interface base para todos os indicadores técnicos.
 */
public interface TechnicalIndicator {
    String getName();
    double[] calculate(List<Double> prices);
}
