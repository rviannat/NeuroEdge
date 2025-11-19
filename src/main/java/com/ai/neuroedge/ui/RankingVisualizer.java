package com.ai.neuroedge.ui;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class RankingVisualizer {

    public void showRanking(Map<String, Double> scores) {
        UILogger.info("\n🏆 RANKING DE MODELOS/ESTRATÉGIAS");
        Map<String, Double> sorted = scores.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(10)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        int rank = 1;
        for (var entry : sorted.entrySet()) {
            System.out.printf("%2d. %-25s → %.2f%%\n", rank++, entry.getKey(), entry.getValue());
        }
    }
}
