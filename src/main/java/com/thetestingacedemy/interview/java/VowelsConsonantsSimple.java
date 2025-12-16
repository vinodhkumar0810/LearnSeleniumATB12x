package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class VowelsConsonantsSimple {
    public static void main(String[] args) {
        System.out.println("Enter the String");
        Scanner sc= new Scanner(System.in);
        String str = sc.nextLine();
        int vowels = 0, consonants = 0;

        str = str.toLowerCase(); // small letters

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                vowels++;
            else if (ch >= 'a' && ch <= 'z')
                consonants++;
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }


}
