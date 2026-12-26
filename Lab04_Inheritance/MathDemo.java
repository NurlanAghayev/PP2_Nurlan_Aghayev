public class MathDemo {
    public static int min(int a, int b) { return a < b ? a : b; }
    public static int max(int a, int b) { return a > b ? a : b; }

    public static int sum(int[] args) {
        int s = 0;
        for (int v : args) s += v;
        return s;
    }

    public static float mean(int[] args) {
        if (args.length == 0) throw new IllegalArgumentException("Empty array");
        return (float) sum(args) / args.length;
    }

    public static int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative input");
        int res = 1;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
    }

    public static void main(String[] args) {
        int[] data = {3, 7, 2, 9, 4};
        System.out.println("min(3,7) = " + min(3, 7));
        System.out.println("max(3,7) = " + max(3, 7));
        System.out.println("sum = " + sum(data));
        System.out.println("mean = " + mean(data));
        System.out.println("5! = " + factorial(5));
    }
}
