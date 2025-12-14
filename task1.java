import java.util.Random;
import java.util.Scanner;

public class task1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        
final int maxattempts = 10;
        System.out.println(" Welcome to the Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100.");

        boolean play = true;

        int roundsPlayed = 0;
        int roundsWon = 0;
        while (play) {
            int numberToGuess = r.nextInt(100) + 1;
            int attempts = 0;
            roundsPlayed++;

            System.out.println("\n--- Round " + roundsPlayed + " ---");
            System.out.println("You have " + maxattempts + " attempts.");

            while (attempts < maxattempts) {
                System.out.print("Enter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.next(); 
                    continue;
                }

                int guess = sc.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println(" Correct! You guessed the number in " + attempts + " attempts.");
                    roundsWon++;
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println(" Too low!");
                } else {
                    System.out.println(" Too high!");
                }

                System.out.println("Attempts left: " + (maxattempts - attempts));
            }

            if (attempts == maxattempts) {
                System.out.println("You've used all attempts. The number is: " + numberToGuess);
            }

            System.out.print("\nDo you want to play again? (y/n): ");
            play = sc.next().equalsIgnoreCase("y");
        }

       
        System.out.println("Rounds played: " + roundsPlayed);
        System.out.println("Rounds won: " + roundsWon);

    }
}
