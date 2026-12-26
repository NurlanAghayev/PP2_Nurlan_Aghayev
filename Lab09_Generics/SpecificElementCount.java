import java.util.*;
import java.util.function.Predicate;

public class SpecificElementCount {
    public static <T> int countIf(Collection<T> col, Predicate<T> pred) {
        int count = 0;
        for (T item : col) if (pred.test(item)) count++;
        return count;
    }

    public static boolean isPalindrome(String s) {
        String clean = s.toLowerCase();
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }

    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 4, 6, 7);
        List<String> words = List.of("level", "java", "madam", "baku");
        List<Double> balances = List.of(0.0, 250.5, 0.0, 12.0);

        System.out.println("Even ints: " + countIf(nums, n -> n % 2 == 0));
        System.out.println("Palindromes: " + countIf(words, SpecificElementCount::isPalindrome));
        System.out.println("Empty accounts: " + countIf(balances, b -> b == 0.0));
    }
}
