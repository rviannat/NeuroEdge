package com.ai.neuroedge.strategies;

import com.ai.neuroedge.models.BaseModel;
import java.util.List;

/**
 * Estratégia de reversão à média.
 * Compra quando o preço cai abaixo da média móvel e vende quando sobe demais.
 */
public class MeanReversionStrategy implements Strategy {

    private final String name = "Mean Reversion Strategy";

    @Override
    public double execute(List<Double> data, BaseModel model) {
        if (data == null || data.size() < 5) return 0.0;

        double pnl = 0.0;
        double sum = 0.0;
        for (int i = 0; i < data.size(); i++) {
            sum += data.get(i);
            if (i >= 4) {
                double avg = sum / 5.0;
                double curr = data.get(i);
                if (curr < avg * 0.98) pnl += (avg - curr); // compra
                else if (curr > avg * 1.02) pnl -= (curr - avg); // venda
                sum -= data.get(i - 4);
            }
        }
        return pnl / data.size();
    }

    @Override
    public String getName() {
        return name;
    }
}
