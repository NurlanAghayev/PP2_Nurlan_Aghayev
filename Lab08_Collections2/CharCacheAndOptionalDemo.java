import java.util.*;

public class CharCacheAndOptionalDemo {
    private static final Map<String, char[]> freqCache = new HashMap<>();
    private static final Map<String, List<Character>> uniqueCache = new HashMap<>();

    public static char[] mostAndLeastFrequent(String s) {
        if (freqCache.containsKey(s)) return freqCache.get(s);
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : s.toCharArray()) counts.put(c, counts.getOrDefault(c, 0) + 1);
        char most = s.charAt(0), least = s.charAt(0);
        for (var e : counts.entrySet()) {
            if (e.getValue() > counts.get(most)) most = e.getKey();
            if (e.getValue() < counts.get(least)) least = e.getKey();
        }
        char[] res = {most, least};
        freqCache.put(s, res);
        return res;
    }

    public static List<Character> uniqueChars(String s) {
        if (uniqueCache.containsKey(s)) return uniqueCache.get(s);
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : s.toCharArray()) counts.put(c, counts.getOrDefault(c, 0) + 1);
        List<Character> res = new ArrayList<>();
        counts.forEach((c, cnt) -> { if (cnt == 1) res.add(c); });
        uniqueCache.put(s, res);
        return res;
    }

    public static Optional<String> findByPrefix(String text, String prefix) {
        StringTokenizer st = new StringTokenizer(text, " ,.;:!?");
        String p = prefix.toLowerCase();
        while (st.hasMoreTokens()) {
            String word = st.nextToken();
            if (word.toLowerCase().startsWith(p)) return Optional.of(word);
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        char[] fl = mostAndLeastFrequent("programming");
        System.out.println("Most: " + fl[0] + ", Least: " + fl[1]);
        System.out.println("Unique chars: " + uniqueChars("programming"));
        System.out.println("Prefix 'rai': " + findByPrefix("Today is a   rainy day   .", "rai"));
        System.out.println("Prefix 'sun': " + findByPrefix("Today is a   rainy day   .", "sun"));
    }
}
