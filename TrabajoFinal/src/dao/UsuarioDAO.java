package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelos.Usuario;
import observador.SujetoObservador;

//Se utiliza DAO para manejar las consultas de los usuarios
public class UsuarioDAO extends SujetoObservador {

  private static UsuarioDAO instancia;

  private UsuarioDAO() {
  }

  private Connection conexion() {
    return ConexionDB.getInstancia().getConexion();
  }

  //Se utiliza Singleton para compartir la misma instancia
  public static UsuarioDAO getInstancia() {
    if (instancia == null) {
      instancia = new UsuarioDAO();
    }
    return instancia;
  }

  public Usuario login(String username, String password) {
    String query = "SELECT idUser, UserName, Nombre, Apellido, Telefono, Email "
        + "FROM usuarios WHERE UserName = ? AND Password = ? AND deleted_at IS NULL";

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      ps.setString(1, username);
      ps.setString(2, password);

      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          return new Usuario(
              rs.getInt("idUser"),
              rs.getString("UserName"),
              rs.getString("Nombre"),
              rs.getString("Apellido"),
              rs.getString("Telefono"),
              rs.getString("Email"));
        }
      }
    } catch (SQLException e) {
      System.err.println("Hubo un error loggeando al usuario" + e);
    }
    return null;
  }

  public boolean crear(Usuario usuario) {
    String buscar = "SELECT idUser, deleted_at FROM usuarios WHERE UserName = ?";
    String reactivar = "UPDATE usuarios SET Nombre = ?, Apellido = ?, Telefono = ?, Email = ?, Password = ?, "
        + "updated_at = CURRENT_TIMESTAMP, deleted_at = NULL WHERE idUser = ?";
    String insertar = "INSERT INTO usuarios(UserName, Nombre, Apellido, Telefono, Email, Password) "
        + "VALUES(?,?,?,?,?,?)";

    try {
      Integer idExistente = null;
      boolean eliminado = false;

      try (PreparedStatement ps = conexion().prepareStatement(buscar)) {
        ps.setString(1, usuario.getUsername());
        try (ResultSet rs = ps.executeQuery()) {
          if (rs.next()) {
            idExistente = rs.getInt("idUser");
            eliminado = rs.getTimestamp("deleted_at") != null;
          }
        }
      }

      if (idExistente != null && !eliminado) {
        return false;
      }

      if (emailRegistrado(usuario.getEmail())) {
        return false;
      }

      if (idExistente != null) {
        try (PreparedStatement ps = conexion().prepareStatement(reactivar)) {
          ps.setString(1, usuario.getNombre());
          ps.setString(2, usuario.getApellido());
          ps.setString(3, usuario.getTelefono());
          ps.setString(4, usuario.getEmail());
          ps.setString(5, usuario.getPassword());
          ps.setInt(6, idExistente);
          ps.executeUpdate();
        }
      } else {
        try (PreparedStatement ps = conexion().prepareStatement(insertar)) {
          ps.setString(1, usuario.getUsername());
          ps.setString(2, usuario.getNombre());
          ps.setString(3, usuario.getApellido());
          ps.setString(4, usuario.getTelefono());
          ps.setString(5, usuario.getEmail());
          ps.setString(6, usuario.getPassword());
          ps.executeUpdate();
        }
      }

      notificar();
      return true;

    } catch (SQLException e) {
      System.err.println("Hubo un error creando un usuario" + e);
    }
    return false;
  }

  public boolean actualizar(Usuario usuario) {
    String query = "UPDATE usuarios SET UserName = ?, Nombre = ?, Apellido = ?, Telefono = ?, Email = ?, "
        + "Password = COALESCE(?, Password), updated_at = CURRENT_TIMESTAMP "
        + "WHERE idUser = ? AND deleted_at IS NULL";

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      ps.setString(1, usuario.getUsername());
      ps.setString(2, usuario.getNombre());
      ps.setString(3, usuario.getApellido());
      ps.setString(4, usuario.getTelefono());
      ps.setString(5, usuario.getEmail());
      ps.setString(6, usuario.getPassword());
      ps.setInt(7, usuario.getID());

      boolean actualizado = ps.executeUpdate() > 0;
      if (actualizado) {
        notificar();
      }
      return actualizado;

    } catch (SQLException e) {
      System.err.println("Hubo un error al actualizar el usuario seleccionado" + e);
    }
    return false;
  }

  public boolean eliminar(Integer id) {
    String query = "UPDATE usuarios SET deleted_at = CURRENT_TIMESTAMP WHERE idUser = ? AND deleted_at IS NULL";

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      ps.setInt(1, id);
      boolean eliminado = ps.executeUpdate() > 0;
      if (eliminado) {
        notificar();
      }
      return eliminado;

    } catch (SQLException e) {
      System.err.println("Hubo un error al eliminar el usuario seleccionado" + e);
    }
    return false;
  }

  public List<Usuario> buscarTodos() {
    String query = "SELECT idUser, UserName, Nombre, Apellido, Telefono, Email "
        + "FROM usuarios WHERE deleted_at IS NULL ORDER BY UserName";
    List<Usuario> listaUsuarios = new ArrayList<>();

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          listaUsuarios.add(new Usuario(
              rs.getInt("idUser"),
              rs.getString("UserName"),
              rs.getString("Nombre"),
              rs.getString("Apellido"),
              rs.getString("Telefono"),
              rs.getString("Email")));
        }
      }
    } catch (SQLException e) {
      System.err.println("Hubo un error buscando a los usuarios" + e);
    }
    return listaUsuarios;
  }

  private boolean emailRegistrado(String email) {
    String query = "SELECT idUser FROM usuarios WHERE Email = ? AND deleted_at IS NULL";

    try (PreparedStatement ps = conexion().prepareStatement(query)) {
      ps.setString(1, email);
      try (ResultSet rs = ps.executeQuery()) {
        return rs.next();
      }
    } catch (SQLException e) {
      System.err.println("Hubo un error verificando el correo electronico" + e);
    }
    return false;
  }
}
