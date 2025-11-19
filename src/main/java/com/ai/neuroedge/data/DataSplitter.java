package com.ai.neuroedge.data;

import java.util.*;

/**
 * Divide o dataset em treino, validação e teste.
 */
public class DataSplitter {

    public Map<String, List<Map<String, Double>>> split(List<Map<String, Double>> data, double trainRatio, double valRatio) {
        int total = data.size();
        int trainSize = (int) (total * trainRatio);
        int valSize = (int) (total * valRatio);
        Map<String, List<Map<String, Double>>> split = new HashMap<>();
        split.put("train", data.subList(0, trainSize));
        split.put("validation", data.subList(trainSize, trainSize + valSize));
        split.put("test", data.subList(trainSize + valSize, total));
        return split;
    }
}
