package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class ReverseWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();
        String word = "";
        String result = "";

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (ch != ' ') {
                word = ch + word;  // build the reversed word manually
            } else {
                result += word + " ";  // add reversed word and a space
                word = "";             // reset for next word
            }
        }

        // Add the last word (since it won’t end with a space)
        result += word;

        System.out.println("Reversed sentence: " + result);
        sc.close();
    }
}
