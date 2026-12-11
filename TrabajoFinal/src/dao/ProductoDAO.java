package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelos.Producto;
import observador.SujetoObservador;

//Se utiliza DAO para manejar las consultas de los productos
//Se utiliza Observer para actualizar la tabla cuando cambia un producto
public class ProductoDAO extends SujetoObservador {

  private static ProductoDAO instancia;

  private ProductoDAO() {
  }

  private Connection conexion() {
    return ConexionDB.getInstancia().getConexion();
  }

  //Se utiliza Singleton para compartir la misma instancia
  public static ProductoDAO getInstancia() {
    if (instancia == null) {
      instancia = new ProductoDAO();
    }
    return instancia;
  }

  public boolean crear(Producto producto) {
    String query = "INSERT INTO productos(NombreProducto, MarcaProducto, CategoriaProducto, "
        + "PrecioProducto, StockProducto) VALUES(?,?,?,?,?)";

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      ps.setString(1, producto.getNombre());
      ps.setString(2, producto.getMarca());
      ps.setString(3, producto.getCategoria());
      ps.setDouble(4, producto.getPrecio());
      ps.setInt(5, producto.getStock());

      ps.executeUpdate();
      notificar();
      return true;

    } catch (SQLException e) {
      System.err.println("Hubo un error creando un producto" + e);
    }
    return false;
  }

  public boolean actualizar(Producto producto) {
    String query = "UPDATE productos SET NombreProducto = ?, MarcaProducto = ?, CategoriaProducto = ?, "
        + "PrecioProducto = ?, StockProducto = ?, updated_at = CURRENT_TIMESTAMP "
        + "WHERE idProducto = ? AND deleted_at IS NULL";

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      ps.setString(1, producto.getNombre());
      ps.setString(2, producto.getMarca());
      ps.setString(3, producto.getCategoria());
      ps.setDouble(4, producto.getPrecio());
      ps.setInt(5, producto.getStock());
      ps.setInt(6, producto.getId());

      boolean actualizado = ps.executeUpdate() > 0;
      if (actualizado) {
        notificar();
      }
      return actualizado;

    } catch (SQLException e) {
      System.err.println("Hubo un error al actualizar el producto seleccionado" + e);
    }
    return false;
  }

  public boolean eliminar(Integer id) {
    String query = "UPDATE productos SET deleted_at = CURRENT_TIMESTAMP "
        + "WHERE idProducto = ? AND deleted_at IS NULL";

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      ps.setInt(1, id);
      boolean eliminado = ps.executeUpdate() > 0;
      if (eliminado) {
        notificar();
      }
      return eliminado;

    } catch (SQLException e) {
      System.err.println("Hubo un error al eliminar el producto seleccionado" + e);
    }
    return false;
  }

  public List<Producto> buscarTodos() {
    String query = "SELECT idProducto, NombreProducto, MarcaProducto, CategoriaProducto, "
        + "PrecioProducto, StockProducto FROM productos WHERE deleted_at IS NULL ORDER BY NombreProducto";
    List<Producto> listaProductos = new ArrayList<>();

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          listaProductos.add(new Producto(
              rs.getInt("idProducto"),
              rs.getString("NombreProducto"),
              rs.getString("MarcaProducto"),
              rs.getString("CategoriaProducto"),
              rs.getDouble("PrecioProducto"),
              rs.getInt("StockProducto")));
        }
      }
    } catch (SQLException e) {
      System.err.println("Hubo un error buscando los productos" + e);
    }
    return listaProductos;
  }
}
