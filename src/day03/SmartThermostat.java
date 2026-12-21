package day03;

import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Temperature: ");
        int temp = sc.nextInt();

        String mode;

        if (season == 'S' || season == 's') {

            mode = (temp > 28) ? "High Cool" :(temp >= 23) ? "Eco Cool" : "Fan Only";
            System.out.println("Season: Summer");

        }
        else if (season == 'W' || season == 'w') {

            mode = (temp < 16) ? "High Heat" :(temp <= 22) ? "Eco Heat" : "Fan Only";
            System.out.println("Season: Winter");

        }
        else {
            System.out.println("Invalid Season");
            return;
        }

        System.out.println("Temp: " + temp + " C -> Mode: " + mode);

        sc.close();
    }
}
