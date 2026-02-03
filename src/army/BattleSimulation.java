package army;

import army.soldier.Archer;
import army.soldier.Infantry;
import army.soldier.Knight;

public class BattleSimulation {
    public static void main(String[] args) {
        Army army1 = new Army();
        Army army2 = new Army();

        army1.addSoldier(new Infantry("Infantry A1"));
        army1.addSoldier(new Archer("Archer A1"));
        army1.addSoldier(new Knight("Knight A1"));

        army2.addSoldier(new Infantry("Infantry B1"));
        army2.addSoldier(new Archer("Archer B1"));
        army2.addSoldier(new Knight("Knight B1"));

        System.out.println("=== STATUS BEFORE FIGHT ===");

        System.out.println("\nArmy 1 status:");
        army1.printStatus();

        System.out.println("\nArmy 2 status:");
        army2.printStatus();

        System.out.println("\n--------------------------------------\n");

        int round = 1;

        while (army1.getAliveSoldiersCount() > 0 && army2.getAliveSoldiersCount() > 0) {
            System.out.println("=== ROUND " + round + " ===");

            army1.attack(army2);
            army2.attack(army1);

            System.out.println("\nArmy 1 status:");
            army1.printStatus();

            System.out.println("\nArmy 2 status:");
            army2.printStatus();

            System.out.println("\n--------------------------------------\n");

            round++;
        }

        if (army1.getAliveSoldiersCount() > 0) {
            System.out.println("Army 1 wins!");
        } else {
            System.out.println("Army 2 wins!");
        }
    }
}
