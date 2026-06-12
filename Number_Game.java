import java.util.Random;
import java.util.Scanner;

public class Number_Game{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        boolean playAgain = true;

        while (playAgain) {
            int targetNumber = random.nextInt(100) + 1;
            int maxAttempts = 10;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n=== Number Game ===");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == targetNumber) {
                    guessedCorrectly = true;
                    int roundScore = (maxAttempts - attempts + 1) * 10;
                    totalScore += roundScore;

                    System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                    System.out.println("Round Score: " + roundScore);
                    break;
                } else if (guess < targetNumber) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Too High!");
                }

                System.out.println("Attempts Left: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("Game Over! The number was " + targetNumber);
            }

            System.out.println("Total Score: " + totalScore);

            System.out.print("Do you want to play another round? (yes/no): ");
            String choice = sc.next().toLowerCase();

            playAgain = choice.equals("yes") || choice.equals("y");
        }

        System.out.println("\nFinal Score: " + totalScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}