package com.mycompany.fantasygame;

public class Phoenix extends Creature {

    private boolean hasRevived;

    public Phoenix(String name, int health, int attackPower) {
        super(name, health, attackPower);
        this.hasRevived = false;
    }

    @Override
    public void takeDamage(int amount) {
        health = health - amount;
        if (health <= 0) {
            if (hasRevived == false) {
                hasRevived = true;
                health = 50;
                System.out.println(name + " has been defeated but revives with 50 health!");
            } else {
                health = 0;
                System.out.println(name + " has been defeated and cannot revive again.");
            }
        }
    }
}
