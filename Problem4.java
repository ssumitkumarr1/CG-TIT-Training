
import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int h = sc.nextInt();
        int m = sc.nextInt();

        double hangle = (h % 12) * 30 + m * 0.5;
        double mangle = m * 6;

        double angle = Math.abs(hangle - mangle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println(angle);

    }
}
