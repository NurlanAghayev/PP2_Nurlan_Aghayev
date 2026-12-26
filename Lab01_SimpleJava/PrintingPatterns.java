import java.util.Scanner;

public class PrintingPatterns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int size = sc.nextInt();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(((i + j) % 2 == 0 ? "*" : "#") + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
