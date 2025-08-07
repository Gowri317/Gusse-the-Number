import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random rand = new Random();
        int num = rand.nextInt(100); // generates number between 0 and 99
        Scanner scanner = new Scanner(System.in);
        int guess = -1;

        while (guess != num) {
            System.out.print("Enter guessed number: ");
            guess = scanner.nextInt();

            if (guess == num) {
                System.out.println("You won!");
            } else if (guess > num) {
                System.out.println("The number is too high :)");
            } else {
                System.out.println("The number is too low :)");
            }
        }

        scanner.close();
    }
}