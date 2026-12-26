import java.util.*;

public class ListsInAction {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(10, 20, 30, 40));
        System.out.println("toString: " + nums);
        for (int i = 0; i < nums.size(); i++) System.out.print(nums.get(i) + " ");
        System.out.println();
        for (int n : nums) System.out.print(n + " ");
        System.out.println();
        Iterator<Integer> it = nums.iterator();
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();

        List<String> shoppingList = new ArrayList<>(List.of("coffee", "tea", "bread", "butter", "eggs"));
        shoppingList.remove("bread");
        System.out.println("After removing bread: " + shoppingList);
        shoppingList.remove(2);
        System.out.println("After removing index 2: " + shoppingList);

        List<String> newShoppingList = new ArrayList<>(shoppingList);
        newShoppingList.add("apple");
        newShoppingList.add("kiwi");
        System.out.println("newShoppingList: " + newShoppingList);
        System.out.println("Contains tea? " + newShoppingList.contains("tea"));

        LinkedList<String> linked = new LinkedList<>(List.of("tomato", "potato"));
        linked.addAll(newShoppingList);
        linked.removeFirst();
        System.out.println("After removeFirst: " + linked);
        linked.removeLast();
        System.out.println("After removeLast: " + linked);
    }
}
