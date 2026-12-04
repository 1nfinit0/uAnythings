public class Recibir extends DecoradorTransacciones{

    public Recibir(Monedero monedero, double monto) {
        super(monedero);
        double saldoActual = monedero.getSaldo();
        double nuevoSaldo = saldoActual + monto;
        monedero.setSaldo(nuevoSaldo);
    }
}
