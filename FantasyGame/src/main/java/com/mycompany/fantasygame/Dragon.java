package com.mycompany.fantasygame;

public class Dragon extends Creature {

    private int firePower;

    public Dragon(String name, int health, int attackPower, int firePower) {
        super(name, health, attackPower);
        this.firePower = firePower;
    }

    @Override
    public void attack(Creature target) {
        super.attack(target);
        target.takeDamage(firePower);
        System.out.println(name + " attacks " + target.name + " with fire for " + firePower + " extra damage.");
    }

    public void roar() {
        System.out.println(name + " roars fiercely!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Fire Power: " + firePower);
    }
}
