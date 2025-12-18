package com.smartinv.util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    public static int nextInt(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Enter number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    public static double nextDouble(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input. Enter decimal number: ");
            sc.next();
        }
        return sc.nextDouble();
    }

    public static String nextLine(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

}
//my first git push


