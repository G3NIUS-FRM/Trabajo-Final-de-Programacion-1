package modelos;

public class Producto {
  //Encapsulamiento de los atributos
  private Integer id;
  private String nombre;
  private String marca;
  private String categoria;
  private Double precio;
  private Integer stock;

  /* 
  Se utiliza el pilar de Polimorfismo para hacer una
  sobrecarga de constructores para tener uno para la escritura
  y otro para la lectura de objeto
   */
  public Producto(String nombre, String marca, String categoria, Double precio, Integer stock) {
    this.nombre = nombre;
    this.marca = marca;
    this.categoria = categoria;
    this.precio = precio;
    this.stock = stock;
  }

  public Producto(Integer id, String nombre, String marca, String categoria, Double precio, Integer stock) {
    this.id = id;
    this.nombre = nombre;
    this.marca = marca;
    this.categoria = categoria;
    this.precio = precio;
    this.stock = stock;
  }

  public Integer getId() {
    return this.id;
  }

  public String getNombre() {
    return this.nombre;
  }

  public String getMarca() {
    return this.marca;
  }

  public String getCategoria() {
    return this.categoria;
  }

  public Double getPrecio() {
    return this.precio;
  }

  public Integer getStock() {
    return this.stock;
  }
  public void setNombre(String nombre) {
    this.nombre = nombre;
  }
  
  public void setMarca(String marca) {
    this.marca = marca;
  }
  
  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }
  
  public void setPrecio(Double precio) {
    this.precio = precio;
  }
  
  public void setStock(Integer stock) {
    this.stock = stock;
  }
    
}
