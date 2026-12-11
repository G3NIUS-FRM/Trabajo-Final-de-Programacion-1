package componentes;

import javax.swing.*;
import java.awt.*;

public class Boton extends JButton {

  private final Color colorFondo;
  private final Color colorTexto;
  private final boolean conBorde;

  public Boton(String texto) {
    this(texto, Tema.AZUL, Tema.BLANCO);
  }

  public Boton(String texto, Color colorFondo, Color colorTexto) {
    this(texto, colorFondo, colorTexto, true);
  }

  public Boton(String texto, Color colorFondo, Color colorTexto, boolean conBorde) {
    super(texto);
    this.colorFondo = colorFondo;
    this.colorTexto = colorTexto;
    this.conBorde = conBorde;

    setFont(Tema.NEGRITA);
    setForeground(colorTexto);
    setFocusPainted(false);
    setBorderPainted(false);
    setContentAreaFilled(false);
    setOpaque(false);
    setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    setPreferredSize(new Dimension(150, 40));
  }

  public static Boton secundario(String texto) {
    return new Boton(texto, Tema.BLANCO, Tema.PIZARRA);
  }

  public static Boton peligro(String texto) {
    return new Boton(texto, Tema.ROJO, Tema.BLANCO);
  }

  public static Boton enlace(String texto) {
    Boton boton = new Boton(texto, Tema.BLANCO, Tema.AZUL, false);
    boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
    boton.setPreferredSize(new Dimension(120, 30));
    return boton;
  }

  @Override
  protected void paintComponent(Graphics g) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    Color fondo = isEnabled() ? colorFondo : new Color(203, 213, 225);
    if (getModel().isPressed()) {
      fondo = fondo.darker();
    } else if (getModel().isRollover() && isEnabled()) {
      fondo = fondo.darker();
    }
    g2.setColor(fondo);
    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);

    if (conBorde && colorFondo.equals(Tema.BLANCO)) {
      g2.setColor(Tema.BORDE);
      g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
    }

    g2.setColor(isEnabled() ? colorTexto : Tema.GRIS);
    FontMetrics fm = g2.getFontMetrics(getFont());
    int x = (getWidth() - fm.stringWidth(getText())) / 2;
    int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();

    Icon icono = getIcon();
    if (icono != null) {
      if (getText().isEmpty()) {
        icono.paintIcon(this, g2, (getWidth() - icono.getIconWidth()) / 2,
            (getHeight() - icono.getIconHeight()) / 2);
      } else {
        int xIcono = (getWidth() - fm.stringWidth(getText()) - icono.getIconWidth() - 10) / 2;
        icono.paintIcon(this, g2, xIcono, (getHeight() - icono.getIconHeight()) / 2);
        x = xIcono + icono.getIconWidth() + 10;
      }
    }
    g2.drawString(getText(), x, y);

    g2.dispose();
  }
}
