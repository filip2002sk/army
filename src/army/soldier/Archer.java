package army.soldier;

public class Archer extends Soldier {
    private int accuracy;

    public Archer(String name) {
        super(name, 70, 20);
        this.accuracy = 80;
    }

    @Override
    public int attack() {
        int chance = (int) (Math.random() * 100);
        if (chance < accuracy) {
            return attackPower;
        }

        return 0; // missed
    }
}
