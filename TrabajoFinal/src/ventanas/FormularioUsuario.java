package ventanas;

import javax.swing.*;
import java.awt.*;
import componentes.*;
import dao.UsuarioDAO;
import modelos.Usuario;

public class FormularioUsuario extends JDialog {

  private final Usuario usuario;
  private final CampoTexto txtNombre = new CampoTexto(300, 40);
  private final CampoTexto txtApellido = new CampoTexto(300, 40);
  private final CampoTexto txtTelefono = new CampoTexto(300, 40);
  private final CampoTexto txtEmail = new CampoTexto(300, 40);
  private final CampoTexto txtUsuario = new CampoTexto(300, 40);
  private final CampoPassword txtPassword = new CampoPassword(300, 40);
  private final CampoPassword txtConfirmar = new CampoPassword(300, 40);
  private final Etiqueta lblError = Etiqueta.error(" ");

  public FormularioUsuario(Window padre, Usuario usuario) {
    super(padre, usuario == null ? "Nuevo Usuario" : "Actualizar Usuario", ModalityType.APPLICATION_MODAL);
    this.usuario = usuario;

    setLayout(new BorderLayout());
    setSize(520, 720);
    setLocationRelativeTo(padre);

    JPanel raiz = new JPanel(new BorderLayout());
    raiz.setBackground(Tema.FONDO);

    raiz.add(titulo(), BorderLayout.NORTH);

    JPanel tarjeta = new JPanel(new GridBagLayout());
    tarjeta.setBackground(Tema.BLANCO);
    tarjeta.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(Tema.BORDE, 1, true),
        BorderFactory.createEmptyBorder(24, 30, 24, 30)));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1;

    int fila = 0;
    fila = agregarCampo(tarjeta, gbc, fila, "Nombre", txtNombre);
    fila = agregarCampo(tarjeta, gbc, fila, "Apellido", txtApellido);
    fila = agregarCampo(tarjeta, gbc, fila, "Teléfono", txtTelefono);
    fila = agregarCampo(tarjeta, gbc, fila, "Correo electrónico", txtEmail);
    fila = agregarCampo(tarjeta, gbc, fila, "Nombre de usuario", txtUsuario);
    fila = agregarCampo(tarjeta, gbc, fila, "Contraseña", txtPassword);
    fila = agregarCampo(tarjeta, gbc, fila, "Confirmar contraseña", txtConfirmar);

    gbc.gridy = fila;
    gbc.insets = new Insets(0, 0, 10, 0);
    tarjeta.add(lblError, gbc);

    JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
    botones.setOpaque(false);

    Boton btnGuardar = new Boton("GUARDAR");
    btnGuardar.setPreferredSize(new Dimension(140, 42));
    btnGuardar.addActionListener(e -> guardar());

    Boton btnCancelar = Boton.secundario("CANCELAR");
    btnCancelar.setPreferredSize(new Dimension(140, 42));
    btnCancelar.addActionListener(e -> dispose());

    botones.add(btnGuardar);
    botones.add(btnCancelar);

    gbc.gridy = fila + 1;
    gbc.insets = new Insets(0, 0, 0, 0);
    tarjeta.add(botones, gbc);

    JPanel centro = new JPanel(new GridBagLayout());
    centro.setBackground(Tema.FONDO);
    centro.add(tarjeta);
    raiz.add(new JScrollPane(centro), BorderLayout.CENTER);

    setContentPane(raiz);
    cargarDatos();
  }

  private JPanel titulo() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBackground(Tema.FONDO);
    panel.setBorder(BorderFactory.createEmptyBorder(22, 28, 14, 28));

    Etiqueta lblTitulo = new Etiqueta(usuario == null ? "Nuevo Usuario" : "Actualizar Usuario",
        22, Font.BOLD, Tema.PIZARRA);
    lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
    panel.add(lblTitulo);

    if (usuario != null) {
      Etiqueta lblSugerencia = new Etiqueta("Deje la contraseña vacía si no desea cambiarla",
          12, Font.PLAIN, Tema.GRIS);
      lblSugerencia.setAlignmentX(Component.LEFT_ALIGNMENT);
      panel.add(Box.createVerticalStrut(4));
      panel.add(lblSugerencia);
    }

    return panel;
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

  private void cargarDatos() {
    if (usuario == null) {
      return;
    }
    txtNombre.setText(usuario.getNombre());
    txtApellido.setText(usuario.getApellido());
    txtTelefono.setText(usuario.getTelefono());
    txtEmail.setText(usuario.getEmail());
    txtUsuario.setText(usuario.getUsername());
  }

  private void guardar() {
    String nombre = txtNombre.getText().trim();
    String apellido = txtApellido.getText().trim();
    String telefono = txtTelefono.getText().trim();
    String email = txtEmail.getText().trim();
    String userName = txtUsuario.getText().trim();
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
    if (telefono.isEmpty()) {
      mostrarError("Falta el campo: Teléfono");
      return;
    }
    if (email.isEmpty()) {
      mostrarError("Falta el campo: Correo electrónico");
      return;
    }
    if (userName.isEmpty()) {
      mostrarError("Falta el campo: Nombre de usuario");
      return;
    }
    if (!contrasena.isEmpty() && !contrasena.equals(confirmar)) {
      mostrarError("Las contraseñas no coinciden");
      return;
    }
    if (!contrasena.isEmpty() && confirmar.isEmpty()) {
      mostrarError("Falta el campo: Confirmar contraseña");
      return;
    }

    UsuarioDAO dao = UsuarioDAO.getInstancia();

    if (usuario == null) {
      if (contrasena.isEmpty()) {
        mostrarError("Falta el campo: Contraseña");
        return;
      }
      Usuario nuevo = new Usuario(userName, nombre, apellido, telefono, email, contrasena);
      if (!dao.crear(nuevo)) {
        mostrarError("El nombre de usuario o el correo ya están registrados");
        return;
      }
    } else {
      usuario.setNombre(nombre);
      usuario.setApellido(apellido);
      usuario.setTelefono(telefono);
      usuario.setEmail(email);
      usuario.setUsername(userName);
      usuario.setPassword(contrasena.isEmpty() ? null : contrasena);
      if (!dao.actualizar(usuario)) {
        mostrarError("No se pudo actualizar el usuario, el nombre de usuario o el correo ya están en uso");
        return;
      }
    }

    dispose();
  }

  private void mostrarError(String mensaje) {
    lblError.setText(mensaje);
  }
}
