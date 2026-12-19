package day01;

public class NextDate {
    public static void main(String[] args) {

        int day = 28;
        int month = 2;
        int year = 2024;

        int[] days = {31, 28, 31, 30, 31, 30,
                      31, 31, 30, 31, 30, 31};

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            days[1] = 29;
        }

        if (day < days[month - 1]) {
            day++;
        } else {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d", day, month, year);
    }
}
