package logicbuilding;

import java.util.Scanner;

public class Problem2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Digits are:");

        while (n > 0) {

            int digit = n % 10;
            System.out.println(digit);

            n = n / 10;
        }
        System.out.println("URK23CS1252");
        sc.close();
    }
}