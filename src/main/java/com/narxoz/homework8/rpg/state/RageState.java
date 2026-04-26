package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public class RageState implements HeroState {
    @Override
    public double modifyDamageDealt(double damage, Hero hero) {
        return damage * 2.0;
    }

    @Override
    public double modifyDamageTaken(double damage, Hero hero) {
        return damage;
    }

    @Override
    public void onTurnEnd(Hero hero) {
        if (hero.getCurrentHp() > hero.getMaxHp() * 0.3) {
            hero.setState(new NormalState());
            System.out.println(hero.getName() + "'s rage subsides!");
        }
    }

    @Override
    public String getStateName() {
        return "Rage";
    }
}