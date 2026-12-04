package controljuego;

public class ControlJuego {

	private Command comando;
	public void setComando(Command comando) {
		this.comando = comando;
	}
	public void presionarBoton() {
		comando.ejecutar();
	}
}
