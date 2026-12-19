package day01;

import java.util.Scanner;

public class TaxCalculator{
    public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);

    System.out.print("Annual Taxable Income: Rs ");
    double income = sc.nextDouble();
    double initialTax = 0.0;

    if (income > 300000) {
        initialTax += 0;
    }

    if (income > 300000) {
        initialTax += (Math.min(income, 700000) - 300000) * 0.05;
    }

    if (income > 700000) {
        initialTax += (Math.min(income, 1200000) - 700000) * 0.10;
    }

    if (income > 1200000) {
        initialTax += (income - 1200000) * 0.15;
    }

    double cess = initialTax * 0.04;
    double totalTax = initialTax + cess;
    double takeHome = income - totalTax;

    System.out.printf("Base Tax : Rs %.2f%n", initialTax);
    System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
    System.out.printf("Total Tax : Rs %.2f%n", totalTax);
    System.out.printf("Net Take-Home : Rs %.2f%n", takeHome);

    sc.close();
}
}
