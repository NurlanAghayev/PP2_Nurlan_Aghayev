import java.util.Scanner;

public class ArmstrongNumbers {
    static boolean isArmstrong(int num) {
        if (num < 0) return false;
        int digits = String.valueOf(num).length();
        int temp = num, sum = 0;
        while (temp > 0) {
            int d = temp % 10;
            sum += (int) Math.pow(d, digits);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start and end of range: ");
        int start = sc.nextInt();
        int end = sc.nextInt();
        for (int i = Math.min(start, end); i <= Math.max(start, end); i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        sc.close();
    }
}
