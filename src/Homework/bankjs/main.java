package Homework.bankjs;

import java.util.Scanner;

public class main {

    // account info
    static String name = "Aktan";
    static int balance = 1000;
    static int negativeLimit = 200;
    static String password = "888vkv";
    static int wrongTries = 0;
    static boolean locked = false;
    static Scanner scanner = new Scanner(System.in);

    // method to check password (step 3 + step 5)
    static boolean checkPassword() {
        System.out.print("Enter password: ");
        String input = scanner.next();
        if (input.equals(password)) {
            wrongTries = 0;
            return true;
        } else {
            wrongTries++;
            System.out.println("Denied, password is wrong!");
            if (wrongTries >= 3) {
                locked = true;
                System.out.println("Someone is trying to open your account! Account is locked.");
            }
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println("Welcome to your bank account, " + name + "!");

        while (true) {
            System.out.println("Your current balance is " + balance);

            if (locked) {
                System.out.println("Your account is locked. Please call the bank.");
                break;
            }

            System.out.println("Type");
            System.out.println("1 - for Withdrawal");
            System.out.println("2 - for Deposit");
            System.out.println("3 - for Transfer");
            System.out.println("4 - to quit");
            System.out.print("Your choice? ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("How much do you wanna withdraw? ");
                int amount = scanner.nextInt();
                if (balance - amount < -negativeLimit) {
                    System.out.println("Not allowed, your negative limit is -" + negativeLimit);
                } else if (checkPassword()) {
                    balance = balance - amount;
                }
            } else if (choice == 2) {
                System.out.print("How much do you wanna deposit? ");
                int amount = scanner.nextInt();
                if (checkPassword()) {
                    balance = balance + amount;
                }
            } else if (choice == 3) {
                System.out.print("How much do you wanna transfer? ");
                int amount = scanner.nextInt();
                System.out.print("Transfer to whom? ");
                String person = scanner.next();
                if (balance - amount < -negativeLimit) {
                    System.out.println("Not allowed, your negative limit is -" + negativeLimit);
                } else if (checkPassword()) {
                    balance = balance - amount;
                    System.out.println("You sent " + amount + " to " + person);
                }
            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Wrong choice, try again");
            }
        }
    }
}