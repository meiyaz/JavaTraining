package problems.basics;

public class FindMaxMin {

    public static int max(int[] values) {
        int max = values[0];
        for (int value : values) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    public static int min(int[] values) {
        int min = values[0];
        for (int value : values) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] nums = {14, 3, 27, 9, 1, 18};
        System.out.println("Max: " + max(nums));
        System.out.println("Min: " + min(nums));
    }
}
