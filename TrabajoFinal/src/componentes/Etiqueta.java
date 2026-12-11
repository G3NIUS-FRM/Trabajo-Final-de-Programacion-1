package componentes;

import java.awt.*;
import javax.swing.*;

public class Etiqueta extends JLabel {

  public Etiqueta(String text) {
    this(text, 14, Font.PLAIN, Tema.PIZARRA);
  }

  public Etiqueta(String text, int tamano, int estilo) {
    this(text, tamano, estilo, Tema.PIZARRA);
  }

  public Etiqueta(String text, int tamano, int estilo, Color color) {
    super(text);
    setFont(new Font("Segoe UI", estilo, tamano));
    setForeground(color);
  }

  public static Etiqueta titulo(String text) {
    Etiqueta lbl = new Etiqueta(text, 24, Font.BOLD, Tema.PIZARRA);
    lbl.setHorizontalAlignment(SwingConstants.CENTER);
    return lbl;
  }

  public static Etiqueta subtitulo(String text) {
    Etiqueta lbl = new Etiqueta(text, 13, Font.PLAIN, Tema.GRIS);
    lbl.setHorizontalAlignment(SwingConstants.CENTER);
    return lbl;
  }

  public static Etiqueta campo(String text) {
    Etiqueta lbl = new Etiqueta(text, 13, Font.BOLD, Tema.GRIS);
    lbl.setHorizontalAlignment(SwingConstants.LEFT);
    return lbl;
  }

  public static Etiqueta error(String text) {
    Etiqueta lbl = new Etiqueta(text, 12, Font.PLAIN, Tema.ROJO);
    lbl.setHorizontalAlignment(SwingConstants.CENTER);
    return lbl;
  }

  public void setMargen(int top, int left, int bottom, int right) {
    setBorder(BorderFactory.createEmptyBorder(top, left, bottom, right));
  }
}
