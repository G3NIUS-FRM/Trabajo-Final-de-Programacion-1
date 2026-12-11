package ventanas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import componentes.*;
import fabrica.VentanasFactory;
import modelos.Usuario;

//Se utiliza Herencia para traer las configuraciones base de las ventanas
public class Login extends VentanaBase {

  private final CampoTexto txtUsuario = new CampoTexto(320, 42);
  private final CampoPassword txtPassword = new CampoPassword(320, 42);
  private final Etiqueta lblError = Etiqueta.error(" ");

  public Login() {
    super("Iniciar Sesión - Almacén", 560, 620, JFrame.EXIT_ON_CLOSE);

    JPanel raiz = new JPanel(new GridBagLayout());
    raiz.setBackground(Tema.FONDO);

    JPanel tarjeta = new JPanel(new GridBagLayout());
    tarjeta.setBackground(Tema.BLANCO);
    tarjeta.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(Tema.BORDE, 1, true),
        BorderFactory.createEmptyBorder(30, 34, 30, 34)));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;
    gbc.weightx = 1;

    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.LINE_START;
    gbc.fill = GridBagConstraints.NONE;
    gbc.insets = new Insets(0, 0, 4, 0);
    tarjeta.add(new Etiqueta("LOGIN", 26, Font.BOLD, Tema.PIZARRA), gbc);

    gbc.gridy = 1;
    gbc.insets = new Insets(0, 0, 24, 0);
    tarjeta.add(new Etiqueta("Sistema de Gestión de Productos de Almacén", 13, Font.PLAIN, Tema.GRIS), gbc);

    gbc.gridy = 2;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(0, 0, 6, 0);
    tarjeta.add(Etiqueta.campo("Nombre de Usuario"), gbc);

    gbc.gridy = 3;
    gbc.insets = new Insets(0, 0, 16, 0);
    tarjeta.add(txtUsuario, gbc);

    gbc.gridy = 4;
    gbc.insets = new Insets(0, 0, 6, 0);
    tarjeta.add(Etiqueta.campo("Contraseña"), gbc);

    gbc.gridy = 5;
    gbc.insets = new Insets(0, 0, 4, 0);
    tarjeta.add(txtPassword, gbc);

    gbc.gridy = 6;
    gbc.insets = new Insets(0, 0, 14, 0);
    tarjeta.add(lblError, gbc);

    Boton btnEntrar = new Boton("Entrar");
    btnEntrar.setPreferredSize(new Dimension(320, 44));
    btnEntrar.addActionListener(e -> iniciarSesion());

    gbc.gridy = 7;
    gbc.insets = new Insets(0, 0, 12, 0);
    tarjeta.add(btnEntrar, gbc);

    Boton btnRegistrar = Boton.enlace("Registrarse");
    btnRegistrar.addActionListener(e -> abrirRegistro());

    gbc.gridy = 8;
    gbc.insets = new Insets(0, 0, 0, 0);
    tarjeta.add(btnRegistrar, gbc);

    raiz.add(tarjeta);

    txtPassword.addKeyListener(new KeyAdapter() {
      @Override
      public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
          iniciarSesion();
        }
      }
    });

    setContentPane(raiz);

    addWindowListener(new WindowAdapter() {
      @Override
      public void windowOpened(WindowEvent e) {
        txtUsuario.requestFocusInWindow();
      }
    });
  }

  private void iniciarSesion() {
    String usuario = txtUsuario.getText().trim();
    String contrasena = new String(txtPassword.getPassword());

    if (usuario.isEmpty() || contrasena.isEmpty()) {
      mostrarError("Debe ingresar su usuario y contraseña, si no está registrado debe registrarse");
      return;
    }

    Usuario sesion = usuariosDAO.login(usuario, contrasena);
    if (sesion == null) {
      mostrarError("Usuario o contraseña incorrectos");
      return;
    }

    dispose();
    VentanasFactory.crearPrincipal(sesion).setVisible(true);
  }

  private void abrirRegistro() {
    setVisible(false);
    VentanasFactory.crearRegistro(this).setVisible(true);
  }

  private void mostrarError(String mensaje) {
    lblError.setText(mensaje);
  }
}
