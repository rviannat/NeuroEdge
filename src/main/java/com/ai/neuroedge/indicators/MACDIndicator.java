package com.ai.neuroedge.indicators;

import java.util.List;

/**
 * Calcula o MACD (Moving Average Convergence Divergence).
 */
public class MACDIndicator implements TechnicalIndicator {

    private final int shortPeriod;
    private final int longPeriod;

    public MACDIndicator(int shortPeriod, int longPeriod) {
        this.shortPeriod = shortPeriod;
        this.longPeriod = longPeriod;
    }

    @Override
    public String getName() {
        return "MACD(" + shortPeriod + "," + longPeriod + ")";
    }

    @Override
    public double[] calculate(List<Double> prices) {
        EMAIndicator shortEma = new EMAIndicator(shortPeriod);
        EMAIndicator longEma = new EMAIndicator(longPeriod);
        double[] shortValues = shortEma.calculate(prices);
        double[] longValues = longEma.calculate(prices);

        double[] macd = new double[prices.size()];
        for (int i = 0; i < prices.size(); i++)
            macd[i] = shortValues[i] - longValues[i];
        return macd;
    }
}
