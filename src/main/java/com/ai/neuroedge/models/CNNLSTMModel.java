package com.ai.neuroedge.models;

import org.deeplearning4j.nn.conf.ConvolutionMode;
import org.deeplearning4j.nn.conf.NeuralNetConfiguration;
import org.deeplearning4j.nn.conf.MultiLayerConfiguration;
import org.deeplearning4j.nn.conf.layers.*;
import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.nd4j.linalg.activations.Activation;
import org.nd4j.linalg.dataset.api.iterator.DataSetIterator;
import org.nd4j.linalg.learning.config.Adam;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo híbrido CNN + LSTM — detecta padrões espaciais e temporais.
 */
public class CNNLSTMModel extends BaseModel {

    public CNNLSTMModel() {
        super("CNNLSTMModel");
    }

    @Override
    public void build(int inputSize, int outputSize) {
        MultiLayerConfiguration conf = new NeuralNetConfiguration.Builder()
                .updater(new Adam(0.0005))
                .list()
                .layer(new Convolution1DLayer.Builder()
                        .kernelSize(3)
                        .stride(1)
                        .nIn(inputSize)
                        .nOut(64)
                        .activation(Activation.RELU)
                        .convolutionMode(ConvolutionMode.Same)
                        .build())
                .layer(new LSTM.Builder()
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
