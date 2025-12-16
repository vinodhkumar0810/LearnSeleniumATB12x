package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class reverse_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Create Scanner object
        System.out.println("Enter the String");
        String word = sc.nextLine();
        String reverse="";
        {
            for (int i=word.length()-1;i>=0;i--)
                reverse+=word.charAt(i);
        }
        System.out.println("Reversed string ="+reverse);
        sc.close();
    }
}
