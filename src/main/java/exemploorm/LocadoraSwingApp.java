package br.edu.ifrs.veranopolis.exemploorm;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;

public class LocadoraSwingApp {
    public static void main(String[] args) {
        // Configura o tema FlatLaf
        try {
            FlatLightLaf.setup();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Inicia a aplicação Swing
        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}