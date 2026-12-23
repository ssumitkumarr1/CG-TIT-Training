package Day3;

import java.util.Scanner;

public class SmartThermostatSeasonalEnergyModeSelector {
    public static void ModeSelector(char ch, int temp) {
        switch (ch) {
            case 'S' :
                System.out.println("Season : Summer");
                if (temp > 28) {
                    System.out.println("Temp : " + temp + " C -> " + "Mode : High Cool");
                } else if (temp > 23) {
                    System.out.println("Temp : " + temp + " C -> " + "Mode : Eco Cool");
                } else {
                    System.out.println("Temp : " + temp + " C -> " + "Mode : Fan Only");
                }
                break;
            case 'W' :
                System.out.println("Season : Winter");
                if (temp < 16) {
                    System.out.println("Temp : " + temp + " C -> " + "Mode : High Heat");
                } else if (temp < 22) {
                    System.out.println("Temp : " + temp + " C -> " + "Mode : Eco Heat");
                } else {
                    System.out.println("Temp : " + temp + " C -> " + "Mode : Fan Only");
                }
                break;
            default:
                System.out.println("Give an appropriate input");
                break;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        int temp = sc.nextInt();

        ModeSelector(ch, temp);
    }
}
