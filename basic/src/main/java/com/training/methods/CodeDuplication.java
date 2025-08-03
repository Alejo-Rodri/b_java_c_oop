package com.training.methods;

import java.util.Scanner;

public class CodeDuplication {
    public static void main(String[] args) {
        // los metodos reducen el codigo duplicado
        // antes
        /*
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1..10) --> ");
        int number = sc.nextInt();
        if(number < 1 || number > 10){
            System.out.println("Invalid number! "+number);
        }

        System.out.print("Enter a number (1..10) --> ");
        number = sc.nextInt();
        if(number < 1 || number > 10){
            System.out.println("Invalid number! "+number);
        }

        System.out.print("Enter a number (1..10) --> ");
        number = sc.nextInt();
        if(number < 1 || number > 10){
            System.out.println("Invalid number! "+number);
        }
        */

        // despues
        var number = getNumber();
        number = getNumber();
        number = getNumber();
    }

    public static int getNumber(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1..10) --> ");
        int number = sc.nextInt();
        if(number < 1 || number > 10){
            System.out.println("Invalid number! "+number);
        }
        return number;
    }
}
