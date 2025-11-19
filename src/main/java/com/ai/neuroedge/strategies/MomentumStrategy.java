package com.ai.neuroedge.strategies;

import com.ai.neuroedge.models.BaseModel;
import java.util.List;

/**
 * Estratégia de momentum — segue a direção da tendência atual.
 * Compra quando o preço sobe acima da média e vende quando cai.
 */
public class MomentumStrategy implements Strategy {

    private final String name = "Momentum Strategy";

    @Override
    public double execute(List<Double> data, BaseModel model) {
        if (data == null || data.size() < 3) return 0.0;

        double pnl = 0.0;
        for (int i = 2; i < data.size(); i++) {
            double prev = data.get(i - 1);
            double curr = data.get(i);
            if (curr > prev) pnl += (curr - prev); // compra
            else pnl -= (prev - curr); // vende
        }
        return pnl / data.size();
    }

    @Override
    public String getName() {
        return name;
    }
}
