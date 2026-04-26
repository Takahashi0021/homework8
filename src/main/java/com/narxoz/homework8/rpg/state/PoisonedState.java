package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public class PoisonedState implements HeroState {
    private int duration = 3;
    private int turnsElapsed = 0;

    @Override
    public double modifyDamageDealt(double damage, Hero hero) {
        return damage * 0.7;
    }

    @Override
    public double modifyDamageTaken(double damage, Hero hero) {
        return damage;
    }

    @Override
    public void onTurnEnd(Hero hero) {
        turnsElapsed++;
        int poisonDamage = (int)(hero.getMaxHp() * 0.1);
        hero.takeDamage(poisonDamage);
        System.out.println(hero.getName() + " takes " + poisonDamage + " poison damage!");

        if (turnsElapsed >= duration) {
            hero.setState(new NormalState());
            System.out.println(hero.getName() + " is no longer poisoned!");
        }
    }

    @Override
    public String getStateName() {
        return "Poisoned (" + (duration - turnsElapsed) + " turns remaining)";
    }
}