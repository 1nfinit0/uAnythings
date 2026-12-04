package decorator;

public class SpeedDecorator extends WarriorDecorator {

  public SpeedDecorator(Warrior warrior) {
    super(warrior);
  }

  @Override
  public String attack() {
    return warrior.attack() + " + velocidad";
  }
}
