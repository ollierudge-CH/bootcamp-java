package uk.gov.ch.training;

import java.util.Scanner;

public class EasterComputation {
    public static int[] computeEaster(int year) {
        if(year < 1582 || year > 2999) {
            throw new IllegalArgumentException("Year must be between 1582 and 2999");
        }
            int a = year % 19;
            int b = year / 100;
            int c = year % 100;
            int d =  b / 4;
            int e = b % 4;
            int f = (b + 8) / 25;
            int g = (b - f + 1) / 3;
            int h = (19 * a + b - d - g + 15) % 30;
            int s = c / 4;
            int k = c % 4;
            int q = (32 + 2 * e + 2 * s - h - k) % 7;
            int m = (a + 11 * h + 22 * q) / 451;

            int repeatedCalculation = h + q - 7 * m + 114;
            int month = repeatedCalculation / 31;
            int day = (repeatedCalculation % 31) + 1;
            return new int[]{day, month, year};
    }

    public static void computeEasterUserInput (Scanner scanner) {
        String repeat;
        do {
            int year;

            do {
                System.out.print("Enter a year: ");

                try {
                    year = Integer.parseInt(scanner.next());
                } catch (NumberFormatException e) {
                    System.out.println("Year must be a number.");
                    year = 0;
                }

                if (year < 1582 || year > 2999) {
                    System.out.println("Year must be between 1582 and 2999");
                }
            } while (year < 1582 || year > 2999);

            int[] easter = computeEaster(year);
            System.out.printf("Easter in %d is on %d/%d%n", year, easter[0], easter[1]);

            System.out.print("Do you want to enter another year? (yes/no): ");
            repeat = scanner.next();
        } while (repeat.equalsIgnoreCase("yes"));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        computeEasterUserInput(scanner);
    }
}