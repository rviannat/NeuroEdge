package com.ai.neuroedge.indicators;

import java.util.List;

/**
 * Calcula a Média Móvel Simples (SMA).
 */
public class SMAIndicator implements TechnicalIndicator {

    private final int period;

    public SMAIndicator(int period) {
        this.period = period;
    }

    @Override
    public String getName() {
        return "SMA(" + period + ")";
    }

    @Override
    public double[] calculate(List<Double> prices) {
        double[] sma = new double[prices.size()];
        for (int i = period - 1; i < prices.size(); i++) {
            double sum = 0;
            for (int j = i - period + 1; j <= i; j++)
                sum += prices.get(j);
            sma[i] = sum / period;
        }
        return sma;
    }
}
