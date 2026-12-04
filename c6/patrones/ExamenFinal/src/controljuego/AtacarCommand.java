package controljuego;

public class AtacarCommand implements Command {

  private final Personaje personaje;

  public AtacarCommand(Personaje personaje) {
    this.personaje = personaje;
  }

  @Override
  public void ejecutar() {
    personaje.atacar();
  }
}
