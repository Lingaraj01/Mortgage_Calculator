package com.mortgage_Calculator;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // if statement and while loop for principal
        double p;
        while(true) {
            System.out.print("Principal (₹1k - ₹1M): ");
            p=input.nextDouble();
            if (p >= 1000 && p <= 1000000) {
                break;
            } else {
                System.out.println("Enter a number between 1,000 and 10,00,000");
            }
        }
//        // if statement and while loop for annual interest rate
        double rate;
        while(true) {
            System.out.print("Annual Interest Rate: ");
            rate = input.nextDouble();
            if (rate > 0 && rate <= 30) {
                break;
            } else {
                System.out.println("Enter a value greater than 0 and less than or equals to 30");
            }
        }
        // if statement and while loop for time period
        double year;
        while(true) {
            System.out.print("Enter Your Period (Year): ");
            year = input.nextDouble();
            if (year > 0 && year <= 30) {
                break;
            } else {
                System.out.println("Enter a value between 1 and 30");
            }
        }
        double r=rate/100/12;
        double n=year*12;
        double mortgage;
        mortgage = p*(r*Math.pow(1+r,n))/(Math.pow(1+r,n)-1);
        NumberFormat format= NumberFormat.getCurrencyInstance(new Locale("en","IN"));
        String result=format.format(mortgage);
        System.out.println("Your mortgage is: "+ result);
    }
}
