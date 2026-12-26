import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers (EOF to stop):");
        if (!sc.hasNextDouble()) {
            System.out.println("Error: No numbers entered.");
            sc.close();
            return;
        }
        double first = sc.nextDouble();
        double min = first;
        double max = first;
        while (sc.hasNextDouble()) {
            double val = sc.nextDouble();
            if (val < min) min = val;
            if (val > max) max = val;
        }
        System.out.println("Min = " + min + ", Max = " + max);
        sc.close();
    }
}
