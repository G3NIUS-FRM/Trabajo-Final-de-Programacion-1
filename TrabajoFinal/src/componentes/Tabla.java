package componentes;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class Tabla extends JTable {

  public Tabla(DefaultTableModel modelo) {
    super(modelo);
    setFont(Tema.NORMAL);
    setRowHeight(34);
    setShowVerticalLines(false);
    setGridColor(Tema.BORDE);
    setSelectionBackground(Tema.AZUL_CLARO);
    setSelectionForeground(Tema.PIZARRA);
    setIntercellSpacing(new Dimension(0, 1));
    setFillsViewportHeight(true);

    JTableHeader encabezado = getTableHeader();
    encabezado.setReorderingAllowed(false);
    encabezado.setPreferredSize(new Dimension(10, 40));
    encabezado.setDefaultRenderer(new EncabezadoAzul());

    setDefaultRenderer(Object.class, new FilasAlternas());
  }

  private static class EncabezadoAzul extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado,
        boolean tieneFoco, int fila, int columna) {
      super.getTableCellRendererComponent(tabla, valor, seleccionado, tieneFoco, fila, columna);
      setFont(Tema.NEGRITA);
      setForeground(Tema.BLANCO);
      setBackground(Tema.AZUL);
      setHorizontalAlignment(SwingConstants.CENTER);
      setBorder(BorderFactory.createCompoundBorder(
          BorderFactory.createMatteBorder(0, 0, 1, 1, Tema.AZUL_OSCURO),
          BorderFactory.createEmptyBorder(0, 10, 0, 10)));
      return this;
    }
  }

  private static class FilasAlternas extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado,
        boolean tieneFoco, int fila, int columna) {
      Component componente = super.getTableCellRendererComponent(tabla, valor, seleccionado, tieneFoco, fila, columna);
      componente.setFont(Tema.NORMAL);
      componente.setForeground(Tema.PIZARRA);
      if (!seleccionado) {
        componente.setBackground(fila % 2 == 0 ? Tema.BLANCO : Tema.AZUL_SUAVE);
      }
      setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
      return componente;
    }
  }
}
