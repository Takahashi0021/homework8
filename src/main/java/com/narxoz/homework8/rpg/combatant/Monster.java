package com.narxoz.rpg.combatant;

public class Monster {
    private String name;
    private int hp;
    private int damage;
    private int experience;

    public Monster(String name, int hp, int damage, int experience) {
        this.name = name;
        this.hp = hp;
        this.damage = damage;
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getDamage() {
        return damage;
    }

    public int getExperience() {
        return experience;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
        System.out.println(name + " takes " + damage + " damage! HP: " + hp);
    }

    public int attack() {
        System.out.println(name + " attacks for " + damage + " damage!");
        return damage;
    }

    public boolean isAlive() {
        return hp > 0;
    }
}