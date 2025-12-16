package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class LargestSmallest {
    public static void main(String[] args) {
//        int[] arr = {10, 4, 7, 2, 15, 3, 50, 1, 42};
//        int max = arr[0], min = arr[0];
//        for (int n : arr) {
//            if (n > max)
//                max = n;
//            if (n < min)
//                min = n;
//        }
//        System.out.println("Max: " + max + ", Min: " + min);
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers do you want to enter? ");
        int n = sc.nextInt();
        int[] numbers = new int[n];

        // Input array elements
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        int largest = numbers[0];   // Initialize largest as first element
        int smallest = numbers[0];  // Initialize smallest as first element

        // Loop through array to find largest and smallest
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("Largest number = " + largest);
        System.out.println("Smallest number = " + smallest);

        sc.close();
    }
}