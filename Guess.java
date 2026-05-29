import java.util.*;

public class Guess {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char playAgain;

        do {
            System.out.println("===== NUMBER GUESSING GAME =====");
            System.out.println("1. Easy (1-50, 10 chances)");
            System.out.println("2. Medium (1-100, 5 chances)");
            System.out.println("3. Hard (1-500, 3 chances)");
            System.out.print("Choose Difficulty: ");

            int level = sc.nextInt();

            int maxNum = 100;
            int chances = 5;

            switch (level) {
                case 1:
                    maxNum = 50;
                    chances = 10;
                    break;

                case 2:
                    maxNum = 100;
                    chances = 5;
                    break;

                case 3:
                    maxNum = 500;
                    chances = 3;
                    break;

                default:
                    System.out.println("Invalid level! Medium selected.");
            }

            int ogNum = (int) (Math.random() * maxNum) + 1;
            int scr = 100;

            ArrayList<Integer> history = new ArrayList<>();

            long startTime = System.currentTimeMillis();

            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and " + maxNum);

            for (int i = 1; i <= chances; i++) {

                System.out.println("\nYour Attempts Left: " + (chances - i + 1));
                System.out.print("Enter your guess: ");

                int guess = sc.nextInt();

                history.add(guess);

                if (guess == ogNum) {

                    long endTime = System.currentTimeMillis();

                    System.out.println("\nCongratulations!");
                    System.out.println("You guessed the correct number.");

                    System.out.println("Score: " + scr);
                    System.out.println("Your Attempts Used: " + i);

                    System.out.println("Time Taken to find the  OG NUM is " +ogNum+ " -> " + ((endTime - startTime) / 1000)+  " seconds");

                    guessed = true;
                    break;
                }

                else if (guess < ogNum) {
                    System.out.println("The number is GREATER than your guess.");
                }

                else {
                    System.out.println("The number is LESS than your guess.");
                }

                scr -= 20;
            }

            if (!guessed) {
                System.out.println("\n Game Over!");
                System.out.println("The correct number was: " + ogNum);
            }

            System.out.println("Your Guess History: " + history);

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().toUpperCase().charAt(0);

            System.out.println();

        } while (playAgain == 'Y');

        System.out.println("Thanks for playing!");
        sc.close();
    }
}