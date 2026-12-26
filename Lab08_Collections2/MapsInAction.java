import java.util.*;

public class MapsInAction {
    public static void main(String[] args) {
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Nurlan", 21);
        ages.put("Ali", 25);
        ages.put("Leyla", 22);

        System.out.println("HashMap: " + ages);
        System.out.println("LinkedHashMap: " + new LinkedHashMap<>(ages));
        TreeMap<String, Integer> descTree = new TreeMap<>(Comparator.reverseOrder());
        descTree.putAll(ages);
        System.out.println("TreeMap (desc keys): " + descTree);

        List<Map.Entry<String, Integer>> sortedByVal = new ArrayList<>(ages.entrySet());
        sortedByVal.sort(Map.Entry.<String, Integer>comparingByValue().reversed());
        System.out.println("Sorted by age desc: " + sortedByVal);
    }
}
