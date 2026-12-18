package problems.basics;

public class LongestAndShortestWord {

    public static String longestWord(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        String longest = words[0];
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    public static String shortestWord(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        String shortest = words[0];
        for (String word : words) {
            if (word.length() < shortest.length()) {
                shortest = word;
            }
        }
        return shortest;
    }

    public static void main(String[] args) {
        String sentence = "java training helps students solve coding problems";
        System.out.println("Longest: " + longestWord(sentence));
        System.out.println("Shortest: " + shortestWord(sentence));
    }
}
