package consolaoperaciones;

public class ConsolaOperaciones {

  private ComandoOperacion comando;

  public void setComando(ComandoOperacion comando) {
    this.comando = comando;
  }

  public void ejecutar() {
    comando.execute();
  }
}
