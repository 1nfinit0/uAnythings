package adapter;

public class AlmacenAdapter implements InventarioTarget {

  private final AlmacenLegacy almacenLegacy;
  private final InventarioActual inventarioActual;

  public AlmacenAdapter(AlmacenLegacy almacenLegacy, InventarioActual inventarioActual) {
    this.almacenLegacy = almacenLegacy;
    this.inventarioActual = inventarioActual;
  }

  @Override
  public void importarProducto(String codigo) {
    String registro = almacenLegacy.obtenerProducto(codigo);
    String[] campos = registro.split(";");

    if (campos.length != 4) {
      System.out.println("Formato inválido: "+campos);
    } else {
      String codigoProducto = campos[0];
      String descripcion = campos[1];
      int stock = Integer.parseInt(campos[2]);
      double precioUnitario = Double.parseDouble(campos[3]);

      inventarioActual.registrarProducto(codigoProducto, descripcion, stock, precioUnitario);
    }
  }
}
