package ventanas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import componentes.*;
import dao.UsuarioDAO;
import modelos.Usuario;

public class Registro extends VentanaBase {

  private final Login padre;
  private final CampoTexto txtNombre = new CampoTexto(320, 40);
  private final CampoTexto txtApellido = new CampoTexto(320, 40);
  private final CampoTexto txtUsuario = new CampoTexto(320, 40);
  private final CampoTexto txtTelefono = new CampoTexto(320, 40);
  private final CampoTexto txtEmail = new CampoTexto(320, 40);
  private final CampoPassword txtPassword = new CampoPassword(320, 40);
  private final CampoPassword txtConfirmar = new CampoPassword(320, 40);
  private final Etiqueta lblError = Etiqueta.error(" ");

  public Registro(Login padre) {
    super("Almacén - Registro", 560, 740, JFrame.DISPOSE_ON_CLOSE);
    this.padre = padre;

    setLayout(new BorderLayout());

    JPanel raiz = new JPanel(new BorderLayout());
    raiz.setBackground(Tema.FONDO);

    JPanel tarjeta = new JPanel(new GridBagLayout());
    tarjeta.setBackground(Tema.BLANCO);
    tarjeta.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(Tema.BORDE, 1, true),
        BorderFactory.createEmptyBorder(28, 34, 28, 34)));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;
    gbc.weightx = 1;

    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.LINE_START;
    gbc.fill = GridBagConstraints.NONE;
    gbc.insets = new Insets(0, 0, 4, 0);
    tarjeta.add(new Etiqueta("REGISTRO", 26, Font.BOLD, Tema.PIZARRA), gbc);

    gbc.gridy = 1;
    gbc.insets = new Insets(0, 0, 22, 0);
    tarjeta.add(new Etiqueta("Complete todos los campos para crear su cuenta", 13, Font.PLAIN, Tema.GRIS), gbc);

    gbc.gridy = 2;
    gbc.fill = GridBagConstraints.HORIZONTAL;

    int fila = 2;
    fila = agregarCampo(tarjeta, gbc, fila, "Nombre", txtNombre);
    fila = agregarCampo(tarjeta, gbc, fila, "Apellido", txtApellido);
    fila = agregarCampo(tarjeta, gbc, fila, "Nombre de Usuario", txtUsuario);
    fila = agregarCampo(tarjeta, gbc, fila, "Número de Teléfono", txtTelefono);
    fila = agregarCampo(tarjeta, gbc, fila, "Correo Electrónico", txtEmail);
    fila = agregarCampo(tarjeta, gbc, fila, "Contraseña", txtPassword);
    fila = agregarCampo(tarjeta, gbc, fila, "Confirmar Contraseña", txtConfirmar);

    gbc.gridy = fila;
    gbc.insets = new Insets(0, 0, 10, 0);
    tarjeta.add(lblError, gbc);

    Boton btnRegistrar = new Boton("Registrar");
    btnRegistrar.setPreferredSize(new Dimension(320, 44));
    btnRegistrar.addActionListener(e -> registrar());

    gbc.gridy = fila + 1;
    gbc.insets = new Insets(0, 0, 10, 0);
    tarjeta.add(btnRegistrar, gbc);

    Boton btnVolver = Boton.secundario("Volver");
    btnVolver.addActionListener(e -> dispose());

    gbc.gridy = fila + 2;
    gbc.insets = new Insets(0, 0, 0, 0);
    tarjeta.add(btnVolver, gbc);

    JPanel centro = new JPanel(new GridBagLayout());
    centro.setBackground(Tema.FONDO);
    centro.add(tarjeta);
    raiz.add(new JScrollPane(centro), BorderLayout.CENTER);

    addWindowListener(new WindowAdapter() {
      @Override
      public void windowClosed(WindowEvent e) {
        padre.setVisible(true);
      }
    });

    setContentPane(raiz);
  }

  private int agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String etiqueta, JComponent campo) {
    gbc.gridy = fila;
    gbc.insets = new Insets(0, 0, 5, 0);
    panel.add(Etiqueta.campo(etiqueta), gbc);

    gbc.gridy = fila + 1;
    gbc.insets = new Insets(0, 0, 13, 0);
    panel.add(campo, gbc);

    return fila + 2;
  }

  private void registrar() {
    String nombre = txtNombre.getText().trim();
    String apellido = txtApellido.getText().trim();
    String usuario = txtUsuario.getText().trim();
    String telefono = txtTelefono.getText().trim();
    String email = txtEmail.getText().trim();
    String contrasena = new String(txtPassword.getPassword());
    String confirmar = new String(txtConfirmar.getPassword());

    if (nombre.isEmpty()) {
      mostrarError("Falta el campo: Nombre");
      return;
    }
    if (apellido.isEmpty()) {
      mostrarError("Falta el campo: Apellido");
      return;
    }
    if (usuario.isEmpty()) {
      mostrarError("Falta el campo: Nombre de Usuario");
      return;
    }
    if (telefono.isEmpty()) {
      mostrarError("Falta el campo: Número de Teléfono");
      return;
    }
    if (email.isEmpty()) {
      mostrarError("Falta el campo: Correo Electrónico");
      return;
    }
    if (contrasena.isEmpty()) {
      mostrarError("Falta el campo: Contraseña");
      return;
    }
    if (confirmar.isEmpty()) {
      mostrarError("Falta el campo: Confirmar Contraseña");
      return;
    }
    if (!contrasena.equals(confirmar)) {
      mostrarError("Las contraseñas no coinciden");
      return;
    }

    Usuario nuevo = new Usuario(usuario, nombre, apellido, telefono, email, contrasena);
    if (!UsuarioDAO.getInstancia().crear(nuevo)) {
      mostrarError("El nombre de usuario o el correo ya están registrados");
      return;
    }

    JOptionPane.showMessageDialog(this, "Usuario registrado correctamente", "Registro",
        JOptionPane.INFORMATION_MESSAGE);
    dispose();
  }

  private void mostrarError(String mensaje) {
    lblError.setText(mensaje);
  }
}
