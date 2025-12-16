package com.thetestingacedemy.interview.java;
//Problem 2 — Find occurrences of each character (case-sensitive)
public class Hexaware_Program_2 {
    public static void main(String[] args) {

        String str = "aAAbBBcgfJI0p";
        int[] count = new int[256];  // ASCII

        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i)]++;
        }

        System.out.println("Character Occurrences:");

        for (int i = 0; i < 256; i++) {
            if (count[i] > 0) {
                System.out.println((char) i + " → " + count[i]);
            }
        }
    }
}
