package br.edu.ifrs.veranopolis.exemploorm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaVeiculos extends JPanel {
    private LocadoraService service;
    private JTable tableVeiculos;
    private DefaultTableModel tableModel;
    private JTextField txtPlaca, txtMarca, txtModelo, txtAno, txtCor;

    public TelaVeiculos(LocadoraService service) {
        this.service = service;
        initializeUI();
        carregarVeiculos();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Painel de formulário
        JPanel panelForm = new JPanel(new GridLayout(6, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelForm.add(new JLabel("Placa:"));
        txtPlaca = new JTextField();
        panelForm.add(txtPlaca);

        panelForm.add(new JLabel("Marca:"));
        txtMarca = new JTextField();
        panelForm.add(txtMarca);

        panelForm.add(new JLabel("Modelo:"));
        txtModelo = new JTextField();
        panelForm.add(txtModelo);

        panelForm.add(new JLabel("Ano:"));
        txtAno = new JTextField();
        panelForm.add(txtAno);

        panelForm.add(new JLabel("Cor:"));
        txtCor = new JTextField();
        panelForm.add(txtCor);

        JButton btnSalvar = new JButton("Salvar Veículo");
        btnSalvar.addActionListener(e -> salvarVeiculo());
        panelForm.add(btnSalvar);

        add(panelForm, BorderLayout.NORTH);

        // Tabela de veículos
        String[] colunas = {"ID", "Placa", "Marca", "Modelo", "Ano", "Cor"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableVeiculos = new JTable(tableModel);
        tableVeiculos.setAutoCreateRowSorter(true);
        JScrollPane scrollPane = new JScrollPane(tableVeiculos);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void salvarVeiculo() {
        try {
            String placa = txtPlaca.getText().trim();
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            String anoStr = txtAno.getText().trim();
            String cor = txtCor.getText().trim();

            if (placa.isEmpty() || marca.isEmpty() || modelo.isEmpty() || anoStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Placa, Marca, Modelo e Ano são obrigatórios!");
                return;
            }

            int ano;
            try {
                ano = Integer.parseInt(anoStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Ano deve ser um número válido!");
                return;
            }

            Veiculo veiculo = new Veiculo(placa, marca, modelo, ano, cor);
            service.salvarVeiculo(veiculo);

            limparFormulario();
            carregarVeiculos();

            JOptionPane.showMessageDialog(this, "Veículo salvo com sucesso!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar veículo: " + e.getMessage());
        }
    }

    private void limparFormulario() {
        txtPlaca.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtAno.setText("");
        txtCor.setText("");
    }

    private void carregarVeiculos() {
        tableModel.setRowCount(0);
        List<Veiculo> veiculos = service.listarVeiculos();

        for (Veiculo veiculo : veiculos) {
            tableModel.addRow(new Object[]{
                    veiculo.getId(),
                    veiculo.getPlaca(),
                    veiculo.getMarca(),
                    veiculo.getModelo(),
                    veiculo.getAno(),
                    veiculo.getCor()
            });
        }
    }
}