package consolaoperaciones;

public class BackupCommand implements ComandoOperacion {

  private final Servidor servidor;

  public BackupCommand(Servidor servidor) {
    this.servidor = servidor;
  }

  @Override
  public void execute() {
    servidor.ejecutarBackup();
  }
}
