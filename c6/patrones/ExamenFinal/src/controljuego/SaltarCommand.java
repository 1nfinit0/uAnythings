package controljuego;

public class SaltarCommand implements Command {

  private final Personaje personaje;

  public SaltarCommand(Personaje personaje) {
    this.personaje = personaje;
  }

  @Override
  public void ejecutar() {
    personaje.saltar();
  }
}
