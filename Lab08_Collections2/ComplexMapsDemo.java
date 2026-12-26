import java.util.*;

public class ComplexMapsDemo {
    static void addFriendship(Map<String, Set<String>> map, String a, String b) {
        map.computeIfAbsent(a, k -> new HashSet<>()).add(b);
        map.computeIfAbsent(b, k -> new HashSet<>()).add(a);
    }

    static void removeFriendship(Map<String, Set<String>> map, String a, String b) {
        if (map.containsKey(a)) map.get(a).remove(b);
        if (map.containsKey(b)) map.get(b).remove(a);
    }

    public static void main(String[] args) {
        Map<String, Set<String>> friendsMap = new HashMap<>();
        addFriendship(friendsMap, "Ali", "Sadi");
        addFriendship(friendsMap, "Ali", "Nurlan");
        System.out.println("After adding: " + friendsMap);
        removeFriendship(friendsMap, "Ali", "Sadi");
        System.out.println("After removing Ali-Sadi: " + friendsMap);
    }
}
