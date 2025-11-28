package br.edu.ifrs.veranopolis.exemploorm;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    private JTabbedPane tabbedPane;
    private LocadoraService service;

    public TelaPrincipal() {
        this.service = new LocadoraService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Sistema Locadora de Veículos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Cria as abas
        tabbedPane = new JTabbedPane();

        // Adiciona as telas como abas
        tabbedPane.addTab("Usuários", new TelaUsuarios(service));
        tabbedPane.addTab("Veículos", new TelaVeiculos(service));
        tabbedPane.addTab("Aluguéis", new TelaAlugueis(service));

        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Configura o tema FlatLaf
        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}