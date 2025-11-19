package com.ai.neuroedge.webservice;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import java.net.URI;

/**
 * Cliente WebSocket para receber dados de mercado em tempo real.
 */
public class WebSocketStreamer extends WebSocketClient {

    public WebSocketStreamer(URI serverUri) {
        super(serverUri);
    }

    @Override
    public void onOpen(ServerHandshake handshakedata) {
        System.out.println("📡 Conectado ao stream: " + getURI());
    }

    @Override
    public void onMessage(String message) {
        System.out.println("📈 Atualização: " + message);
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        System.out.println("🔌 Stream encerrado: " + reason);
    }

    @Override
    public void onError(Exception ex) {
        System.err.println("❌ Erro no WebSocket: " + ex.getMessage());
    }
}
