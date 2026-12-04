package adapter;

public class InventarioActual {

  public void registrarProducto(String codigo, String nombre, int stock, double precioUnitario) {
    System.out.println("Registrando en inventario actual:");
    System.out.println(codigo + " - " + nombre);
    System.out.println("Stock: " + stock + " | Precio: S/ " + precioUnitario);
  }
}
