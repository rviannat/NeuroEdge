//package com.ai.neuroedge.models;
//
//import ml.dmlc.xgboost4j.java.*;
//import ml.dmlc.xgboost4j.java.XGBoostError;
//
//import java.util.*;
//
///**
// * Modelo rápido baseado em XGBoost para múltiplos ativos.
// */
//public class XGBoostModel extends BaseModel {
//
//    private Booster booster;
//
//    public XGBoostModel() {
//        super("XGBoostModel");
//    }
//
//    @Override
//    public void build(int inputSize, int outputSize) {
//        Map<String, Object> params = new HashMap<>();
//        params.put("eta", 0.1);
//        params.put("max_depth", 5);
//        params.put("objective", "reg:squarederror");
//        params.put("eval_metric", "rmse");
//    }
//
//    @Override
//    public void train(Object trainData) {
//        try {
//            DMatrix train = (DMatrix) trainData;
//            booster = XGBoost.train(train, Collections.singletonMap("eta", 0.1f), 50, new HashMap<>(), null, null);
//        } catch (XGBoostError e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public List<Double> predict(Object testData) {
//        try {
//            DMatrix test = (DMatrix) testData;
//            float[][] preds = booster.predict(test);
//            List<Double> results = new ArrayList<>();
//            for (float[] row : preds) results.add((double) row[0]);
//            return results;
//        } catch (XGBoostError e) {
//            e.printStackTrace();
//            return Collections.emptyList();
//        }
//    }
//}
