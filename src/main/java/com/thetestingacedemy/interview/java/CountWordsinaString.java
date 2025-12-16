package com.thetestingacedemy.interview.java;

public class CountWordsinaString {
    public static void main(String[] args) {
        String str = "Java is a programming language.";
        String[] words = str.split("\\s+");
        System.out.println("Number of words: " + words.length);
    }
}
