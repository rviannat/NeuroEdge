package com.ai.neuroedge.webservice;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Envia sinais e alertas automáticos para canais externos (Telegram, Discord, etc).
 */
public class WebhookDispatcher {

    public void sendAlert(String webhookUrl, String message) {
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(webhookUrl).openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            String payload = "{\"content\":\"" + message + "\"}";
            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes());
            }
            conn.getInputStream().close();
            System.out.println("✅ Alerta enviado: " + message);
        } catch (Exception e) {
            System.err.println("❌ Erro ao enviar webhook: " + e.getMessage());
        }
    }
}
