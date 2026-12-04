package decorator;

public abstract class WarriorDecorator extends Warrior {

  protected Warrior warrior;

  public WarriorDecorator(Warrior warrior) {
    this.warrior = warrior;
  }

  @Override
  public String attack() {
    return warrior.attack();
  }
}
