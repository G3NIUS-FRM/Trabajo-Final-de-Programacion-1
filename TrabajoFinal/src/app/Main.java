package app;

import dao.ConexionDB;
import fabrica.VentanasFactory;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
  public static void main(String[] args) {
    try {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception e) {
        e.printStackTrace();
    }
    if (ConexionDB.getInstancia().getConexion() == null) {
        JOptionPane.showMessageDialog(null,
                "No se pudo conectar a la base de datos. Revise que el servidor esté encendido\n"
                + "y los datos en ConexionBD.java.\n\nDetalle: ",
                "Error de conexión", JOptionPane.ERROR_MESSAGE);
            return;
        }
    SwingUtilities.invokeLater(()->VentanasFactory.crearLogin().setVisible(true));


  }

}