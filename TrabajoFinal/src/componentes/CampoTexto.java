package componentes;

import javax.swing.*;
import java.awt.*;


public class CampoTexto extends JTextField {
  public CampoTexto(int ancho, int alto) {
    setFont(new Font("Segoe UI", Font.PLAIN, 14));
    setForeground(Tema.PIZARRA);
    setCaretColor(Tema.AZUL);
    setPreferredSize(new Dimension(ancho, alto));
    setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(Tema.BORDE, 1, true),
        BorderFactory.createEmptyBorder(6, 10, 6, 10)));
  }
}
