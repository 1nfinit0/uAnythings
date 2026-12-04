public class Main {
  public static void main(String[] args) {
    // Agregar al inicio
    ListaSimple lista = new ListaSimple();
    lista.agregarInicio(new Nodo(1, "Mouse", 10.5));
    System.out.println(lista.mostrarLista());
    lista.agregarInicio(new Nodo(2, "Teclado", 20.5));
    System.out.println(lista.mostrarLista());
    lista.agregarInicio(new Nodo(3, "Laptop", 30.5));

    System.out.println("\n");
    // Eliminar al inicio
    lista.eliminarInicio();
    System.out.println(lista.mostrarLista());
    lista.eliminarInicio();
    System.out.println(lista.mostrarLista());
    System.out.println("\n");
    // Agregar al final
    lista.agregarFinal(new Nodo(5, "Pantalla", 100.1));
    System.out.println(lista.mostrarLista());
    lista.agregarFinal(new Nodo(6, "Computadora", 200.1));
    System.out.println(lista.mostrarLista());
    System.out.println("\n");
    // Eliminar al final
    lista.eliminarFinal();
    System.out.println(lista.mostrarLista());
    lista.eliminarFinal();
    System.out.println(lista.mostrarLista());
    lista.eliminarFinal();
    System.out.println(lista.mostrarLista());
  }
}
