package algorithms.searching;

public class BinarySearch {

    public static int binarySearch(int[] sorted, int target) {
        int left = 0;
        int right = sorted.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (sorted[mid] == target) {
                return mid;
            }
            if (sorted[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sorted = {3, 8, 12, 18, 27, 35};
        System.out.println("Index of 18: " + binarySearch(sorted, 18));
        System.out.println("Index of 9: " + binarySearch(sorted, 9));
    }
}
