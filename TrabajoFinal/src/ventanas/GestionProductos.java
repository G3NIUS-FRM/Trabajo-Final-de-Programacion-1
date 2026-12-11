package ventanas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import componentes.*;
import modelos.Producto;
import observador.Observador;

public class GestionProductos extends VentanaBase implements Observador {

  private final DefaultTableModel modelo = new DefaultTableModel(
      new Object[]{"Nombre", "Marca", "Categoría", "Precio", "Cantidad Disponible"}, 0) {
    @Override
    public boolean isCellEditable(int fila, int columna) {
      return false;
    }
  };

  private final Tabla tabla = new Tabla(modelo);
  private final FormularioProducto formulario = new FormularioProducto();
  private List<Producto> productos = new ArrayList<>();

  public GestionProductos() {
    super("Almacén - Gestión de Productos", 1140, 660, JFrame.DISPOSE_ON_CLOSE);

    JPanel raiz = new JPanel(new BorderLayout());
    raiz.setBackground(Tema.FONDO);
    raiz.add(cabecera("Productos de Almacén", "Inventario de productos registrados"), BorderLayout.NORTH);
    raiz.add(new JScrollPane(tabla), BorderLayout.CENTER);
    raiz.add(formulario, BorderLayout.EAST);
    raiz.add(panelBotones(), BorderLayout.SOUTH);

    setContentPane(raiz);

    formulario.setVisible(false);
    formulario.setAlGuardar(() -> formulario.setVisible(false));
    formulario.setAlEliminar(() -> formulario.setVisible(false));

    productosDAO.suscribir(this);
    addWindowListener(new WindowAdapter() {
      @Override
      public void windowClosed(WindowEvent e) {
        productosDAO.cancelar(GestionProductos.this);
      }
    });

    tabla.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        seleccionarProducto();
      }
    });

    cargarProductos();
  }

  private JPanel panelBotones() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(Tema.FONDO);
    panel.setBorder(BorderFactory.createEmptyBorder(16, 24, 20, 24));

    JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
    izquierda.setOpaque(false);

    Boton btnNuevo = new Boton("NUEVO");
    btnNuevo.addActionListener(e -> nuevoProducto());

    izquierda.add(btnNuevo);

    Boton btnVolver = Boton.secundario("VOLVER");
    btnVolver.addActionListener(e -> dispose());

    panel.add(izquierda, BorderLayout.WEST);
    panel.add(btnVolver, BorderLayout.EAST);
    return panel;
  }

  private void nuevoProducto() {
    formulario.prepararNuevo();
    formulario.setVisible(true);
  }

  private void seleccionarProducto() {
    int fila = tabla.getSelectedRow();
    if (fila < 0) {
      return;
    }
    formulario.prepararEdicion(productos.get(tabla.convertRowIndexToModel(fila)));
    formulario.setVisible(true);
  }

  private void cargarProductos() {
    productos = productosDAO.buscarTodos();
    modelo.setRowCount(0);
    for (Producto producto : productos) {
      modelo.addRow(new Object[]{
          producto.getNombre(),
          producto.getMarca(),
          producto.getCategoria(),
          String.format("%.2f", producto.getPrecio()),
          producto.getStock()});
    }
  }

  @Override
  public void alActualizar() {
    cargarProductos();
  }
}
