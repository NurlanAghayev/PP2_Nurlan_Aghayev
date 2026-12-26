import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sum = 0;
        int count = 0;
        System.out.println("Enter numbers (EOF to stop):");
        while (sc.hasNextDouble()) {
            sum += sc.nextDouble();
            count++;
        }
        if (count == 0) {
            System.out.println("Error: No numbers were entered.");
        } else {
            System.out.println("Average = " + (sum / count));
        }
        sc.close();
    }
}
