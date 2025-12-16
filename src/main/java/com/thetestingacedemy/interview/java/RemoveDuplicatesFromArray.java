package com.thetestingacedemy.interview.java;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 20};
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : arr) set.add(num);
        System.out.println(set);
    }

    // without built in
    /* public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] temp = new int[n];
        int newLength = 0;

        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            // Check if arr[i] already exists in temp
            for (int j = 0; j < newLength; j++) {
                if (arr[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            // If not found, add to temp array
            if (!isDuplicate) {
                temp[newLength] = arr[i];
                newLength++;
            }
        }

        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < newLength; i++) {
            System.out.print(temp[i] + " ");
        }

        sc.close();
    }*/
}
