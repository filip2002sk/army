package army.soldier;

public class Knight extends Soldier {
    private int armor;

    public Knight(String name) {
        super(name, 150, 25);
        this.armor = 5;
    }

    @Override
    public void takeDamage(int damage) {
        int reducedDamage = damage - armor;
        if (reducedDamage < 0) {
            reducedDamage = 0;
        }

        super.takeDamage(reducedDamage);
    }

    @Override
    public int attack() {
        return attackPower;
    }
}
