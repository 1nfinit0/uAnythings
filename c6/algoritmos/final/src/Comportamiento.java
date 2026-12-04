import java.util.Random;

public class Comportamiento {

  static final String[] PISTA = {
    "..............M",
    "...#..#.......M",
    "...#..#....#..M",
    "........#..#..M",
    "........#.....M"
  };
  static final int FILAS = PISTA.length;
  static final int COLS = PISTA[0].length();
  static final int PAUSA = 600;

  public ListaSimple ruta = new ListaSimple();
  Random azar = new Random();
  int fila, col;
  Nodo siguiente;


  public void reiniciar() {
    fila = 2;
    col = 0;
    siguiente = ruta.cab;
    dibujar('C', "Sale de la partida");
  }

  public boolean enMeta() {
    return col == COLS - 1;
  }

  public boolean avanzar() {
    if (PISTA[fila].charAt(col + 1) == '#') {
      return false;
    }
    col++;
    dibujar('C', "Avanza");
    return true;
  }

  public boolean cambiarCarril() {
    String decision;
    String origen;
    if (siguiente != null) {
      decision = siguiente.decision;
      siguiente = siguiente.sig;
      origen = "ruta guardada";
    } else { 
      decision = azar.nextBoolean() ? "ARRIBA" : "ABAJO";
      ruta.agregarFinal(new Nodo(col + 1, decision));
      origen = "por azar";
    }

    int nuevaFila = decision.equals("ARRIBA") ? fila - 1 : fila + 1;
    if (nuevaFila < 0 || nuevaFila >= FILAS || PISTA[nuevaFila].charAt(col + 1) == '#') {
      String contraria = decision.equals("ARRIBA") ? "ABAJO" : "ARRIBA";
      ruta.eliminarFinal();
      ruta.agregarFinal(new Nodo(col + 1, contraria));
      dibujar('X', "¡colisión: " + decision + " (" + origen + ")! Guarda " + contraria + " para el próximo intento");
      return false;
    }

    fila = nuevaFila;
    col++;
    dibujar('C', "Esquivado: " + decision + " (" + origen + ")");
    return true;
  }
  
  void dibujar(char carro, String mensaje) {
  System.out.println();
  for (int f = 0; f < FILAS; f++) {
    String linea = PISTA[f];
    if (f == fila) {
      linea = linea.substring(0, col) + carro + linea.substring(col + 1);
    }
    System.out.println(linea);
  }
  System.out.println(mensaje);

  try {
    Thread.sleep(PAUSA);
  } catch (InterruptedException e) {
    System.out.println("Pausa interrumpida");
  }
}
}

