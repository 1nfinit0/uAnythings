public abstract class DecoradorTransacciones implements Transacciones{

  protected Monedero monedero;

  public DecoradorTransacciones(Monedero monedero) {
    this.monedero = monedero;
  }

  @Override
  public double getSaldo() {
    return monedero.getSaldo();
  }

  @Override
  public double setSaldo(double saldo) {
    return monedero.setSaldo(saldo);
  }

}
