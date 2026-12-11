package ventanas;

import javax.swing.*;
import java.awt.*;
import componentes.*;
import dao.ProductoDAO;
import modelos.Producto;

public class FormularioProducto extends JPanel {

  private final CampoTexto txtNombre = new CampoTexto(260, 38);
  private final CampoTexto txtMarca = new CampoTexto(260, 38);
  private final CampoTexto txtCategoria = new CampoTexto(260, 38);
  private final CampoTexto txtPrecio = new CampoTexto(260, 38);
  private final CampoTexto txtCantidad = new CampoTexto(260, 38);
  private final Etiqueta lblTitulo = new Etiqueta("Nuevo Producto", 17, Font.BOLD, Tema.PIZARRA);
  private final Etiqueta lblError = Etiqueta.error(" ");
  private final Boton btnEliminar = new Boton("", Tema.ROJO, Tema.BLANCO);

  private Producto producto;
  private Runnable alGuardar;
  private Runnable alEliminar;

  public FormularioProducto() {
    setLayout(new GridBagLayout());
    setBackground(Tema.BLANCO);
    setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(0, 1, 0, 0, Tema.BORDE),
        BorderFactory.createEmptyBorder(18, 20, 18, 20)));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;
    gbc.weightx = 1;

    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.LINE_START;
    gbc.fill = GridBagConstraints.NONE;
    gbc.insets = new Insets(0, 0, 16, 0);
    add(lblTitulo, gbc);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    int fila = 1;
    fila = agregarCampo(this, gbc, fila, "Nombre", txtNombre);
    fila = agregarCampo(this, gbc, fila, "Marca", txtMarca);
    fila = agregarCampo(this, gbc, fila, "Categoría", txtCategoria);
    fila = agregarCampo(this, gbc, fila, "Precio", txtPrecio);
    fila = agregarCampo(this, gbc, fila, "Cantidad Disponible", txtCantidad);

    gbc.gridy = fila;
    gbc.insets = new Insets(2, 0, 12, 0);
    add(lblError, gbc);

    JPanel acciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
    acciones.setOpaque(false);

    Boton btnGuardar = new Boton("", Tema.AZUL, Tema.BLANCO);
    btnGuardar.setPreferredSize(new Dimension(46, 46));
    btnGuardar.setIcon(Iconos.guardar(24, Tema.BLANCO));
    btnGuardar.setToolTipText("Guardar");
    btnGuardar.addActionListener(e -> guardar());

    btnEliminar.setPreferredSize(new Dimension(46, 46));
    btnEliminar.setIcon(Iconos.eliminar(24, Tema.BLANCO));
    btnEliminar.setToolTipText("Eliminar");
    btnEliminar.addActionListener(e -> eliminar());

    acciones.add(btnGuardar);
    acciones.add(btnEliminar);

    gbc.gridy = fila + 1;
    gbc.insets = new Insets(0, 0, 0, 0);
    add(acciones, gbc);
  }

  private int agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String etiqueta, JComponent campo) {
    gbc.gridy = fila;
    gbc.insets = new Insets(0, 0, 5, 0);
    panel.add(Etiqueta.campo(etiqueta), gbc);

    gbc.gridy = fila + 1;
    gbc.insets = new Insets(0, 0, 12, 0);
    panel.add(campo, gbc);

    return fila + 2;
  }

  public void prepararNuevo() {
    producto = null;
    lblTitulo.setText("Nuevo Producto");
    limpiarCampos();
    btnEliminar.setVisible(false);
  }

  public void prepararEdicion(Producto seleccionado) {
    producto = seleccionado;
    lblTitulo.setText("Editar Producto");
    txtNombre.setText(seleccionado.getNombre());
    txtMarca.setText(seleccionado.getMarca());
    txtCategoria.setText(seleccionado.getCategoria());
    txtPrecio.setText(String.format("%.2f", seleccionado.getPrecio()));
    txtCantidad.setText(String.valueOf(seleccionado.getStock()));
    btnEliminar.setVisible(true);
    lblError.setText(" ");
  }

  private void limpiarCampos() {
    txtNombre.setText("");
    txtMarca.setText("");
    txtCategoria.setText("");
    txtPrecio.setText("");
    txtCantidad.setText("");
    lblError.setText(" ");
  }

  private void guardar() {
    String nombre = txtNombre.getText().trim();
    String marca = txtMarca.getText().trim();
    String categoria = txtCategoria.getText().trim();
    String precioTexto = txtPrecio.getText().trim().replace(',', '.');
    String cantidadTexto = txtCantidad.getText().trim();

    if (nombre.isEmpty()) {
      mostrarError("Falta el campo: Nombre");
      return;
    }
    if (precioTexto.isEmpty()) {
      mostrarError("Falta el campo: Precio");
      return;
    }
    if (cantidadTexto.isEmpty()) {
      mostrarError("Falta el campo: Cantidad Disponible");
      return;
    }

    double precio;
    try {
      precio = Double.parseDouble(precioTexto);
    } catch (NumberFormatException e) {
      mostrarError("El precio debe ser un número");
      return;
    }
    if (precio < 0) {
      mostrarError("El precio no puede ser negativo");
      return;
    }

    int cantidad;
    try {
      cantidad = Integer.parseInt(cantidadTexto);
    } catch (NumberFormatException e) {
      mostrarError("La cantidad debe ser un número entero");
      return;
    }
    if (cantidad < 0) {
      mostrarError("La cantidad no puede ser negativa");
      return;
    }

    ProductoDAO dao = ProductoDAO.getInstancia();
    boolean guardado;

    if (producto == null) {
      guardado = dao.crear(new Producto(nombre, marca, categoria, precio, cantidad));
    } else {
      producto.setNombre(nombre);
      producto.setMarca(marca);
      producto.setCategoria(categoria);
      producto.setPrecio(precio);
      producto.setStock(cantidad);
      guardado = dao.actualizar(producto);
    }

    if (!guardado) {
      mostrarError("No se pudo guardar el producto");
      return;
    }
    if (alGuardar != null) {
      alGuardar.run();
    }
  }

  private void eliminar() {
    if (producto == null) {
      return;
    }

    int opcion = JOptionPane.showConfirmDialog(this,
        "¿Desea eliminar el producto " + producto.getNombre() + "?",
        "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
    if (opcion != JOptionPane.YES_OPTION) {
      return;
    }

    if (!ProductoDAO.getInstancia().eliminar(producto.getId())) {
      mostrarError("No se pudo eliminar el producto");
      return;
    }
    if (alEliminar != null) {
      alEliminar.run();
    }
  }

  private void mostrarError(String mensaje) {
    lblError.setText(mensaje);
  }

  public void setAlGuardar(Runnable alGuardar) {
    this.alGuardar = alGuardar;
  }

  public void setAlEliminar(Runnable alEliminar) {
    this.alEliminar = alEliminar;
  }
}
