import controljuego.AtacarCommand;
import controljuego.ControlJuego;
import controljuego.Personaje;
import controljuego.RecuperarEnergiaCommand;
import controljuego.SaltarCommand;
import controljuego.TreparCommand;
import consolaoperaciones.BackupCommand;
import consolaoperaciones.BloquearUsuarioCommand;
import consolaoperaciones.ConsolaOperaciones;
import consolaoperaciones.ReiniciarServicioCommand;
import consolaoperaciones.Servidor;

public class Main {

    public static void main(String[] args) {
        // Incidencias incidencia = new Incidencias();
        // System.out.println("Estado inicial: " + incidencia.getEstado());
        // incidencia.avanzar();
        // incidencia.avanzar();
        // incidencia.reabrir();
        // incidencia.avanzar();
        // incidencia.avanzar();
        // System.out.println("Estado final: " + incidencia.getEstado());
        // incidencia.reabrir();

        // Personaje personaje = new Personaje();
        // ControlJuego control = new ControlJuego();
        //
        // control.setComando(new AtacarCommand(personaje));
        // control.presionarBoton();
        //
        // control.setComando(new SaltarCommand(personaje));
        // control.presionarBoton();
        //
        // control.setComando(new RecuperarEnergiaCommand(personaje));
        // control.presionarBoton();
        //
        // control.setComando(new TreparCommand(personaje));
        // control.presionarBoton();

        Servidor servidor = new Servidor();
        ConsolaOperaciones consola = new ConsolaOperaciones();

        consola.setComando(new BackupCommand(servidor));
        consola.ejecutar();

        consola.setComando(new ReiniciarServicioCommand(servidor));
        consola.ejecutar();

        consola.setComando(new BloquearUsuarioCommand(servidor, "Luis"));
        consola.ejecutar();
    }
}
