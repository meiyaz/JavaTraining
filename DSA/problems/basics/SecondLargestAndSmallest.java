package problems.basics;

public class SecondLargestAndSmallest {

    public static int secondLargest(int[] nums) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int n : nums) {
            if (n > first) {
                second = first;
                first = n;
            } else if (n > second && n != first) {
                second = n;
            }
        }
        return second;
    }

    public static int secondSmallest(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int n : nums) {
            if (n < first) {
                second = first;
                first = n;
            } else if (n < second && n != first) {
                second = n;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        int[] nums = {10, 4, 7, 2, 19, 2, 19, 5};
        System.out.println("Second largest: " + secondLargest(nums));
        System.out.println("Second smallest: " + secondSmallest(nums));
    }
}
