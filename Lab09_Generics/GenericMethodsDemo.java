import java.util.Arrays;

public class GenericMethodsDemo {
    public static <T> void printArray(T[] arr) {
        for (T item : arr) System.out.print(item + " ");
        System.out.println();
    }

    public static <T> void printArray(T[] arr, int low, int high) {
        if (low < 0 || high >= arr.length || low > high) {
            throw new IndexOutOfBoundsException("Invalid range: " + low + ".." + high);
        }
        for (int i = low; i <= high; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static <T> T middle(T[] arr) {
        return arr[arr.length / 2];
    }

    public static <T extends Comparable<T>> T max(T[] arr) {
        T m = arr[0];
        for (T item : arr) if (item.compareTo(m) > 0) m = item;
        return m;
    }

    public static <T> void swap(T[] arr, int i, int j) {
        T tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
    }

    public static <T extends Comparable<T>> void bubbleSort(T[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) swap(arr, j, j + 1);
            }
        }
    }

    public static void main(String[] args) {
        Integer[] ints = {5, 2, 9, 1, 4};
        String[] words = {"pear", "apple", "orange"};
        printArray(ints);
        printArray(ints, 1, 3);
        System.out.println("Middle: " + middle(ints) + ", Max: " + max(words));
        bubbleSort(ints);
        System.out.println("Sorted: " + Arrays.toString(ints));
    }
}
