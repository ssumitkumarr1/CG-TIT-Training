import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int[] leap = {0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int[] nonleap = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (year % 4 == 0) {
            day++;
            if (day > leap[month]) {
                day = 1;
                if (month == 12) {
                    month = 1;
                    year++;
                }
                else {
                    month++;
                }
            }
        }
        else {
            day++;
            if (day > nonleap[month]) {
                day = 1;
                if (month == 12) {
                    month = 1;
                    year++;
                }
                else {
                    month++;
                }
            }
        }

        System.out.println(day);
        System.out.println(month);
        System.out.println(year);
    }
}
