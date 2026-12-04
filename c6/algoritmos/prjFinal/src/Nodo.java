public class Nodo {

  public int id;
  public String nombre;
  public double precio;
  Nodo sig;

  public Nodo() {
    sig = null;
  }

  public Nodo(int id, String nombre, double precio) {
    this.id = id;
    this.nombre = nombre;
    this.precio = precio;
    this.sig = null;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  public Nodo getSig() {
    return sig;
  }

  public void setSig(Nodo sig) {
    this.sig = sig;
  }

  @Override
  public String toString() {
    return "Nodo [id=" + id + ", nombre=" + nombre + ", precio=" + precio + "]";
  }
}
