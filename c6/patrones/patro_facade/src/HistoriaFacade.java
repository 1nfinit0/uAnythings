public class HistoriaFacade {
  private String paciente;
  public MetodosHospital hospital = new MetodosHospital();

  public HistoriaFacade(String paciente) {
    this.paciente = paciente;
  }

  public void imprimir(){
    hospital.logIn();
    hospital.busquedaPaciente(paciente);
    hospital.imprimirHistoria();
    hospital.logOut();
  }
}
