import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter upper bound A: ");
        int A = sc.nextInt();
        int secret = 1 + (int) (Math.random() * A);
        int attempts = 0;

        System.out.println("Guess a number between 1 and " + A + " (EOF to quit):");
        while (sc.hasNextInt()) {
            int guess = sc.nextInt();
            attempts++;
            if (guess == secret) {
                System.out.println("You win! Attempts: " + attempts);
                break;
            } else if (guess < secret) {
                System.out.println("HIGHER");
            } else {
                System.out.println("LOWER");
            }
        }
        sc.close();
    }
}
