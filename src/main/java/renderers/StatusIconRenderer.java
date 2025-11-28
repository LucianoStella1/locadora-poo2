package br.edu.ifrs.veranopolis.exemploorm;

import java.awt.Component;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;


public class StatusIconRenderer extends DefaultTableCellRenderer {

    private final Icon disponivelIcon;
    private final Icon alugadoIcon;
    private final Icon manutencaoIcon;

    public StatusIconRenderer() {
        disponivelIcon = new ImageIcon(getClass().getResource("/icons/check.png"));
        alugadoIcon = new ImageIcon(getClass().getResource("/icons/cancel.png"));
        manutencaoIcon = new ImageIcon(getClass().getResource("/icons/tools.png"));
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        String status = value.toString().toLowerCase();

        if (status.contains("disponível")) {
            setIcon(disponivelIcon);
        } else if (status.contains("alugado")) {
            setIcon(alugadoIcon);
        } else if (status.contains("manutenção")) {
            setIcon(manutencaoIcon);
        } else {
            setIcon(null);
        }

        setText(""); // remove texto, deixa só o ícone

        return this;
    }
}
