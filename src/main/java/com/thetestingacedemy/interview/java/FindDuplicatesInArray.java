package com.thetestingacedemy.interview.java;

public class FindDuplicatesInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 7, 8, 8};
        System.out.println("Duplicate elements in the array are:");

        // Outer loop acts as the "anchor"
        for (int i = 0; i < arr.length - 1; i++) {
            // Inner loop checks the rest of the array against the anchor
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[j]);
                }
            }
        }
    }
}
