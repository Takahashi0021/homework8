package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public class CombatFloor extends TowerFloor {
    private Monster monster;

    public CombatFloor(int floorNumber) {
        super(floorNumber);
        int difficulty = 50 + floorNumber * 10;
        int monsterHp = 30 + floorNumber * 5;
        int monsterDamage = 8 + floorNumber * 2;
        this.monster = new Monster("Floor " + floorNumber + " Guardian", monsterHp, monsterDamage, difficulty);
    }

    @Override
    protected void announce() {
        System.out.println("You enter a combat floor!");
        System.out.println("A " + monster.getName() + " blocks your path!");
    }

    @Override
    protected boolean setup(Hero hero) {
        return true;
    }

    @Override
    protected boolean resolveChallenge(Hero hero) {
        return fightMonster(hero, monster);
    }

    @Override
    protected int getExperienceReward() {
        return monster.getExperience();
    }
}