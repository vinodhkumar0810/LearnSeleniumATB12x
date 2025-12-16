package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class CharFrequencyInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        str = str.toLowerCase(); // optional
        int[] freq = new int[256];

        // Count frequency of each character
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') { // ignore spaces
                freq[ch]++;
            }
        }

        System.out.println("Character frequencies:");
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) {
                System.out.println((char) i + " = " + freq[i]);
            }
        }sc.close();
    }
}
