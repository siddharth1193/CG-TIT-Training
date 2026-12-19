package day02;

import java.util.Scanner;

public class TarrifHotel {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double baseRate;

        switch (room) {
            case 'S':
                baseRate = 2500;
                break;

            case 'D':
                baseRate = 4000;
                break;

            case 'U':
                baseRate = 7000;
                break;

            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }
        double seasonCharge = peak ? baseRate * 0.25 : 0;
        double weekendCharge = weekend ? 500 : 0;
        double breakfastCharge = breakfast ? 350 : 0;

        double nightlyRate = baseRate + seasonCharge + weekendCharge + breakfastCharge;

        double total = nightlyRate * nights;

        System.out.println("\nBase Rate : Rs " + baseRate);
        System.out.println("Nightly Rate : Rs " + nightlyRate);
        System.out.println("Total Bill : Rs " + total);

        sc.close();
    }
}
