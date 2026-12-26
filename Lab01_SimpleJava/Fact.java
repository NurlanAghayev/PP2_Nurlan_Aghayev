public class Fact {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Fact <non-negative-int>");
            return;
        }
        int n = Integer.parseInt(args[0]);
        if (n < 0) {
            System.out.println("Error: Factorial is not defined for negative numbers.");
            return;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        System.out.println(n + "! = " + result);
    }
}
