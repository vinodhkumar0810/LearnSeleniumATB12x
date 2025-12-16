package com.thetestingacedemy.interview.java;

import java.util.Arrays;

public class SortStringInAString {
    public static void main(String[] args) {
        char[] chars = "zebra".toCharArray();
        Arrays.sort(chars);
        System.out.println(new String(chars));
    }

}
