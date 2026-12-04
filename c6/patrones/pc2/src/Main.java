import decorator.*;
import adapter.*;

public class Main {

    public static void main(String[] args) {
      
        System.out.println("Guerrero base---------------------");
        Warrior baseWarrior = new Warrior();
        System.out.println(baseWarrior.attack());

        System.out.println("Guerrero con escudo----------------");
        Warrior shieldedWarrior = new ShieldDecorator(baseWarrior);
        System.out.println(shieldedWarrior.attack());

        System.out.println("Guerrero con escudo y fuego---------");
        Warrior fireShieldedWarrior = new FireDecorator(shieldedWarrior);
        System.out.println(fireShieldedWarrior.attack());
      
         
         AlmacenLegacy almacen = new AlmacenLegacy();
         InventarioActual inventario = new InventarioActual();
         InventarioTarget adapter = new AlmacenAdapter(almacen, inventario);

         adapter.importarProducto("ALM-105");
    }
}
