package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.floor.*;
import com.narxoz.rpg.tower.TowerRunResult;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero("Sir Arthur", 100, 20);

        System.out.println("Welcome to the Haunted Tower!");
        System.out.println("Hero: " + hero.getName() + " (HP: " + hero.getCurrentHp() + ", Damage: " + hero.getBaseDamage() + ")");

        TowerRunResult result = runTower(hero, 10);

        System.out.println("\n========== TOWER RUN COMPLETE ==========");
        if (result.isSuccess()) {
            System.out.println("Congratulations! You conquered the tower!");
        } else {
            System.out.println("Your journey ends here...");
        }
        System.out.println("Floors cleared: " + result.getFloorsCleared());
        System.out.println("Total XP gained: " + result.getTotalExperience());
        System.out.println("=========================================");
    }

    private static TowerRunResult runTower(Hero hero, int totalFloors) {
        List<TowerFloor> floors = generateFloors(totalFloors);
        int floorsCleared = 0;
        int totalExperience = 0;

        for (TowerFloor floor : floors) {
            if (!hero.isAlive()) {
                System.out.println("\n" + hero.getName() + " has fallen!");
                break;
            }

            FloorResult result = floor.explore(hero);

            if (result.isSuccess()) {
                floorsCleared++;
                totalExperience += result.getExperienceGained();
            } else {
                System.out.println("Failed to clear floor " + (floorsCleared + 1));
                break;
            }
        }

        boolean conqueredAll = floorsCleared == totalFloors && hero.isAlive();
        return new TowerRunResult(conqueredAll, floorsCleared, totalExperience);
    }

    private static List<TowerFloor> generateFloors(int totalFloors) {
        List<TowerFloor> floors = new ArrayList<>();

        for (int i = 1; i <= totalFloors; i++) {
            if (i == totalFloors) {
                floors.add(new BossFloor(i));
            } else if (i % 3 == 0) {
                floors.add(new PuzzleFloor(i));
            } else if (i % 4 == 0) {
                floors.add(new TrapFloor(i));
            } else {
                floors.add(new CombatFloor(i));
            }
        }

        return floors;
    }
}