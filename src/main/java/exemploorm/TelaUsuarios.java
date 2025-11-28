package br.edu.ifrs.veranopolis.exemploorm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaUsuarios extends JPanel {
    private LocadoraService service;
    private JTable tableUsuarios;
    private DefaultTableModel tableModel;
    private JTextField txtNome, txtEmail, txtTelefone;

    public TelaUsuarios(LocadoraService service) {
        this.service = service;
        initializeUI();
        carregarUsuarios();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Painel de formulário
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelForm.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        panelForm.add(txtNome);

        panelForm.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelForm.add(txtEmail);

        panelForm.add(new JLabel("Telefone:"));
        txtTelefone = new JTextField();
        panelForm.add(txtTelefone);

        JButton btnSalvar = new JButton("Salvar Usuário");
        btnSalvar.addActionListener(e -> salvarUsuario());
        panelForm.add(btnSalvar);

        add(panelForm, BorderLayout.NORTH);

        // Tabela de usuários
        String[] colunas = {"ID", "Nome", "Email", "Telefone"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableUsuarios = new JTable(tableModel);
        tableUsuarios.setAutoCreateRowSorter(true);
        JScrollPane scrollPane = new JScrollPane(tableUsuarios);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void salvarUsuario() {
        try {
            String nome = txtNome.getText().trim();
            String email = txtEmail.getText().trim();
            String telefone = txtTelefone.getText().trim();

            if (nome.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome e Email são obrigatórios!");
                return;
            }

            Usuario usuario = new Usuario(nome, email, telefone);
            service.salvarUsuario(usuario);

            limparFormulario();
            carregarUsuarios();

            JOptionPane.showMessageDialog(this, "Usuário salvo com sucesso!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar usuário: " + e.getMessage());
        }
    }

    private void limparFormulario() {
        txtNome.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
    }

    private void carregarUsuarios() {
        tableModel.setRowCount(0);
        List<Usuario> usuarios = service.listarUsuarios();

        for (Usuario usuario : usuarios) {
            tableModel.addRow(new Object[]{
                    usuario.getId(),
                    usuario.getNome(),
                    usuario.getEmail(),
                    usuario.getTelefone()
            });
        }
    }
}