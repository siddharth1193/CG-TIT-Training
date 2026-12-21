package day03;

import java.util.Scanner;
public class AccessRightChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int permissionCode = sc.nextInt();

        System.out.println("View: " + ((permissionCode & 1) != 0 ? "Yes" : "No"));

        System.out.println("Edit: " + ((permissionCode & 2) != 0 ? "Yes" : "No"));

        System.out.println("Delete: " + ((permissionCode & 4) != 0 ? "Yes" : "No"));

        sc.close();
    }
}
