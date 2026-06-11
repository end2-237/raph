package com.stylix;

import com.stylix.ui.LoginFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Look & Feel système pour meilleure intégration
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });
    }
}
