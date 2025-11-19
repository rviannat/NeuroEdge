package com.ai.neuroedge.models;

import org.deeplearning4j.nn.conf.MultiLayerConfiguration;
import org.deeplearning4j.nn.conf.NeuralNetConfiguration;
import org.deeplearning4j.nn.conf.layers.*;
import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.nd4j.linalg.activations.Activation;
import org.nd4j.linalg.dataset.api.iterator.DataSetIterator;
import org.nd4j.linalg.learning.config.Adam;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo LSTM clássico — usado para séries temporais.
 */
public class LSTMModel extends BaseModel {

    public LSTMModel() {
        super("LSTMModel");
    }

    @Override
    public void build(int inputSize, int outputSize) {
        MultiLayerConfiguration conf = new NeuralNetConfiguration.Builder()
                .updater(new Adam(0.001))
                .list()
                .layer(new LSTM.Builder()
                        .nIn(inputSize)
                        .nOut(128)
                        .activation(Activation.TANH)
                        .build())
                .layer(new RnnOutputLayer.Builder()
                        .nIn(128)
                        .nOut(outputSize)
                        .activation(Activation.IDENTITY)
                        .lossFunction(org.nd4j.linalg.lossfunctions.LossFunctions.LossFunction.MSE)
                        .build())
                .build();

        this.model = new MultiLayerNetwork(conf);
        ((MultiLayerNetwork) model).init();
    }

    @Override
    public void train(DataSetIterator trainData) {
        ((MultiLayerNetwork) model).fit(trainData);
    }

    @Override
    public List<Double> predict(DataSetIterator testData) {
        List<Double> preds = new ArrayList<>();
        while (testData.hasNext()) {
            preds.add(((MultiLayerNetwork) model)
                    .output(testData.next().getFeatures())
                    .meanNumber().doubleValue());
        }
        return preds;
    }
}
