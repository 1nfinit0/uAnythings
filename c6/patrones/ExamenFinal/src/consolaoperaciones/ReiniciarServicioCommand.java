package consolaoperaciones;

public class ReiniciarServicioCommand implements ComandoOperacion {

  private final Servidor servidor;

  public ReiniciarServicioCommand(Servidor servidor) {
    this.servidor = servidor;
  }

  @Override
  public void execute() {
    servidor.reiniciarServicio();
  }
}
