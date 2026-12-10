package Homework.tamagochi;

import java.util.Random;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}

class Pet {
    String name;
    int hunger = 30;
    int energy = 70;
    int mood = 70;

    Pet(String name) {
        this.name = name;
    }

    int limit(int value) {
        if (value < 0) return 0;
        if (value > 100) return 100;
        return value;
    }

    void feed() {
        hunger = limit(hunger - 20);
        mood = limit(mood + 5);
        System.out.println(name + " ate some food. Yummy!");
    }

    void play() {
        mood = limit(mood + 20);
        hunger = limit(hunger + 10);
        energy = limit(energy - 15);
        System.out.println(name + " played with you and is happy!");
    }

    void sleep() {
        energy = limit(energy + 25);
        hunger = limit(hunger + 10);
        System.out.println(name + " had a good sleep. Zzz...");
    }

    void doNothing() {
        hunger = limit(hunger + 5);
        mood = limit(mood - 5);
        System.out.println(name + " is bored...");
    }

    void tick() {
        hunger = limit(hunger + 3);
        mood = limit(mood - 2);
        energy = limit(energy - 1);
    }

    boolean isAlive() {
        return hunger < 100 && energy > 0 && mood > 0;
    }

    void printStatus() {
        System.out.println();
        if (mood > 50) {
            System.out.println("  (=^ o ^=)");
        } else {
            System.out.println("  (=; _ ;=)");
        }
        System.out.println("Name: " + name);
        System.out.println("Hunger: " + hunger);
        System.out.println("Energy: " + energy);
        System.out.println("Mood: " + mood);
    }
}

class Game {
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    int turns = 0;

    int readNumber() {
        while (true) {
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.print("Please type a number: ");
            }
        }
    }

    void randomEvent(Pet pet) {
        int chance = random.nextInt(10);
        if (chance == 0) {
            pet.mood = pet.limit(pet.mood + 10);
            System.out.println("Event: " + pet.name + " found a toy! Mood +10");
        } else if (chance == 1) {
            pet.energy = pet.limit(pet.energy - 20);
            System.out.println("Event: " + pet.name + " got sick! Energy -20");
        }
    }

    void start() {
        System.out.println("Welcome to Tamagotchi!");
        System.out.print("Enter your pet's name: ");
        String name = scanner.nextLine();
        Pet pet = new Pet(name);

        while (pet.isAlive()) {
            pet.printStatus();
            System.out.println("1 - Feed");
            System.out.println("2 - Play");
            System.out.println("3 - Sleep");
            System.out.println("4 - Do nothing");
            System.out.println("5 - Exit");
            System.out.print("Your choice: ");
            int choice = readNumber();

            if (choice == 1) {
                pet.feed();
            } else if (choice == 2) {
                pet.play();
            } else if (choice == 3) {
                pet.sleep();
            } else if (choice == 4) {
                pet.doNothing();
            } else if (choice == 5) {
                System.out.println("Bye! " + pet.name + " will miss you.");
                System.out.println("Turns played: " + turns);
                return;
            } else {
                System.out.println("Wrong choice, try 1-5");
                continue;
            }

            pet.tick();
            randomEvent(pet);
            turns++;
        }

        System.out.println();
        System.out.println("  (x_x)");
        System.out.println(pet.name + " died... Game over.");
        System.out.println(pet.name + " lived for " + turns + " turns.");
    }
}