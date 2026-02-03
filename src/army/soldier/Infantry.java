package army.soldier;

public class Infantry extends Soldier {

    public Infantry(String name) {
        super(name, 100, 15);
    }

    @Override
    public int attack() {
        return attackPower;
    }
}
