package army.soldier;

public abstract class Soldier {
    protected String name;
    protected int health;
    protected int attackPower;

    public Soldier(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public String getStatus() {
        return name + " | HP: " + health + " | " + (isAlive() ? "ALIVE" : "DEAD");
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public abstract int attack();
}
