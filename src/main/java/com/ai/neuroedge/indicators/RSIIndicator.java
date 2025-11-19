package com.ai.neuroedge.indicators;

import java.util.List;

/**
 * Calcula o Índice de Força Relativa (RSI).
 */
public class RSIIndicator implements TechnicalIndicator {

    private final int period;

    public RSIIndicator(int period) {
        this.period = period;
    }

    @Override
    public String getName() {
        return "RSI(" + period + ")";
    }

    @Override
    public double[] calculate(List<Double> prices) {
        double[] rsi = new double[prices.size()];
        double gain = 0, loss = 0;

        for (int i = 1; i < period; i++) {
            double diff = prices.get(i) - prices.get(i - 1);
            if (diff >= 0) gain += diff;
            else loss -= diff;
        }

        gain /= period;
        loss /= period;
        double rs = gain / (loss == 0 ? 1 : loss);
        rsi[period] = 100 - (100 / (1 + rs));

        for (int i = period + 1; i < prices.size(); i++) {
            double diff = prices.get(i) - prices.get(i - 1);
            if (diff >= 0) {
                gain = (gain * (period - 1) + diff) / period;
                loss = (loss * (period - 1)) / period;
            } else {
                gain = (gain * (period - 1)) / period;
                loss = (loss * (period - 1) - diff) / period;
            }
            rs = gain / (loss == 0 ? 1 : loss);
            rsi[i] = 100 - (100 / (1 + rs));
        }

        return rsi;
    }
}
