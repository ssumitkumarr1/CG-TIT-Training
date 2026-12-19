import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner scin = new Scanner(System.in);
        char zone = scin.next().charAt(0);
        double weight = scin.nextDouble();
        boolean hazad = scin.nextBoolean();
        boolean priority = scin.nextBoolean();
        double zoneCharge = 0;
        if (zone == 'N') {
            zoneCharge += (weight * 12);
        }
        else if (zone == 'S') {
            zoneCharge += (weight * 15);
        }
        else if (zone == 'E') {
            zoneCharge += (weight * 18);
        }
        else {
            zoneCharge += (weight * 14);
        }
        System.out.println("Zone Charge : " + zoneCharge);

        double heavyFees = 0;
        if (weight > 50) {
            heavyFees += (zoneCharge * 0.10);
        }
        System.out.println("Heavy fees : " + heavyFees);

        double hazardFees = 0;
        if (hazad) {
            hazardFees += 500;
        }
        System.out.println("Hazard Fees : " + hazardFees);

        double priorityFees = 0;
        if (priority) {
            zoneCharge += heavyFees;
            zoneCharge += hazardFees;
            priorityFees += (zoneCharge * 1.25);
        }
        System.out.println("Priority Fees : " + priorityFees);
    }
}
