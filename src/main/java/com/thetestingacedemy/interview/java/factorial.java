package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        int fact=1;
        System.out.println("Enter the number");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            fact*=i;
        }
        System.out.println(fact);
    }
}
