package com.thetestingacedemy.interview.java;

import java.util.stream.IntStream;

public class MergeTwoArrays {
    public static void main(String[] args) {
        // 1. Define the two source arrays
        int[] arr1 = {10, 20, 30};
        int[] arr2 = {40, 50, 60, 70};

        // 2. Calculate the size of the new merged array
        int length1 = arr1.length;
        int length2 = arr2.length;
        int mergedLength = length1 + length2;

        // 3. Create the new merged array
        int[] mergedArray = new int[mergedLength];

        // 4. Copy elements of arr1 into the merged array
        for (int i = 0; i < length1; i++) {
            mergedArray[i] = arr1[i];
        }

        // 5. Copy elements of arr2 into the merged array
        for (int i = 0; i < length2; i++) {
            // Start copying arr2 elements right after the last element of arr1
            mergedArray[length1 + i] = arr2[i];
        }

        // 6. Print the merged array (using Arrays.toString for easy printing)
        System.out.println("The merged array is: ");
        // You'll need to import java.util.Arrays to run this line directly
        // If you can't import, use a loop to print:
        // for (int num : mergedArray) { System.out.print(num + " "); }
        System.out.println(java.util.Arrays.toString(mergedArray));
    }
}
