package fabrica;

import modelos.Usuario;
import ventanas.*;

//Se utiliza una fabrica para crear las ventanas desde esta clase
//Ayuda al programa a simplificar codigo y le permite escalar con multiples ventanas
public class VentanasFactory {

  public static VentanaBase crearLogin() {
    return new Login();
  }

  public static VentanaBase crearRegistro(Login padre) {
    return new Registro(padre);
  }

  public static VentanaBase crearPrincipal(Usuario usuario) {
    return new Principal(usuario);
  }

  public static VentanaBase crearGestionUsuarios() {
    return new GestionUsuarios();
  }

  public static VentanaBase crearGestionProductos() {
    return new GestionProductos();
  }
}
