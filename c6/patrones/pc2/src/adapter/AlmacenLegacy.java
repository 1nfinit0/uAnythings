package adapter;

public class AlmacenLegacy {

  public String obtenerProducto(String codigo) {
    if (codigo.equals("ALM-101")) {
      return "ALM-101;Monitor 24 pulgadas;18;729.90;A";
    }
    return "ALM-205;Teclado mecanico;35;189.50";
  }
}
