package ventanas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import componentes.*;
import modelos.Usuario;
import observador.Observador;

public class GestionUsuarios extends VentanaBase implements Observador {

  private final DefaultTableModel modelo = new DefaultTableModel(
      new Object[]{"Nombre", "Apellido", "Teléfono", "Correo electrónico", "Usuario"}, 0) {
    @Override
    public boolean isCellEditable(int fila, int columna) {
      return false;
    }
  };

  private final Tabla tabla = new Tabla(modelo);
  private final Boton btnActualizar = new Boton("ACTUALIZAR");
  private final Boton btnEliminar = Boton.peligro("ELIMINAR");
  private List<Usuario> usuarios = new ArrayList<>();

  public GestionUsuarios() {
    super("Almacén - Gestión de Usuarios", 1040, 660, JFrame.DISPOSE_ON_CLOSE);

    JPanel raiz = new JPanel(new BorderLayout());
    raiz.setBackground(Tema.FONDO);
    raiz.add(cabecera("Clientes Registrados", "Usuarios registrados en el sistema"), BorderLayout.NORTH);
    raiz.add(new JScrollPane(tabla), BorderLayout.CENTER);
    raiz.add(panelBotones(), BorderLayout.SOUTH);

    setContentPane(raiz);

    usuariosDAO.suscribir(this);
    addWindowListener(new WindowAdapter() {
      @Override
      public void windowClosed(WindowEvent e) {
        usuariosDAO.cancelar(GestionUsuarios.this);
      }
    });

    tabla.getSelectionModel().addListSelectionListener(e -> {
      boolean haySeleccion = tabla.getSelectedRow() >= 0;
      btnActualizar.setEnabled(haySeleccion);
      btnEliminar.setEnabled(haySeleccion);
    });
    btnActualizar.setEnabled(false);
    btnEliminar.setEnabled(false);

    cargarUsuarios();
  }

  private JPanel panelBotones() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(Tema.FONDO);
    panel.setBorder(BorderFactory.createEmptyBorder(16, 24, 20, 24));

    JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
    izquierda.setOpaque(false);

    Boton btnNuevo = new Boton("NUEVO");
    btnNuevo.addActionListener(e -> nuevoUsuario());

    btnActualizar.addActionListener(e -> actualizarUsuario());

    btnEliminar.addActionListener(e -> eliminarUsuario());

    izquierda.add(btnNuevo);
    izquierda.add(btnActualizar);
    izquierda.add(btnEliminar);

    Boton btnVolver = Boton.secundario("VOLVER");
    btnVolver.addActionListener(e -> dispose());

    panel.add(izquierda, BorderLayout.WEST);
    panel.add(btnVolver, BorderLayout.EAST);
    return panel;
  }

  private void nuevoUsuario() {
    new FormularioUsuario(this, null).setVisible(true);
  }

  private void actualizarUsuario() {
    Usuario seleccionado = usuarioSeleccionado();
    if (seleccionado == null) {
      return;
    }
    new FormularioUsuario(this, seleccionado).setVisible(true);
  }

  private void eliminarUsuario() {
    Usuario seleccionado = usuarioSeleccionado();
    if (seleccionado == null) {
      return;
    }

    int opcion = JOptionPane.showConfirmDialog(this,
        "¿Desea eliminar al usuario " + seleccionado.getUsername() + "?",
        "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
    if (opcion == JOptionPane.YES_OPTION) {
      if (!usuariosDAO.eliminar(seleccionado.getID())) {
        JOptionPane.showMessageDialog(this, "No se pudo eliminar el usuario", "Error",
            JOptionPane.ERROR_MESSAGE);
      }
    }
  }

  private Usuario usuarioSeleccionado() {
    int fila = tabla.getSelectedRow();
    if (fila < 0) {
      JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario de la lista", "Aviso",
          JOptionPane.INFORMATION_MESSAGE);
      return null;
    }
    return usuarios.get(tabla.convertRowIndexToModel(fila));
  }

  private void cargarUsuarios() {
    usuarios = usuariosDAO.buscarTodos();
    modelo.setRowCount(0);
    for (Usuario usuario : usuarios) {
      modelo.addRow(new Object[]{
          usuario.getNombre(),
          usuario.getApellido(),
          usuario.getTelefono(),
          usuario.getEmail(),
          usuario.getUsername()});
    }
  }

  @Override
  public void alActualizar() {
    cargarUsuarios();
  }
}
