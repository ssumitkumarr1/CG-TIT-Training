import java.util.Scanner;

public class QuadraticEquationsRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a == 0) {
            System.out.println("a must be not zero.");
        }
        int d = (b*b) - (4*a*c);
        if (d > 0) {
            double alpha = (-b + Math.sqrt(d)) / 2*a;
            double beta = (-b - Math.sqrt(d)) / 2*a;
            System.out.println(alpha);
            System.out.println(beta);
        }
        else if (d == 0) {
            double root = (-b + Math.sqrt(d)) / 2*a;
            System.out.println(root);
        }
        else {
            System.out.println("Complex (No Real Roots)");
        }
    }
}
