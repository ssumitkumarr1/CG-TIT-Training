import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        boolean peak = sc.nextBoolean();
        boolean weekend = sc.nextBoolean();
        boolean breakfast = sc.nextBoolean();

        double cost = 0;
        switch (room) {
            case 'S' :
                cost += 2500;
                break;
            case 'D' :
                cost += 4000;
                break;
            case 'U' :
                cost += 7000;
                break;
            default :
                break;
        }

        if (peak) {
            cost = (cost * 1.25);
        }
        if (breakfast)  {
            cost += 350;
        }
        double oneDay = cost;
        if (weekend) {
            oneDay += 500;
        }
        System.out.println(oneDay);

        cost = (cost * nights);

        cost += (nights * 500);

        System.out.println(cost);
    }
}
