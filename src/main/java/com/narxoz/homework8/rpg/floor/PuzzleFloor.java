package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import java.util.Random;

public class PuzzleFloor extends TowerFloor {
    private Random random = new Random();

    public PuzzleFloor(int floorNumber) {
        super(floorNumber);
    }

    @Override
    protected void announce() {
        System.out.println("You enter a puzzle floor!");
        System.out.println("You must solve a riddle to proceed...");
    }

    @Override
    protected boolean setup(Hero hero) {
        return true;
    }

    @Override
    protected boolean resolveChallenge(Hero hero) {
        boolean success = random.nextDouble() < 0.7;

        if (success) {
            System.out.println("You solved the puzzle!");
        } else {
            System.out.println("You failed the puzzle! Taking damage...");
            hero.takeDamage(15);
        }

        return success;
    }

    @Override
    protected int getExperienceReward() {
        return 40;
    }

    @Override
    protected void awardLoot(Hero hero) {
        super.awardLoot(hero);
        hero.heal(10);
        System.out.println("Found a health potion! +10 HP");
    }
}