import java.util.Random;
import java.util.Scanner;

/**
 * Number Guessing Game
 * The computer picks a random number between 1 and 100.
 * The player has to guess it with hints.
 *
 * @author Gulshan Kumar
 */
public class GuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int userGuess = 0;
        int attempts = 0;

        System.out.println("==================================");
        System.out.println("   WELCOME TO NUMBER GUESSING GAME");
        System.out.println("==================================");
        System.out.println("I have picked a number between 1 and 100.");
        System.out.println("Can you guess it?\n");

        while (userGuess != secretNumber) {
            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();
            attempts++;

            if (userGuess < secretNumber) {
                System.out.println("Too low! Try a higher number.\n");
            } else if (userGuess > secretNumber) {
                System.out.println("Too high! Try a lower number.\n");
            } else {
                System.out.println("----------------------------------");
                System.out.println("Congratulations! You guessed it!");
                System.out.println("Number was: " + secretNumber);
                System.out.println("Total attempts: " + attempts);
                System.out.println("----------------------------------");
            }
        }

        scanner.close();
    }
}