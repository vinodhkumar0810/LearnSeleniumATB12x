package com.thetestingacedemy.interview.java;

public class WordCount {
    public static void main(String[] args) {
        String str = "Java is fun and Java is powerful";
        String word = "Java";
        int count = 0;
        for (String w : str.split(" "))
            if (w.equals(word)) count++;
        System.out.println("Count: " + count);
    }

}
