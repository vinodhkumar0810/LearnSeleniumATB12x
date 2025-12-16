package com.thetestingacedemy.interview.java;
//Problem 1 — Separate alphabets, numbers, special chars & sum numbers
public class Hexaware_Program_1 {
    public static void main(String[] args) {

        String str = "78^90@77uhto675";

        String alphabets = "";
        String numbers = "";
        String specials = "";
        int sum = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= '0' && ch <= '9') {
                numbers = numbers + ch;
                sum = sum + (ch - '0');   // convert char to number
            }
            else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                alphabets = alphabets + ch;
            }
            else {
                specials = specials + ch;
            }
        }

        System.out.println("Alphabets       : " + alphabets);
        System.out.println("Numbers         : " + numbers);
        System.out.println("Special Chars   : " + specials);
        System.out.println("Sum of Numbers  : " + sum);
    }
}
