public class Main {

  public static void main(String[] args) {
    // Inicializar y ejecutar la simulación del carrito
    // Se puede ajustar la velocidad en milisegundos (ejemplo 150ms por paso)
    SimulacionCarrito simulacion = new SimulacionCarrito(150);
    simulacion.ejecutar();
  }
}
