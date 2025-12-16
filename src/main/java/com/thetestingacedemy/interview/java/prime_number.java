package com.thetestingacedemy.interview.java;

import java.util.Scanner;

public class prime_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number");
                int num = sc.nextInt();
                boolean prime = true;
                for (int i = 2; i <= num / 2; i++) {
                    if (num % i == 0) {
                        prime = false;
                        break;
                    }
                }
                System.out.println(num + (prime ? " is Prime" : " is Not Prime"));
            }
        }

