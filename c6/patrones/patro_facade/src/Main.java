public class Main {
  public static void main(String[] args) {
    HistoriaFacade historia = new HistoriaFacade("Paciente 0001");
    historia.imprimir();
    System.out.println("\n");

    LaboratorioFacade laboratorio = new LaboratorioFacade();
    laboratorio.administrarDosis();
    System.out.println("\n");

    FacturaFacade factura = new FacturaFacade();
    factura.facturar(99.9);
  }
}
