package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public interface HeroState {
    double modifyDamageDealt(double damage, Hero hero);
    double modifyDamageTaken(double damage, Hero hero);
    void onTurnEnd(Hero hero);
    String getStateName();
}