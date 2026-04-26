package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.state.PoisonedState;
import com.narxoz.rpg.state.StunnedState;
import java.util.Random;

public class TrapFloor extends TowerFloor {
    private Random random = new Random();

    public TrapFloor(int floorNumber) {
        super(floorNumber);
    }

    @Override
    protected void announce() {
        System.out.println("You enter a trapped corridor!");
        System.out.println("The floor is filled with deadly traps...");
    }

    @Override
    protected boolean setup(Hero hero) {
        int trapType = random.nextInt(3);

        if (trapType == 0) {
            System.out.println("A dart trap hits you!");
            if (!(hero.getState() instanceof PoisonedState)) {
                hero.setState(new PoisonedState());
            }
            hero.takeDamage(10);
        } else if (trapType == 1) {
            System.out.println("A stunning trap activates!");
            hero.setState(new StunnedState());
        } else {
            System.out.println("A spike trap springs!");
            hero.takeDamage(20);
        }

        return hero.isAlive();
    }

    @Override
    protected boolean resolveChallenge(Hero hero) {
        System.out.println("You navigate through the traps carefully...");
        return hero.isAlive();
    }

    @Override
    protected int getExperienceReward() {
        return 30;
    }

    @Override
    protected void cleanup(Hero hero) {
        System.out.println("You escaped the trap floor!");
        super.cleanup(hero);
    }
}