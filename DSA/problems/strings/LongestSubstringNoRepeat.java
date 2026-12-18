package problems.strings;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringNoRepeat {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastSeen.containsKey(ch) && lastSeen.get(ch) >= left) {
                left = lastSeen.get(ch) + 1;
            }
            lastSeen.put(ch, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println("abcabcbb -> " + lengthOfLongestSubstring("abcabcbb"));
        System.out.println("bbbbb -> " + lengthOfLongestSubstring("bbbbb"));
        System.out.println("pwwkew -> " + lengthOfLongestSubstring("pwwkew"));
    }
}
