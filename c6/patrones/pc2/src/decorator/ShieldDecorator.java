package decorator;

public class ShieldDecorator extends WarriorDecorator {

  public ShieldDecorator(Warrior warrior) {
    super(warrior);
  }

  @Override
  public String attack() {
    return warrior.attack() + " + escudo";
  }
}
