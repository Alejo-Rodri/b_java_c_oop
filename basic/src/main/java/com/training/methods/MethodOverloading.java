package com.training.methods;

// lo usamos cuando tenemos un algoritmo que opera
// de forma similar para distintos tipos de datos
public class MethodOverloading {
    public static void main(String[] args) {
        int sum = add(3, 4);
        System.out.println(sum); // 7
        double addition = add(3.5, 4.0);
        System.out.println(addition); // 7.0
    }
    public static int add(int x, int y){
        System.out.println("firma: add(int,int)");
        return x + y;
    }
    public static double add(double x, double y){
        System.out.println("firma: add(double,double)");
        return x + y;
    }

    public static void someMethod(){}
    public static void someMethod(double x){}
    public static void someMethod(String x){}
    public static void someMethod(double x, int y){}
    public static void someMethod(int x, double y){}
    public static void someMethod(byte x, byte y) {};
    public static void someMethod(byte x) {};
    public static void someMethod(int x){}
//    public static void someMethod(int y) {};
//    public static int someMethod(int y) {}; // esto causa error aunque devuelva un tipo distinto
}
