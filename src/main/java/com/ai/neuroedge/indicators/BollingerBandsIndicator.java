package com.ai.neuroedge.indicators;

import java.util.List;

/**
 * Calcula Bandas de Bollinger.
 */
public class BollingerBandsIndicator implements TechnicalIndicator {

    private final int period;
    private final double multiplier;

    public BollingerBandsIndicator(int period, double multiplier) {
        this.period = period;
        this.multiplier = multiplier;
    }

    @Override
    public String getName() {
        return "BollingerBands(" + period + ")";
    }

    @Override
    public double[] calculate(List<Double> prices) {
        double[] upper = new double[prices.size()];
        double[] lower = new double[prices.size()];

        for (int i = period - 1; i < prices.size(); i++) {
            double sum = 0;
            for (int j = i - period + 1; j <= i; j++)
                sum += prices.get(j);
            double mean = sum / period;

            double variance = 0;
            for (int j = i - period + 1; j <= i; j++)
                variance += Math.pow(prices.get(j) - mean, 2);
            double stddev = Math.sqrt(variance / period);

            upper[i] = mean + (multiplier * stddev);
            lower[i] = mean - (multiplier * stddev);
        }

        return new double[]{upper[upper.length - 1], lower[lower.length - 1]};
    }
}
