public class Main {

  public static void main(String[] args) {
    Comportamiento carrito = new Comportamiento();
    boolean llego = false;
    int intento = 1;

    while (!llego) {
      System.out.println("===== INTENTO " + intento + " =====");
      System.out.println("Ruta guardada: " + carrito.ruta.mostrarLista());
      carrito.reiniciar();

      boolean choco = false;
      while (!choco && !carrito.enMeta()) {
        if (!carrito.avanzar()) {
          choco = !carrito.cambiarCarril();
        }
      }

      llego = !choco;
      intento++;
    }

    System.out.println("\n¡Culminado en " + (intento - 1) + " intento(s)!");
    System.out.println("Ruta final: " + carrito.ruta.mostrarLista());
  }
}
