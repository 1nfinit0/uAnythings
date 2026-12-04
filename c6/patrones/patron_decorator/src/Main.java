public class Main {

    public static void main(String[] args) {

        Monedero monedero = new Monedero();
        System.out.println("Saldo inicial: " + monedero.getSaldo());

        Recibir recibir = new Recibir(monedero, 100);
        System.out.println("Saldo después de recibir 100: " + monedero.getSaldo());

        Recibir recibir2 = new Recibir(monedero, 50);
        System.out.println("Saldo después de recibir 50: " + monedero.getSaldo());
        
    }
}
