package dao;

import java.sql.*;

/*
Se esta utilizando Singleton para la conexion
*/
public class ConexionDB {
  private static final String JDBC_URL = "jdbc:mysql://mysql-2773bfae-mysql-p1.g.aivencloud.com:12384/almacenitlafinal"
      + "?sslMode=REQUIRED&serverTimezone=UTC&connectTimeout=10000&socketTimeout=30000";
  private static final String USERNAME = "estudiantes";
  private static final String PASSWORD = "ITLA_P1!r8K4xN7mQ2vL9";

  private Connection conn;
  private static ConexionDB instancia;

  private ConexionDB() {
    conectar();
  }

  public static ConexionDB getInstancia() {

    if (instancia == null) {
      instancia = new ConexionDB();
    }

    return instancia;
  }

  public Connection getConexion() {
    if (conn == null || estaCerrada()) {
      conectar();
    }
    return conn;
  }

  private boolean estaCerrada() {
    try {
      return conn.isClosed();
    } catch (SQLException e) {
      return true;
    }
  }

  private void conectar() {
    try{
      if (conn == null || conn.isClosed()) {
        conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
      }
    } catch (SQLException e) {
      System.err.println("Hubo un error en la conexion a la base de datos" + e);
    }

  }
}
