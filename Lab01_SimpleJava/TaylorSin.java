import java.util.Scanner;

public class TaylorSin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x (radians) and n (terms): ");
        double x = sc.nextDouble();
        int n = sc.nextInt();

        double term = x;
        double approx = term;
        for (int k = 1; k < n; k++) {
            term *= -x * x / ((2 * k) * (2 * k + 1));
            approx += term;
        }
        System.out.println("Taylor sin(x) = " + approx);
        System.out.println("Math.sin(x)   = " + Math.sin(x));
        System.out.println("Difference    = " + Math.abs(approx - Math.sin(x)));
        sc.close();
    }
}
