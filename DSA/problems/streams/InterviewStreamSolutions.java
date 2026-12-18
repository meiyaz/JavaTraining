package problems.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class InterviewStreamSolutions {

    public static int max(int[] nums) {
        return Arrays.stream(nums).max().orElseThrow();
    }

    public static int min(int[] nums) {
        return Arrays.stream(nums).min().orElseThrow();
    }

    public static int secondLargest(int[] nums) {
        return Arrays.stream(nums)
            .distinct()
            .boxed()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst()
            .orElseThrow();
    }

    public static int secondSmallest(int[] nums) {
        return Arrays.stream(nums)
            .distinct()
            .sorted()
            .skip(1)
            .findFirst()
            .orElseThrow();
    }

    public static String longestWord(String sentence) {
        return Arrays.stream(sentence.trim().split("\\s+"))
            .max(Comparator.comparingInt(String::length))
            .orElse("");
    }

    public static String shortestWord(String sentence) {
        return Arrays.stream(sentence.trim().split("\\s+"))
            .min(Comparator.comparingInt(String::length))
            .orElse("");
    }

    public static boolean isPalindrome(String value) {
        String normalized = value.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return IntStream.range(0, normalized.length() / 2)
            .allMatch(i -> normalized.charAt(i) == normalized.charAt(normalized.length() - 1 - i));
    }

    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            final int leftIndex = i;
            OptionalInt j = IntStream.range(i + 1, nums.length)
                .filter(k -> nums[leftIndex] + nums[k] == target)
                .findFirst();
            if (j.isPresent()) {
                return new int[]{i, j.getAsInt()};
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] nums = {14, 3, 27, 9, 1, 18, 27};
        IntSummaryStatistics stats = Arrays.stream(nums).summaryStatistics();

        System.out.println("Stats: " + stats);
        System.out.println("Max: " + max(nums));
        System.out.println("Min: " + min(nums));
        System.out.println("Second largest: " + secondLargest(nums));
        System.out.println("Second smallest: " + secondSmallest(nums));

        String sentence = "java streams make interview followups easier";
        System.out.println("Longest word: " + longestWord(sentence));
        System.out.println("Shortest word: " + shortestWord(sentence));

        System.out.println("Palindrome check: " + isPalindrome("A man, a plan, a canal: Panama"));

        int[] twoSumResult = twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println("TwoSum indices: " + Arrays.toString(twoSumResult));
    }
}
