import java.util.Scanner;

public class SumOfOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int low = Math.min(a, b);
        int high = Math.max(a, b);
        int sum = 0;
        for (int i = low; i <= high; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        System.out.println("Sum of odd numbers = " + sum);
        sc.close();
    }
}
