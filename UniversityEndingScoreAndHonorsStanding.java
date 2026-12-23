package Day3;

import java.util.Scanner;

public class UniversityEndingScoreAndHonorsStanding {
    public static void Standing(int a, int b, int c) {
        if (a < 40 || b < 40 || c < 40) {
            System.out.println("Fail");
            return;
        }

        double percentage = (double) (a + b + c) / 3;
        System.out.println("Percentage : " + percentage);

        double cgpa = percentage / 10;
        System.out.println("Score : " + cgpa);
        if (cgpa >= 8.5) {
            if (a >= 50 && b >= 50 && c >= 50) {
                System.out.println("First Division with Distinction");
            }
        }
        else if (cgpa >= 6){
            System.out.println("First Division");
        }
        else if (cgpa >= 4){
            System.out.println("Pass");
        }
        else {
            System.out.println("Fail");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        Standing(a, b, c);
    }
}
