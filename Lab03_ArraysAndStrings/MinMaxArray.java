import java.util.Scanner;

public class MinMaxArray {
    public static int min(int[] arr) {
        int m = arr[0];
        for (int v : arr) if (v < m) m = v;
        return m;
    }

    public static int max(int[] arr) {
        int m = arr[0];
        for (int v : arr) if (v > m) m = v;
        return m;
    }

    public static int[] minAndMax(int[] arr) {
        return new int[]{min(arr), max(arr)};
    }

    public static void main(String[] args) {
        int[] nums;
        if (args.length > 0) {
            nums = new int[args.length];
            for (int i = 0; i < args.length; i++) nums[i] = Integer.parseInt(args[i]);
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter array length: ");
            int n = sc.nextInt();
            nums = new int[n];
            System.out.print("Enter " + n + " integers: ");
            for (int i = 0; i < n; i++) nums[i] = sc.nextInt();
            sc.close();
        }
        int[] res = minAndMax(nums);
        System.out.println("Min = " + res[0] + ", Max = " + res[1]);
    }
}
