public class FacturaFacade {

  public MetodosHospital hospital = new MetodosHospital();

  public void facturar(double monto){
    hospital.logIn();
    hospital.facturar(monto);
    hospital.generarBoleta();
    hospital.logOut();
 }
}
