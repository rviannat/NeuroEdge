package com.ai.neuroedge.core;

import com.ai.neuroedge.webservice.LiveAPIClient;
import com.ai.neuroedge.data.CSVLoader;

import java.util.List;

/**
 * Responsável por buscar dados de mercado, localmente (CSV)
 * ou via APIs (modo online).
 */
public class DataFetcher {

    public List<double[]> fetch(String symbol) {
        boolean online = ConfigLoader.getBoolean("data.online", false);
        String path = ConfigLoader.get("data.path");

        if (online) {
            System.out.println("📡 Obtendo dados online para " + symbol);
            return new LiveAPIClient().getHistoricalData(symbol);
        } else {
            System.out.println("📁 Carregando dados locais de: " + path);
            return new CSVLoader().load(path);
        }
    }
}
