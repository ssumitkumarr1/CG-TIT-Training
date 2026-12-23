package Day3;

import java.util.Scanner;

public class CombinedAccessRightsChecker {
    public static void check(int n) {
        System.out.println((n&1) == 0 ? "View : No" : "View : Yes");

        System.out.println((n&2) == 0 ? "Edit : No" : "Edit : Yes");

        System.out.println((n&4) == 0 ? "Delete : No" : "Delete : Yes") ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        check(n);
    }
}
