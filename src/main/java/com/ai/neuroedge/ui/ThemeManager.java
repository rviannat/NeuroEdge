package com.ai.neuroedge.ui;

import javax.swing.*;

/**
 * Gerencia estilos visuais e temas da interface gráfica.
 */
public class ThemeManager {

    public static void applyDarkTheme() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            UIManager.put("control", new java.awt.Color(40, 40, 40));
            UIManager.put("text", new java.awt.Color(220, 220, 220));
            UIManager.put("nimbusBase", new java.awt.Color(60, 60, 60));
            UIManager.put("nimbusBlueGrey", new java.awt.Color(50, 50, 50));
        } catch (Exception e) {
            System.err.println("⚠️ Falha ao aplicar tema escuro: " + e.getMessage());
        }
    }
}
