package com.mycompany.fantasygame;

public class Creature {

    protected String name;
    protected int health;
    protected int attackPower;

    public Creature(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public void attack(Creature target) {
        target.takeDamage(this.attackPower);
    }

    public void takeDamage(int amount) {
        health = health - amount;
        if (health <= 0) {
            health = 0;
            System.out.println(name + " has been defeated.");
        }
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Attack Power: " + attackPower);
    }
}
