package decorator;

public class FireDecorator extends WarriorDecorator {

  public FireDecorator(Warrior warrior) {
    super(warrior);
  }

  @Override
  public String attack() {
   return warrior.attack() + " + fuego";
  }
}
