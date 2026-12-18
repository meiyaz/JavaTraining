package problems.basics;

public class PalindromeNumber {

    public static boolean isPalindrome(int number) {
        if (number < 0) {
            return false;
        }
        int original = number;
        int reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + (number % 10);
            number /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        System.out.println("121 -> " + isPalindrome(121));
        System.out.println("123 -> " + isPalindrome(123));
    }
}
