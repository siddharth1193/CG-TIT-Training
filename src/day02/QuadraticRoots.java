package day02;
public class QuadraticRoots {
    public static void main(String[] args) {

        int a = 1, b = -5, c = 6;

        double d = b * b - 4.0 * a * c;

        double[] roots = new double[2];

        System.out.printf("Discriminant: %.2f", d);

        if (d >= 0) {

            roots[0] = (-b + Math.sqrt(d)) / (2 * a);
            roots[1] = (-b - Math.sqrt(d)) / (2 * a);

            if (d > 0) {
                System.out.println(" | Nature: Two Real Roots");
            } else {
                System.out.println(" | Nature: Equal Real Roots");
            }

            System.out.printf("Root 1: %.2f | Root 2: %.2f",
                    roots[0], roots[1]);

        } else {
            System.out.println(" | Nature: Complex (No Real Roots)");
        }
    }
}