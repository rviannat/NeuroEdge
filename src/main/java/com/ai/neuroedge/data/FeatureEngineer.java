package com.ai.neuroedge.data;

import java.util.*;

/**
 * Cria novas features derivadas de preços (indicadores técnicos e derivados).
 */
public class FeatureEngineer {

    public List<Map<String, Double>> addMovingAverages(List<Map<String, Double>> data, int window) {
        List<Map<String, Double>> enriched = new ArrayList<>(data);
        for (int i = window; i < data.size(); i++) {
            double avg = 0.0;
            for (int j = i - window; j < i; j++) {
                avg += data.get(j).get("close");
            }
            avg /= window;
            enriched.get(i).put("MA_" + window, avg);
        }
        return enriched;
    }

    public List<Map<String, Double>> addRSI(List<Map<String, Double>> data, int period) {
        double gain = 0, loss = 0;
        for (int i = 1; i < period; i++) {
            double diff = data.get(i).get("close") - data.get(i - 1).get("close");
            if (diff >= 0) gain += diff; else loss -= diff;
        }
        gain /= period; loss /= period;

        List<Map<String, Double>> result = new ArrayList<>(data);
        for (int i = period; i < data.size(); i++) {
            double diff = data.get(i).get("close") - data.get(i - 1).get("close");
            if (diff >= 0) gain = (gain * (period - 1) + diff) / period;
            else loss = (loss * (period - 1) - diff) / period;
            double rs = gain / (loss + 1e-8);
            result.get(i).put("RSI_" + period, 100 - (100 / (1 + rs)));
        }
        return result;
    }
}
