package componentes;

import javax.swing.*;
import java.awt.*;

public class CampoPassword extends JPasswordField {
  public CampoPassword(int ancho, int alto) {
    setFont(new Font("Segoe UI", Font.PLAIN, 14));
    setForeground(Tema.PIZARRA);
    setCaretColor(Tema.AZUL);
    setEchoChar('●');
    setPreferredSize(new Dimension(ancho, alto));
    setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(Tema.BORDE, 1, true),
        BorderFactory.createEmptyBorder(6, 10, 6, 10)));
  }
}
