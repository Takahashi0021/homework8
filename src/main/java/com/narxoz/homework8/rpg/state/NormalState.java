package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public class NormalState implements HeroState {
    @Override
    public double modifyDamageDealt(double damage, Hero hero) {
        return damage;
    }

    @Override
    public double modifyDamageTaken(double damage, Hero hero) {
        return damage;
    }

    @Override
    public void onTurnEnd(Hero hero) {
    }

    @Override
    public String getStateName() {
        return "Normal";
    }
}