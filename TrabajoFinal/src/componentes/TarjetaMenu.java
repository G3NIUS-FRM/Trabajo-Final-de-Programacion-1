package componentes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TarjetaMenu extends JPanel {

  private final JLabel etiqueta;
  private boolean activo;

  public TarjetaMenu(String texto, Icon icono, Runnable accion) {
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    setOpaque(false);
    setAlignmentX(Component.CENTER_ALIGNMENT);
    setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(Tema.BORDE, 1, true),
        BorderFactory.createEmptyBorder(22, 18, 22, 18)));

    JLabel lblIcono = new JLabel(icono);
    lblIcono.setAlignmentX(Component.CENTER_ALIGNMENT);
    lblIcono.setPreferredSize(new Dimension(110, 110));

    etiqueta = new JLabel(texto);
    etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 17));
    etiqueta.setForeground(Tema.PIZARRA);
    etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);

    add(lblIcono);
    add(Box.createVerticalStrut(12));
    add(etiqueta);

    setPreferredSize(new Dimension(210, 185));
    setMaximumSize(new Dimension(210, 185));

    addMouseListener(new MouseAdapter() {
      @Override
      public void mousePressed(MouseEvent e) {
        activo = true;
        repaint();
      }

      @Override
      public void mouseReleased(MouseEvent e) {
        activo = false;
        repaint();
        accion.run();
      }

      @Override
      public void mouseEntered(MouseEvent e) {
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Tema.AZUL, 2, true),
            BorderFactory.createEmptyBorder(21, 17, 21, 17)));
        etiqueta.setForeground(Tema.AZUL);
      }

      @Override
      public void mouseExited(MouseEvent e) {
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Tema.BORDE, 1, true),
            BorderFactory.createEmptyBorder(22, 18, 22, 18)));
        etiqueta.setForeground(Tema.PIZARRA);
      }
    });
  }

  @Override
  protected void paintComponent(Graphics g) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    g2.setColor(activo ? Tema.AZUL_SUAVE : Tema.BLANCO);
    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
    g2.dispose();
    super.paintComponent(g);
  }
}
