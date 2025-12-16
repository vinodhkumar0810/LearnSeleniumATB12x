package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class SwapNumbers_without_using_3rd_variable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Swapping without third variable
        a = a + b;  // step 1: a holds sum of a and b
        b = a - b;  // step 2: b = original a
        a = a - b;  // step 3: a = original b

        System.out.println("After swapping: a = " + a + ", b = " + b);

        sc.close();
    }
}

