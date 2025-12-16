package com.thetestingacedemy.interview.java;
import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter thr String");
        String str = sc.nextLine();
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--)
            rev += str.charAt(i);
        System.out.println("reversed String = " + rev);
        if (str.equals(rev)) {
            System.out.println("String is palindrome");
        } else{
            System.out.println("String is not palindrome");
        }
    }
}
