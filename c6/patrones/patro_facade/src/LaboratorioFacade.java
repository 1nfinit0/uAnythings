public class LaboratorioFacade {

  MetodosHospital hospital = new MetodosHospital();

  public LaboratorioFacade() {
  }

  public void administrarDosis(){
    hospital.logIn();
    hospital.administrarDosis();
    hospital.registrarEnHistoria();
    hospital.imprimirHistoria();
    hospital.logOut();
  }
}
