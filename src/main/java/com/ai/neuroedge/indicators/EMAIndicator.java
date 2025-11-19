package com.ai.neuroedge.indicators;

import java.util.List;

/**
 * Calcula a Média Móvel Exponencial (EMA).
 */
public class EMAIndicator implements TechnicalIndicator {

    private final int period;

    public EMAIndicator(int period) {
        this.period = period;
    }

    @Override
    public String getName() {
        return "EMA(" + period + ")";
    }

    @Override
    public double[] calculate(List<Double> prices) {
        double[] ema = new double[prices.size()];
        double multiplier = 2.0 / (period + 1);
        ema[0] = prices.get(0);
        for (int i = 1; i < prices.size(); i++) {
            ema[i] = ((prices.get(i) - ema[i - 1]) * multiplier) + ema[i - 1];
        }
        return ema;
    }
}
