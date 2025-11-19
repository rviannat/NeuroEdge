package com.ai.neuroedge.webservice;

/**
 * Interface genérica para conectores de corretoras.
 * Implementações específicas (Binance, MT5, etc) herdam dela.
 */
public interface BrokerConnector {
    boolean connect();
    double getPrice(String symbol);
    boolean sendOrder(String symbol, String side, double quantity);
}