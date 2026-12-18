package problems.basics;

public class AreaOfShapes {

    public static double circle(double radius) {
        return Math.PI * radius * radius;
    }

    public static double rectangle(double length, double width) {
        return length * width;
    }

    public static double triangle(double base, double height) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {
        System.out.printf("Circle area (r=3): %.2f%n", circle(3));
        System.out.printf("Rectangle area (4x6): %.2f%n", rectangle(4, 6));
        System.out.printf("Triangle area (b=5,h=8): %.2f%n", triangle(5, 8));
    }
}
