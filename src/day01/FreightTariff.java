package day01;

public class FreightTariff {
    public static void main(String[] args) {
        char[] zones = {'N', 'S', 'E', 'W'};
        double[] rates = {12, 15, 18, 14};

        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        for (int i = 0; i < zones.length; i++) {
            if (zones[i] == zone) {
                rate = rates[i];
                break;
            }
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = 0;

        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
