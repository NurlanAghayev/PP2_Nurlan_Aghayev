import java.util.Scanner;

public class RandomPointsInCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            double r = Math.sqrt(Math.random());
            double theta = 2 * Math.PI * Math.random();
            double x = r * Math.cos(theta);
            double y = r * Math.sin(theta);
            System.out.printf("(%.4f, %.4f)%n", x, y);
        }
        sc.close();
    }
}
