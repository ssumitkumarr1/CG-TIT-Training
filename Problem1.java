import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner scin = new Scanner(System.in);

        double amount = scin.nextDouble();
        double totalTax = 0;

        if (amount <= 700000) {
            double tax = (amount - 300000) * 0.05;
            totalTax += tax;
        }
        else if (amount <= 1200000) {
            double extra = (700000 - 300000) * 0.05;
            double tax = (amount - 700000) * 0.1;
            tax += extra;
            totalTax += tax;
        }
        else if (amount > 1200000) {
            double extra1 = (700000 - 300000) * 0.05;
            double extra2 = (1200000 - 700000) * 0.1;
            double tax = (amount - 1200000) * 0.15;
            tax += (extra1 + extra2);
            totalTax += tax;
        }

        System.out.println(totalTax);
        double cess = totalTax * 0.04;
        System.out.println(cess);
        double fullTax = totalTax + cess;
        System.out.println(fullTax);
        double salary = amount - fullTax;
        System.out.println(salary);


    }
}
