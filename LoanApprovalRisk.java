
import java.util.*;

public class LoanApprovalRisk {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = sc.nextInt();
        int income = sc.nextInt();
        int debt = sc.nextInt();

        if (score < 600) {
            System.out.println("Rejected");
        }
        else if (score >= 750 && debt <= 40) {
            System.out.println("Approved");
        }
        else if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
            System.out.println("Approved");
        }
        else {
            System.out.println("Manual Review");
        }
    }
}
