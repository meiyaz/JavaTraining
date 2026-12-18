package problems.basics;

public class ArmstrongNumber {

    public static boolean isArmstrong(int number) {
        int original = number;
        int digits = String.valueOf(number).length();
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += (int) Math.pow(digit, digits);
            number /= 10;
        }
        return original == sum;
    }

    public static void main(String[] args) {
        System.out.println("153 -> " + isArmstrong(153));
        System.out.println("9474 -> " + isArmstrong(9474));
        System.out.println("123 -> " + isArmstrong(123));
    }
}
