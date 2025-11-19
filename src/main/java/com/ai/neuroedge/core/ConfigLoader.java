package com.ai.neuroedge.core;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Carrega as configurações globais do sistema a partir de config.properties.
 */
public class ConfigLoader {
    private static Properties props = new Properties();

    public void load(String path) {
        try (FileInputStream fis = new FileInputStream(path)) {
            props.load(fis);
            System.out.println("Configurações carregadas com sucesso.");
        } catch (IOException e) {
            System.err.println("Erro ao carregar arquivo de configuração: " + e.getMessage());
        }
    }

    public static String get(String key) {
        return props.getProperty(key, "");
    }

    public static int getInt(String key, int defaultValue) {
        try {
            return Integer.parseInt(props.getProperty(key));
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = props.getProperty(key);
        if (value == null) return defaultValue;
        return value.equalsIgnoreCase("true") || value.equalsIgnoreCase("yes");
    }
}
