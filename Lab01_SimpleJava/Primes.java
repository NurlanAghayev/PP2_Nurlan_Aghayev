import java.util.Scanner;

public class Primes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        boolean isPrime = n > 1;
        for (int i = 2; i <= Math.sqrt(n) && isPrime; i++) {
            if (n % i == 0) {
                isPrime = false;
            }
        }
        System.out.println(n + (isPrime ? " is prime." : " is not prime."));
        sc.close();
    }
}
