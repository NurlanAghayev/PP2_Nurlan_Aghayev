import java.util.Scanner;

public class CoinTossing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of tosses: ");
        int n = sc.nextInt();
        int heads = 0;
        for (int i = 0; i < n; i++) {
            if (Math.random() < 0.5) {
                heads++;
            }
        }
        int tails = n - heads;
        System.out.printf("Heads: %d (%.4f)%n", heads, (double) heads / n);
        System.out.printf("Tails: %d (%.4f)%n", tails, (double) tails / n);
        sc.close();
    }
}
