package day01;

public class ClockAngle {
    public static void main(String[] args) {

        int hour = 3, minute = 30;

        double angle = Math.abs(30 * (hour % 12) - 5.5 * minute);

        angle = Math.min(angle, 360 - angle);

        System.out.println("Small Hand Angle " + hour + ":" + minute + " : " + angle + " degrees");
    }
}