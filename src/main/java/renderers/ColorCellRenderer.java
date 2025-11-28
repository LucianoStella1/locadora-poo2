package br.edu.ifrs.veranopolis.exemploorm;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Renderiza cor na tabela de acordo com o status do veículo.
 * Exemplo:
 * - Disponível = Verde
 * - Alugado    = Vermelho
 * - Manutenção = Amarelo
 */
public class ColorCellRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (!isSelected) {
            String status = value.toString().toLowerCase();

            if (status.contains("disponível")) {
                c.setBackground(new Color(144, 238, 144)); // VERDE CLARO
            } else if (status.contains("alugado")) {
                c.setBackground(new Color(255, 160, 122)); // VERMELHO CLARO
            } else if (status.contains("manutenção")) {
                c.setBackground(new Color(255, 255, 102)); // AMARELO
            } else {
                c.setBackground(Color.WHITE);
            }
        }

        return c;
    }
}
