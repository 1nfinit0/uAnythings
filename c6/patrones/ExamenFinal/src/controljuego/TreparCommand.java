package controljuego;

public class TreparCommand implements Command {

  private final Personaje personaje;

  public TreparCommand(Personaje personaje) {
    this.personaje = personaje;
  }

  @Override
  public void ejecutar() {
    personaje.trepar();
  }
}
