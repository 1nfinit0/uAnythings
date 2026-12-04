public class Incidencias {

	private EstadoIncidencia estadoActual;

	public Incidencias() {
		this.estadoActual = new EstadoRegistrada();
	}
	public void avanzar() {
		estadoActual.avanzar(this);
	}
	public void reabrir() {
		estadoActual.reabrir(this);
	}
	public String getEstado() {
		return estadoActual.nombre();
	}

	void cambiarEstado(EstadoIncidencia nuevoEstado) {
		String estadoAnterior = estadoActual.nombre();
		this.estadoActual = nuevoEstado;
		System.out.println("Transicion: " + estadoAnterior + " -> " + this.estadoActual.nombre());
	}
}

interface EstadoIncidencia {

	void avanzar(Incidencias incidencia);

	void reabrir(Incidencias incidencia);

	String nombre();
}

class EstadoRegistrada implements EstadoIncidencia {

	@Override
	public void avanzar(Incidencias incidencia) {
		System.out.println("Incidencia asignada al personal");
		incidencia.cambiarEstado(new EstadoEnAtencion());
	}

	@Override
	public void reabrir(Incidencias incidencia) {
		System.out.println("Inválido");
	}

	@Override
	public String nombre() {
		return "REGISTRADA";
	}
}

class EstadoEnAtencion implements EstadoIncidencia {

	@Override
	public void avanzar(Incidencias incidencia) {
		System.out.println("Incidencia resuelta");
		incidencia.cambiarEstado(new EstadoResuelta());
	}

	@Override
	public void reabrir(Incidencias incidencia) {
		System.out.println("Inválido, ya está en operaición");
	}

	@Override
	public String nombre() {
		return "EN ATENCION";
	}
}

class EstadoResuelta implements EstadoIncidencia {

	@Override
	public void avanzar(Incidencias incidencia) {
		System.out.println("Incidencia cerrada");
		incidencia.cambiarEstado(new EstadoCerrada());
	}

	@Override
	public void reabrir(Incidencias incidencia) {
		System.out.println("Incidencia reabierta");
		incidencia.cambiarEstado(new EstadoEnAtencion());
	}

	@Override
	public String nombre() {
		return "RESUELTA";
	}
}

class EstadoCerrada implements EstadoIncidencia {

	@Override
	public void avanzar(Incidencias incidencia) {
		System.out.println("La incidencia ya esta cerrada");
	}

	@Override
	public void reabrir(Incidencias incidencia) {
		// System.out.println("Opción Inválida.");
    System.out.println("Incidencia reabierta.");
    incidencia.cambiarEstado(new EstadoEnAtencion());
	}

	@Override
	public String nombre() {
		return "CERRADA";
	}
}
