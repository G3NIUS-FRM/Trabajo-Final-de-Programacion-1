package modelos;

public class Usuario {
  //Encapsulamiento de los atributos
  private Integer id;
  private String username;
  private String nombre;
  private String apellido;
  private String telefono;
  private String email;
  private String password;

  /* 
  Se utiliza el pilar de Polimorfismo para hacer una
  sobrecarga de constructores para tener uno para la escritura
  y otro para la lectura de objeto
   */
  //Constructor para crear usuario
  public Usuario(String username, String nombre, String apellido, String telefono, String email, String password) {
    this.username = username;
    this.nombre = nombre;
    this.apellido = apellido;
    this.telefono = telefono;
    this.email = email;
    this.password = password;
  }
  
  //Constructor para recibir usuario
  public Usuario(Integer id, String username, String nombre, String apellido, String telefono, String email) {
    this.id = id;
    this.username = username;
    this.nombre = nombre;
    this.apellido = apellido;
    this.telefono = telefono;
    this.email = email;
  }

  public Integer getID() {
    return this.id;
  }
  
  public String getUsername(){
    return this.username;
  }

  public String getNombre() {
    return this.nombre;
  }

  public String getApellido() {
    return this.apellido;
  }

  public String getEmail() {
    return this.email;
  }

  public String getTelefono() {
    return this.telefono;
  }

  public String getPassword() {
    return this.password;
  }
  
  public void setUsername(String username) {
    this.username = username;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public void setApellido(String apellido) {
    this.apellido = apellido;
  }

  public void setTelefono(String telefono) {
    this.telefono = telefono;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
