package com.ai.neuroedge.webservice;

import java.util.Properties;
import java.io.FileInputStream;

/**
 * Gerencia autenticação via config.properties (chaves API).
 */
public class AuthManager {

    private Properties props;

    public AuthManager(String configPath) {
        props = new Properties();
        try (FileInputStream fis = new FileInputStream(configPath)) {
            props.load(fis);
        } catch (Exception e) {
            System.err.println("❌ Falha ao carregar credenciais: " + e.getMessage());
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }
}
