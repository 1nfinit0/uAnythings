public class MetodosHospital {

  public MetodosHospital() {
  }

  public void logIn(){
    System.out.println("Login al sistema");
  }

  public void busquedaPaciente(String nombre){
    System.out.println("Buscando al paciente: " + nombre);
  }
  
public void imprimirHistoria(){
    System.out.println("Imprimiendo historia del paciente");
  }

  public void administrarDosis(){
    System.out.println("Administrando dosis de medicamento");
  }

  public void registrarEnHistoria(){
    System.out.println("Registrando en historia clínica");
  }

  public void facturar(double monto){
    System.out.println("Agregando importe: " + monto);
  }

  public void generarBoleta(){
    System.out.println("Generando boleta");
  }

  public void logOut(){
    System.out.println("Logout del sistema");
  }
}
