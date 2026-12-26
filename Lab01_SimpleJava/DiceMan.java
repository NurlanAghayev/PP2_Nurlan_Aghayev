import java.util.Scanner;

public class DiceMan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Guess the sum of two dice (2-12, 0 to quit): ");
            int guess = sc.nextInt();
            if (guess == 0) {
                System.out.println("Game ended.");
                break;
            }
            if (guess < 2 || guess > 12) {
                System.out.println("Error: Sum must be between 2 and 12.");
                continue;
            }
            int d1 = 1 + (int) (Math.random() * 6);
            int d2 = 1 + (int) (Math.random() * 6);
            int sum = d1 + d2;
            System.out.printf("Dice rolled: %d + %d = %d. ", d1, d2, sum);
            System.out.println(guess == sum ? "Player wins!" : "Computer wins!");
        }
        sc.close();
    }
}
