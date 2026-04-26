package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public abstract class TowerFloor {
    protected int floorNumber;

    public TowerFloor(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public final FloorResult explore(Hero hero) {
        System.out.println("\n========== FLOOR " + floorNumber + " ==========");

        announce();

        if (!setup(hero)) {
            System.out.println("Failed to setup floor!");
            return new FloorResult(false, false, 0);
        }

        boolean success = resolveChallenge(hero);

        if (success) {
            awardLoot(hero);
        }

        cleanup(hero);

        System.out.println("=========================================\n");

        return new FloorResult(success, false, success ? getExperienceReward() : 0);
    }

    protected abstract void announce();
    protected abstract boolean setup(Hero hero);
    protected abstract boolean resolveChallenge(Hero hero);
    protected abstract int getExperienceReward();

    protected void awardLoot(Hero hero) {
        System.out.println("Floor " + floorNumber + " cleared! Gained " + getExperienceReward() + " XP!");
    }

    protected void cleanup(Hero hero) {
        hero.endTurn();
    }

    protected boolean fightMonster(Hero hero, Monster monster) {
        System.out.println("\nFIGHT: " + hero.getName() + " vs " + monster.getName());

        while (hero.isAlive() && monster.isAlive()) {
            int heroDamage = hero.attack();
            monster.takeDamage(heroDamage);

            if (!monster.isAlive()) {
                System.out.println(monster.getName() + " defeated!");
                return true;
            }

            int monsterDamage = monster.attack();
            hero.takeDamage(monsterDamage);
        }

        return monster.isAlive() ? false : true;
    }
}