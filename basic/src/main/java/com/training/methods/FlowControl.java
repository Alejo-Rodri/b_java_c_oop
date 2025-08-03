package com.training.methods;

public class FlowControl {
    public static void main(String[] args) {
        // los metodos alteran el orden de ejecucion del programa
        System.out.println("main: Before calling print method.");
        print();
        System.out.println("main: After calling print method.");
    }

    public static void print() {
        System.out.println("\tprint: Executing from print method.");
    }
}
