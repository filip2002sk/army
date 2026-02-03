package army;

import army.soldier.Soldier;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Army {
    private List<Soldier> soldiers;

    public Army() {
        soldiers = new ArrayList<>();
    }

    public void addSoldier(Soldier soldier) {
        soldiers.add(soldier);
    }

    public int getAliveSoldiersCount() {
        int count = 0;

        for (Soldier s : soldiers) {
            if (s.isAlive()) {
                count++;
            }
        }

        return count;
    }

    public int getTotalAttackPower() {
        int total = 0;

        for (Soldier s : soldiers) {
            if (s.isAlive()) {
                total += s.getAttackPower();
            }
        }

        return total;
    }

    public void removeDeadSoldiers() {
        Iterator<Soldier> iterator = soldiers.iterator();

        while (iterator.hasNext()) {
            if (!iterator.next().isAlive()) {
                iterator.remove();
            }
        }
    }

    public void attack(Army enemyArmy) {
        for (Soldier attacker : soldiers) {
            if (!attacker.isAlive() || enemyArmy.soldiers.isEmpty()) {
                continue;
            }

            Soldier target = enemyArmy.getRandomAliveSoldier();
            if (target != null) {
                int damage = attacker.attack();
                target.takeDamage(damage);
            }
        }

        enemyArmy.removeDeadSoldiers();
    }

    public void printStatus() {
        for (Soldier s : soldiers) {
            System.out.println(s.getStatus());
        }
    }

    private Soldier getRandomAliveSoldier() {
        List<Soldier> alive = new ArrayList<>();

        for (Soldier s : soldiers) {
            if (s.isAlive()) {
                alive.add(s);
            }
        }

        if (alive.isEmpty()) {
            return null;
        }

        int index = (int) (Math.random() * alive.size());
        return alive.get(index);
    }
}
