package chapter1_challenge_1_3;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Chapter1_Challenge_1_3 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Random rand = new Random();
            int health = 100;
            
            for (int room = 1; room <= 5; room++) {
                System.out.println("Entering room " + room + "...");
                int event = rand.nextInt(3) + 1;
                
                switch (event) {
                    case 1: // Trap
                        health -= 20;
                        System.out.println("A trap sprung! Health is now " + health + ".");
                        break;
                        
                    case 2: // Healing potion
                        health += 15;
                        if (health > 100) {
                            System.out.println("You found a healing potion! Health is now " + health + " -> capped to 100.");
                            health = 100;
                        } else {
                            System.out.println("You found a healing potion! Health is now " + health + ".");
                        }
                        break;
                        
                    case 3: // Monster
                        System.out.println("A monster appears!");
                        int monsterNumber = rand.nextInt(5) + 1;
                        int guess = 0;
                        boolean validInput;
                        
                        do {
                            System.out.print("Guess a number (1-5) to defeat it: ");
                            validInput = true;
                            try {
                                guess = scanner.nextInt();
                                if (guess < 1 || guess > 5) {
                                    System.out.println("Please enter a number between 1 and 5.");
                                    validInput = false;
                                } else if (guess != monsterNumber) {
                                    System.out.println("Wrong! Try again.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input! Please enter a number.");
                                scanner.next(); // Clear invalid input
                                validInput = false;
                            }
                        } while (guess != monsterNumber || !validInput);
                        
                        System.out.println("You defeated the monster!");
                        break;
                        
                    default:
                        System.out.println("Unknown event occurred.");
                        break;
                }
                
                if (health <= 0) {
                    System.out.println("You have been defeated in room " + room + ".");
                    break;
                }
            }
            
            if (health > 0) {
                System.out.println("You cleared the dungeon! Victorious with " + health + " health!");
            }
        }
    }
}
