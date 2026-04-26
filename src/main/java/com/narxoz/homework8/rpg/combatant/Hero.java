package com.narxoz.rpg.combatant;

import com.narxoz.rpg.state.HeroState;
import com.narxoz.rpg.state.NormalState;

public class Hero {
    private String name;
    private int maxHp;
    private int currentHp;
    private int baseDamage;
    private HeroState state;

    public Hero(String name, int maxHp, int baseDamage) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.baseDamage = baseDamage;
        this.state = new NormalState();
    }

    public String getName() {
        return name;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public HeroState getState() {
        return state;
    }

    public void setState(HeroState state) {
        System.out.println(name + " state changed: " + this.state.getStateName() + " -> " + state.getStateName());
        this.state = state;
    }

    public void takeDamage(int damage) {
        double modifiedDamage = state.modifyDamageTaken(damage, this);
        int actualDamage = (int)modifiedDamage;
        currentHp -= actualDamage;
        if (currentHp < 0) currentHp = 0;
        System.out.println(name + " takes " + actualDamage + " damage! HP: " + currentHp + "/" + maxHp);

        if (currentHp <= maxHp * 0.3 && !(state instanceof com.narxoz.rpg.state.RageState)) {
            setState(new com.narxoz.rpg.state.RageState());
            System.out.println(name + " enters RAGE mode!");
        }
    }

    public int attack() {
        double damage = state.modifyDamageDealt(baseDamage, this);
        System.out.println(name + " (" + state.getStateName() + ") attacks for " + (int)damage + " damage!");
        return (int)damage;
    }

    public void endTurn() {
        state.onTurnEnd(this);
    }

    public void heal(int amount) {
        currentHp += amount;
        if (currentHp > maxHp) currentHp = maxHp;
        System.out.println(name + " heals for " + amount + "! HP: " + currentHp + "/" + maxHp);
    }

    public boolean isAlive() {
        return currentHp > 0;
    }
}