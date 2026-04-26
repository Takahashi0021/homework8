package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public class BossFloor extends TowerFloor {
    private Monster boss;

    public BossFloor(int floorNumber) {
        super(floorNumber);
        this.boss = new Monster("Shadow Lord", 100 + floorNumber * 5, 20 + floorNumber * 2, 200);
    }

    @Override
    protected void announce() {
        System.out.println("!!! BOSS FLOOR !!!");
        System.out.println("The mighty " + boss.getName() + " awaits you!");
    }

    @Override
    protected boolean setup(Hero hero) {
        System.out.println("You prepare for the ultimate battle...");
        if (hero.getCurrentHp() < hero.getMaxHp() * 0.5) {
            System.out.println("You drink a potion before the fight!");
            hero.heal(30);
        }
        return true;
    }

    @Override
    protected boolean resolveChallenge(Hero hero) {
        return fightMonster(hero, boss);
    }

    @Override
    protected int getExperienceReward() {
        return boss.getExperience();
    }

    @Override
    protected void awardLoot(Hero hero) {
        super.awardLoot(hero);
        System.out.println("You found the floor's treasure!");
        hero.heal(50);
    }
}