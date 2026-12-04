package consolaoperaciones;

public class Servidor {

  public void ejecutarBackup() {
    System.out.println("Backup ejecutado");
  }

  public void reiniciarServicio() {
    System.out.println("Servicio reiniciado");
  }

  public void bloquearUsuario(String usuario) {
    System.out.println("Usuario bloqueado: " + usuario);
  }
}
