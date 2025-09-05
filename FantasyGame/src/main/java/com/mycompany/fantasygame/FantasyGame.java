package com.mycompany.fantasygame;

public class FantasyGame {

    public static void main(String[] args) {
        Dragon dragon = new Dragon("Smaug", 200, 30, 20);
        Phoenix phoenix = new Phoenix("Fawkes", 150, 25);

        dragon.displayInfo();
        System.out.println("");
        phoenix.displayInfo();
        System.out.println("");

        System.out.println("Battle Start!");
        dragon.roar();

        while (dragon.health > 0) {
            if (phoenix.health > 0) {
                dragon.attack(phoenix);
                if (phoenix.health > 0) {
                    phoenix.attack(dragon);
                }
            } else {
                break;
            }
            System.out.println("");
        }

        System.out.println("Final Stats:");
        dragon.displayInfo();
        System.out.println("");
        phoenix.displayInfo();
    }
}
