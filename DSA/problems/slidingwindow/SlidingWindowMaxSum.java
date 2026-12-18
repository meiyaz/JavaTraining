package problems.slidingwindow;

public class SlidingWindowMaxSum {

    public static int maxSumK(int[] nums, int k) {
        if (nums.length < k || k <= 0) {
            return 0;
        }

        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        int max = windowSum;

        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            max = Math.max(max, windowSum);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        System.out.println("Max sum of size 3: " + maxSumK(nums, 3));
    }
}
