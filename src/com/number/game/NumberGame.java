package com.number.game;

import java.util.Scanner;
import java.util.Random;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int maxRange = 100;        // Range of numbers (1–100)
        int maxAttempts = 7;       // Limit attempts per round
        int roundsWon = 0;         // Track rounds won
        int totalRounds = 0;       // Track total rounds played

        System.out.println("🎮 Welcome to the Number Guessing Game!");
        System.out.println("Guess the number between 1 and " + maxRange);

        boolean playAgain = true;

        while (playAgain) {
            int numberToGuess = rand.nextInt(maxRange) + 1;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n--- New Round Started ---");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;

                if (userGuess == numberToGuess) {
                    System.out.println("✅ Correct! You guessed the number in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    roundsWon++;
                    break;
                } else if (userGuess > numberToGuess) {
                    System.out.println("📈 Too high! Try again.");
                } else {
                    System.out.println("📉 Too low! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ Out of attempts! The correct number was: " + numberToGuess);
            }

            totalRounds++;
            System.out.println("Your current score: " + roundsWon + " / " + totalRounds + " rounds won.");

            // Ask if user wants to play again
            System.out.print("Do you want to play another round? (yes/no): ");
            String response = sc.next().toLowerCase();
            playAgain = response.equals("yes");
        }

        System.out.println("\n🎯 Game Over! Final Score: " + roundsWon + " / " + totalRounds);
        sc.close();
    }
}

