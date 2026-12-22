package day03;

public class WaterBill {
    public static void main(String[] args) {

        int usage = 65;

        double charge = 0;

        if (usage > 50) {
            charge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }
        else if (usage > 20) {
            charge = (20 * 15) + ((usage - 20) * 28);
        }
        else {
            charge = usage * 15;
        }

        double rebate = (usage < 15) ? 100 : 0;

        double levy = (usage > 60) ? charge * 0.12 : 0;

        double total = charge - rebate + levy;

        System.out.printf("Usage Charge: Rs %.2f%n", charge);
        System.out.printf("Rebate: Rs %.2f%n", rebate);
        System.out.printf("Levy: Rs %.2f%n", levy);
        System.out.printf("Total: Rs %.2f%n", total);
    }
}
