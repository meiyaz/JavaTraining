package problems.arrays;

public class TwoPointersPairSum {

    public static boolean hasPairWithSum(int[] sorted, int target) {
        int left = 0;
        int right = sorted.length - 1;

        while (left < right) {
            int sum = sorted[left] + sorted[right];
            if (sum == target) {
                return true;
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 7, 11, 15};
        System.out.println("Target 15 -> " + hasPairWithSum(arr, 15));
        System.out.println("Target 20 -> " + hasPairWithSum(arr, 20));
    }
}
