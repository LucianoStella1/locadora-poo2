package br.edu.ifrs.veranopolis.exemploorm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class TelaAlugueis extends JPanel {
    private LocadoraService service;
    private JTable tableAlugueis;
    private DefaultTableModel tableModel;
    private JComboBox<Usuario> comboUsuario;
    private JComboBox<Veiculo> comboVeiculo;
    private JTextField txtQuilometragemInicial;

    public TelaAlugueis(LocadoraService service) {
        this.service = service;
        initializeUI();
        carregarAlugueis();
        carregarCombos();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Painel de formulário
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelForm.add(new JLabel("Usuário:"));
        comboUsuario = new JComboBox<>();
        panelForm.add(comboUsuario);

        panelForm.add(new JLabel("Veículo:"));
        comboVeiculo = new JComboBox<>();
        panelForm.add(comboVeiculo);

        panelForm.add(new JLabel("Quilometragem Inicial:"));
        txtQuilometragemInicial = new JTextField();
        panelForm.add(txtQuilometragemInicial);

        JButton btnSalvar = new JButton("Abrir Aluguel");
        btnSalvar.addActionListener(e -> salvarAluguel());
        panelForm.add(btnSalvar);

        add(panelForm, BorderLayout.NORTH);

        // Tabela de aluguéis
        String[] colunas = {"ID", "Usuário", "Veículo", "Data Início", "Data Fim", "Status", "KM Inicial", "KM Final"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableAlugueis = new JTable(tableModel);
        tableAlugueis.setAutoCreateRowSorter(true);
        JScrollPane scrollPane = new JScrollPane(tableAlugueis);

        add(scrollPane, BorderLayout.CENTER);

        // Botão para fechar aluguel
        JButton btnFecharAluguel = new JButton("Fechar Aluguel Selecionado");
        btnFecharAluguel.addActionListener(e -> fecharAluguel());
        add(btnFecharAluguel, BorderLayout.SOUTH);
    }

    private void carregarCombos() {
        // Carrega usuários
        comboUsuario.removeAllItems();
        List<Usuario> usuarios = service.listarUsuarios();
        for (Usuario usuario : usuarios) {
            comboUsuario.addItem(usuario);
        }

        // Carrega veículos disponíveis
        comboVeiculo.removeAllItems();
        List<Veiculo> veiculos = service.listarVeiculosDisponiveis();
        for (Veiculo veiculo : veiculos) {
            comboVeiculo.addItem(veiculo);
        }
    }

    private void salvarAluguel() {
        try {
            Usuario usuario = (Usuario) comboUsuario.getSelectedItem();
            Veiculo veiculo = (Veiculo) comboVeiculo.getSelectedItem();
            String kmStr = txtQuilometragemInicial.getText().trim();

            if (usuario == null || veiculo == null || kmStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos os campos são obrigatórios!");
                return;
            }

            int quilometragemInicial;
            try {
                quilometragemInicial = Integer.parseInt(kmStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Quilometragem deve ser um número válido!");
                return;
            }

            Aluguel aluguel = new Aluguel(
                    LocalDate.now(),
                    null,
                    "ABERTO",
                    quilometragemInicial,
                    null
            );
            aluguel.setUsuario(usuario);
            aluguel.setVeiculo(veiculo);

            service.salvarAluguel(aluguel);

            limparFormulario();
            carregarAlugueis();
            carregarCombos(); // Atualiza veículos disponíveis

            JOptionPane.showMessageDialog(this, "Aluguel aberto com sucesso!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao abrir aluguel: " + e.getMessage());
        }
    }

    private void fecharAluguel() {
        int selectedRow = tableAlugueis.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um aluguel para fechar!");
            return;
        }

        try {
            Long aluguelId = (Long) tableModel.getValueAt(selectedRow, 0);
            String kmFinalStr = JOptionPane.showInputDialog(this, "Informe a quilometragem final:");

            if (kmFinalStr == null || kmFinalStr.trim().isEmpty()) {
                return;
            }

            int quilometragemFinal = Integer.parseInt(kmFinalStr.trim());
            service.fecharAluguel(aluguelId, quilometragemFinal);

            carregarAlugueis();
            carregarCombos();

            JOptionPane.showMessageDialog(this, "Aluguel fechado com sucesso!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quilometragem final deve ser um número válido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao fechar aluguel: " + e.getMessage());
        }
    }

    private void limparFormulario() {
        txtQuilometragemInicial.setText("");
    }

    private void carregarAlugueis() {
        tableModel.setRowCount(0);
        List<Aluguel> alugueis = service.listarAlugueis();

        for (Aluguel aluguel : alugueis) {
            tableModel.addRow(new Object[]{
                    aluguel.getId(),
                    aluguel.getUsuario().getNome(),
                    aluguel.getVeiculo().getModelo() + " - " + aluguel.getVeiculo().getPlaca(),
                    aluguel.getDataInicio(),
                    aluguel.getDataFim(),
                    aluguel.getStatus(),
                    aluguel.getQuilometragemInicial(),
                    aluguel.getQuilometragemFinal()
            });
        }
    }
}