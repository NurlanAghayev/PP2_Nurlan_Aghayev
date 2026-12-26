import java.util.Scanner;

public class ParseNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter space-separated values: ");
        String line = sc.nextLine();
        String[] tokens = line.trim().split("\\s+");
        double sum = 0;
        int validCount = 0;

        for (String t : tokens) {
            if (t.isEmpty()) continue;
            try {
                sum += Double.parseDouble(t);
                validCount++;
            } catch (NumberFormatException e) {
                // Ignore non-numeric tokens
            }
        }
        System.out.println("Valid numbers: " + validCount + ", Sum = " + sum
            + ", Avg = " + (validCount == 0 ? 0.0 : sum / validCount));
        sc.close();
    }
}
