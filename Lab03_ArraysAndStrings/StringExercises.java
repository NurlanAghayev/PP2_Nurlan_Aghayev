import java.util.Arrays;

public class StringExercises {
    public static String reverse(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) sb.append(s.charAt(i));
        return sb.toString();
    }

    public static String explode(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= s.length(); i++) sb.append(s, 0, i);
        return sb.toString();
    }

    public static String sortString(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    public static boolean areAnagrams(String a, String b) {
        String x = a.replaceAll("\\s+", "").toLowerCase();
        String y = b.replaceAll("\\s+", "").toLowerCase();
        return sortString(x).equals(sortString(y));
    }

    public static String swapFirstLastPerWord(String sentence) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            if (w.length() > 1) {
                words[i] = w.charAt(w.length() - 1) + w.substring(1, w.length() - 1) + w.charAt(0);
            }
        }
        return String.join(" ", words);
    }

    public static int findSubstring(String text, String sub) {
        for (int i = 0; i <= text.length() - sub.length(); i++) {
            int j = 0;
            while (j < sub.length() && text.charAt(i + j) == sub.charAt(j)) j++;
            if (j == sub.length()) return i;
        }
        return -1;
    }

    public static void printSlices(String word) {
        for (int i = 0; i < word.length(); i++) {
            System.out.println(word.substring(0, i) + " " + word.substring(i));
        }
    }

    public static int countCommonSubstringsSameIndex(String a, String b) {
        int minLen = Math.min(a.length(), b.length());
        int count = 0;
        int i = 0;
        while (i < minLen) {
            if (a.charAt(i) == b.charAt(i)) {
                int start = i;
                while (i < minLen && a.charAt(i) == b.charAt(i)) i++;
                System.out.println("Match: " + a.substring(start, i));
                count++;
            } else {
                i++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("reverse: " + reverse("Java"));
        System.out.println("explode: " + explode("Baku"));
        System.out.println("sort: " + sortString("dcba"));
        System.out.println("anagrams: " + areAnagrams("listen", "silent"));
        System.out.println("mixed: " + swapFirstLastPerWord("This is PP2 Fall 2021"));
        System.out.println("substring index: " + findSubstring("hello world", "world"));
        printSlices("SITE");
        System.out.println("Common count: " + countCommonSubstringsSameIndex("abcdefg", "abcxxfga"));
    }
}
