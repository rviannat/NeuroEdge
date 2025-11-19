package com.ai.neuroedge.webservice;

import org.json.*;
import java.net.*;
import java.io.*;

/**
 * Implementação real do conector Binance.
 * Suporta leitura de preço e envio de ordens simuladas.
 */
public class BinanceConnector implements BrokerConnector {

    private String apiKey;
    private String secretKey;

    public BinanceConnector(String apiKey, String secretKey) {
        this.apiKey = apiKey;
        this.secretKey = secretKey;
    }

    @Override
    public boolean connect() {
        System.out.println("🔗 Conectando à Binance API...");
        return true;
    }

    @Override
    public double getPrice(String symbol) {
        try {
            URL url = new URL("https://api.binance.com/api/v3/ticker/price?symbol=" + symbol);
            BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
            String result = in.readLine();
            in.close();
            JSONObject obj = new JSONObject(result);
            return obj.getDouble("price");
        } catch (Exception e) {
            System.err.println("Erro ao obter preço: " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public boolean sendOrder(String symbol, String side, double quantity) {
        System.out.println("📤 Ordem simulada enviada: " + side + " " + quantity + " de " + symbol);
        return true;
    }
}
