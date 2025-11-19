package com.ai.neuroedge.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Exibe o status e logs da aplicação em tempo real no painel.
 */
public class StatusPanel extends JPanel {

    private final JTextArea logArea = new JTextArea(15, 60);

    public StatusPanel() {
        setLayout(new BorderLayout());
        logArea.setEditable(false);
        add(new JScrollPane(logArea), BorderLayout.CENTER);
    }

    public void appendLog(String message) {
        SwingUtilities.invokeLater(() -> logArea.append(message + "\n"));
    }
}
