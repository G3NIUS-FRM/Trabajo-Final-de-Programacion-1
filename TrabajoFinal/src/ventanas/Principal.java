package ventanas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import componentes.*;
import fabrica.VentanasFactory;
import modelos.Usuario;

public class Principal extends VentanaBase {

  private final Usuario usuario;

  public Principal(Usuario usuario) {
    super("Almacén - Menú Principal", 960, 640, JFrame.EXIT_ON_CLOSE);
    this.usuario = usuario;

    setLayout(new BorderLayout());

    JPanel raiz = new JPanel(new BorderLayout());
    raiz.setBackground(Tema.FONDO);
    raiz.add(encabezado(), BorderLayout.NORTH);
    raiz.add(panelOpciones(), BorderLayout.CENTER);

    setContentPane(raiz);
  }

  private JPanel encabezado() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(Tema.FONDO);
    panel.setBorder(BorderFactory.createEmptyBorder(26, 30, 10, 30));

    JPanel textos = new JPanel();
    textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
    textos.setOpaque(false);

    Etiqueta lblTitulo = new Etiqueta("Sistema de Gestión de Almacén", 24, Font.BOLD, Tema.PIZARRA);
    lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
    textos.add(lblTitulo);
    textos.add(Box.createVerticalStrut(4));

    Etiqueta lblBienvenida = new Etiqueta(
        "Bienvenido, " + usuario.getNombre() + " " + usuario.getApellido(), 13, Font.PLAIN, Tema.GRIS);
    lblBienvenida.setAlignmentX(Component.LEFT_ALIGNMENT);
    textos.add(lblBienvenida);

    Boton btnCerrarSesion = new Boton("CERRAR SESIÓN", Tema.AZUL_OSCURO, Tema.BLANCO);
    btnCerrarSesion.setPreferredSize(new Dimension(160, 40));
    btnCerrarSesion.addActionListener(e -> cerrarSesion());

    panel.add(textos, BorderLayout.WEST);
    panel.add(btnCerrarSesion, BorderLayout.EAST);
    return panel;
  }

  private JPanel panelOpciones() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBackground(Tema.FONDO);
    panel.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

    Etiqueta lblInstruccion = new Etiqueta("Seleccione el módulo que desea administrar", 15, Font.PLAIN, Tema.GRIS);
    lblInstruccion.setAlignmentX(Component.CENTER_ALIGNMENT);
    panel.add(lblInstruccion);
    panel.add(Box.createVerticalStrut(24));

    TarjetaMenu tarjetaUsuarios = new TarjetaMenu("Usuarios",
        imagenMenu("/imagenes/usuarios.png"), () -> abrirVentana(VentanasFactory.crearGestionUsuarios()));
    tarjetaUsuarios.setAlignmentX(Component.CENTER_ALIGNMENT);

    TarjetaMenu tarjetaProductos = new TarjetaMenu("Productos",
        imagenMenu("/imagenes/productos.png"), () -> abrirVentana(VentanasFactory.crearGestionProductos()));
    tarjetaProductos.setAlignmentX(Component.CENTER_ALIGNMENT);

    JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
    fila.setOpaque(false);
    fila.add(tarjetaUsuarios);
    fila.add(tarjetaProductos);
    fila.setAlignmentX(Component.CENTER_ALIGNMENT);
    panel.add(fila);

    return panel;
  }

  private ImageIcon imagenMenu(String ruta) {
    Image imagen = new ImageIcon(Principal.class.getResource(ruta)).getImage();
    return new ImageIcon(imagen.getScaledInstance(96, 96, Image.SCALE_SMOOTH));
  }

  private void abrirVentana(VentanaBase ventana) {
    setVisible(false);
    ventana.addWindowListener(new WindowAdapter() {
      @Override
      public void windowClosed(WindowEvent e) {
        setVisible(true);
      }
    });
    ventana.setVisible(true);
  }
}
