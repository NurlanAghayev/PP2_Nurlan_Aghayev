import java.util.Scanner;

public class CountLetters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word/text: ");
        String line = sc.nextLine().toUpperCase();
        int[] counts = new int[26];

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            try {
                counts[ch - 'A']++;
            } catch (ArrayIndexOutOfBoundsException e) {
                // Ignore non-alphabetic characters
            }
        }
        for (int i = 0; i < 26; i++) {
            if (counts[i] > 0) System.out.println((char) ('A' + i) + ": " + counts[i]);
        }
        sc.close();
    }
}
