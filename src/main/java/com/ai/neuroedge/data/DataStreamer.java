package com.ai.neuroedge.data;

import java.net.*;
import java.io.*;
import org.json.*;

/**
 * Coleta dados de APIs em tempo real (ex: Binance, AlphaVantage).
 */
public class DataStreamer {

    private String apiKey;

    public DataStreamer(String apiKey) {
        this.apiKey = apiKey;
    }

    public JSONObject fetchLiveData(String symbol) {
        try {
            String url = "https://api.binance.com/api/v3/ticker/24hr?symbol=" + symbol;
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "NeuroEdgeBot/3.0");
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);
            reader.close();
            return new JSONObject(sb.toString());
        } catch (Exception e) {
            System.err.println("❌ Erro ao obter dados online: " + e.getMessage());
            return new JSONObject();
        }
    }
}
