package consolaoperaciones;

public class BloquearUsuarioCommand implements ComandoOperacion {

  private final Servidor servidor;
  private final String usuario;

  public BloquearUsuarioCommand(Servidor servidor, String usuario) {
    this.servidor = servidor;
    this.usuario = usuario;
  }

  @Override
  public void execute() {
    servidor.bloquearUsuario(usuario);
  }
}
