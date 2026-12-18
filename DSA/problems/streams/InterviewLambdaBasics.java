package problems.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class InterviewLambdaBasics {

    public static List<Integer> filterEvenNumbers(List<Integer> values) {
        Predicate<Integer> isEven = n -> n % 2 == 0;
        return values.stream().filter(isEven).toList();
    }

    public static List<String> sortByLength(List<String> values) {
        return values.stream()
            .sorted((a, b) -> Integer.compare(a.length(), b.length()))
            .toList();
    }

    public static Map<Character, Long> charFrequency(String text) {
        return text.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    public static void main(String[] args) {
        System.out.println("Even numbers: " + filterEvenNumbers(Arrays.asList(1, 2, 3, 4, 5, 6)));
        System.out.println("Sorted by length: " + sortByLength(Arrays.asList("java", "is", "powerful", "and", "clean")));
        System.out.println("Char frequency: " + charFrequency("interview"));
    }
}
