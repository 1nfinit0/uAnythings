public class Nodo {

  public int columna;
  public String decision;
  Nodo sig;

  public Nodo() {
    sig = null;
  }

  public Nodo(int columna, String decision) {
    this.columna = columna;
    this.decision = decision;
    this.sig = null;
  }

  @Override
  public String toString() {
    return "[col " + columna + ": " + decision + "]";
  }
}
