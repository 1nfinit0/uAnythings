package controljuego;

public class RecuperarEnergiaCommand implements Command {

  private final Personaje personaje;

  public RecuperarEnergiaCommand(Personaje personaje) {
    this.personaje = personaje;
  }

  @Override
  public void ejecutar() {
    personaje.recuperarEnergia();
  }
}
