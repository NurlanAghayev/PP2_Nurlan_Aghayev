public class CommandLineArray {
    public static void printArray(int[] arr) {
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }

    public static int sum(int[] arr) {
        int total = 0;
        for (int v : arr) total += v;
        return total;
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java CommandLineArray <n1> <n2> ...");
            return;
        }
        int[] nums = new int[args.length];
        for (int i = 0; i < args.length; i++) {
            nums[i] = Integer.parseInt(args[i]);
        }
        System.out.print("Array: ");
        printArray(nums);
        int s = sum(nums);
        System.out.println("Sum = " + s);
        System.out.println("Average = " + ((double) s / nums.length));
    }
}
