import java.util.Scanner;

public class Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long num = Math.abs(sc.nextLong());

        if (num == 0) {
            System.out.println("Sum = 0, Product = 0, Average = 0.0");
            sc.close();
            return;
        }

        long sum = 0;
        long product = 1;
        int count = 0;
        while (num > 0) {
            long d = num % 10;
            sum += d;
            product *= d;
            count++;
            num /= 10;
        }
        System.out.println("Sum = " + sum);
        System.out.println("Product = " + product);
        System.out.println("Average = " + ((double) sum / count));
        sc.close();
    }
}
