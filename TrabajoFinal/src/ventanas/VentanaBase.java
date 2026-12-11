package ventanas;

import javax.swing.*;
import java.awt.*;
import componentes.Etiqueta;
import componentes.Tema;
import dao.ProductoDAO;
import dao.UsuarioDAO;
import fabrica.VentanasFactory;

//Utilizamos Herencia para ajustar la forma de pasar los parametros
public class VentanaBase extends JFrame {
  protected UsuarioDAO usuariosDAO = UsuarioDAO.getInstancia();
  protected ProductoDAO productosDAO = ProductoDAO.getInstancia();

  public VentanaBase(String titulo, int ancho, int alto, int operacionCierre) {
    setTitle(titulo);
    setSize(ancho, alto);
    setDefaultCloseOperation(operacionCierre);
    setLocationRelativeTo(null);
    getContentPane().setBackground(Tema.FONDO);
  }

  protected JPanel cabecera(String titulo, String subtitulo) {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBackground(Tema.FONDO);
    panel.setBorder(BorderFactory.createEmptyBorder(24, 28, 16, 28));

    Etiqueta lblTitulo = new Etiqueta(titulo, 24, Font.BOLD, Tema.PIZARRA);
    lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
    panel.add(lblTitulo);

    if (subtitulo != null) {
      panel.add(Box.createVerticalStrut(4));
      Etiqueta lblSubtitulo = new Etiqueta(subtitulo, 13, Font.PLAIN, Tema.GRIS);
      lblSubtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
      panel.add(lblSubtitulo);
    }

    return panel;
  }

  protected void cerrarSesion() {
    dispose();
    VentanasFactory.crearLogin().setVisible(true);
  }
}
