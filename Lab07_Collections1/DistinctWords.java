import java.util.*;

public class DistinctWords {
    public static void main(String[] args) {
        String[] names = {"Ali", "Leyla", "Ali", "Nurlan", "Baku", "Leyla"};
        System.out.println("Unique (HashSet): " + new HashSet<>(Arrays.asList(names)));
        System.out.println("Insertion order (LinkedHashSet): " + new LinkedHashSet<>(Arrays.asList(names)));
        System.out.println("Sorted (TreeSet): " + new TreeSet<>(Arrays.asList(names)));
    }
}
