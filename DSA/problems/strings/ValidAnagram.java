package problems.strings;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    public static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }

        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : a.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        for (char ch : b.toCharArray()) {
            if (!freq.containsKey(ch)) {
                return false;
            }
            int left = freq.get(ch) - 1;
            if (left == 0) {
                freq.remove(ch);
            } else {
                freq.put(ch, left);
            }
        }
        return freq.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("listen/silent -> " + isAnagram("listen", "silent"));
        System.out.println("cat/rat -> " + isAnagram("cat", "rat"));
    }
}
