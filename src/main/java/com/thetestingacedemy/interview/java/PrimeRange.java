package com.thetestingacedemy.interview.java;

public class PrimeRange {
    public static void main(String[] args) {
        int start = 10, end = 50;
        for (int i = start; i <= end; i++) {
            boolean prime = true;
            if (i < 2) prime = false;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) System.out.print(i + " ");
        }
    }

}
