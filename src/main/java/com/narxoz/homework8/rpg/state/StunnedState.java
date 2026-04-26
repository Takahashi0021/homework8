package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public class StunnedState implements HeroState {
    private int duration = 2;
    private int turnsElapsed = 0;

    @Override
    public double modifyDamageDealt(double damage, Hero hero) {
        return 0;
    }

    @Override
    public double modifyDamageTaken(double damage, Hero hero) {
        return damage * 1.5;
    }

    @Override
    public void onTurnEnd(Hero hero) {
        turnsElapsed++;

        if (turnsElapsed >= duration) {
            hero.setState(new NormalState());
            System.out.println(hero.getName() + " recovers from stun!");
        }
    }

    @Override
    public String getStateName() {
        return "Stunned (" + (duration - turnsElapsed) + " turns remaining)";
    }
}